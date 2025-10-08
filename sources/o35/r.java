package o35;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class r extends f3 {

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f316418h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView f316419a;

    /* renamed from: b, reason: collision with root package name */
    public final String f316420b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f316421c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f316422d;

    /* renamed from: e, reason: collision with root package name */
    public final q f316423e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f316424f;

    /* renamed from: g, reason: collision with root package name */
    public final p f316425g;

    public r(RecyclerView recyclerView, int i16, int i17, boolean z16, b0 viewPool, q3 asyncHandler) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewPool, "viewPool");
        kotlin.jvm.internal.o.g(asyncHandler, "asyncHandler");
        this.f316419a = recyclerView;
        this.f316420b = "DynamicViewCacheEx@" + hashCode();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f316421c = false;
        int[] iArr = new int[3];
        for (int i18 = 0; i18 < 3; i18++) {
            iArr[i18] = 0;
        }
        this.f316422d = iArr;
        q qVar = new q(this);
        this.f316423e = qVar;
        this.f316424f = viewPool;
        o oVar = new o(this.f316420b, i16, i17, qVar, z16, asyncHandler, iArr);
        this.f316425g = new p(this);
        RecyclerView recyclerView2 = this.f316419a;
        kotlin.jvm.internal.o.g(recyclerView2, "recyclerView");
        oVar.f316410h = recyclerView2;
        recyclerView2.f(oVar.f316413k);
        x.c(recyclerView2, new i(oVar));
        recyclerView2.post(new k(oVar, recyclerView2));
        this.f316419a.setRecyclerListener(new c(this));
        this.f316419a.post(new f(this));
    }

    public static final void a(r rVar, View view) {
        rVar.getClass();
        boolean zB = kotlin.jvm.internal.o.b(view.getTag(R.id.f39091c5), 1);
        int[] iArr = rVar.f316422d;
        if (zB) {
            iArr[0] = iArr[0] + 1;
        } else {
            iArr[1] = iArr[1] + 1;
        }
    }

    public final int[] b() {
        return (int[]) this.f316422d.clone();
    }

    public final void c(View view, boolean z16) {
        View viewFindViewById;
        if (z16) {
            view.setTag(R.id.f39091c5, null);
            if (!this.f316421c || (viewFindViewById = view.findViewById(R.id.f39093c7)) == null) {
                return;
            }
            ((ViewGroup) view).removeView(viewFindViewById);
            return;
        }
        view.setTag(R.id.f39091c5, 1);
        if (this.f316421c) {
            TextView textView = new TextView(view.getContext());
            textView.setText("\u1f604");
            textView.setId(R.id.f39093c7);
            textView.setTextSize(1, 40.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            ((ViewGroup) view).addView(textView, layoutParams);
        }
    }

    public final void d(View itemView, boolean z16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (!z16) {
            itemView.setTag(R.id.f39092c6, 1);
            return;
        }
        Field declaredField = View.class.getDeclaredField("mRunQueue");
        declaredField.setAccessible(true);
        declaredField.set(itemView, null);
        itemView.setTag(R.id.f39092c6, null);
    }
}
