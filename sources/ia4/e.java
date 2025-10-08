package ia4;

import android.content.Context;
import android.os.Bundle;
import android.support.design.widget.MMBottomSheetBehavior;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes7.dex */
public final class e extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public View f268941f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f268942g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f268943h;

    /* renamed from: i, reason: collision with root package name */
    public int f268944i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f268945m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f268946n;

    /* renamed from: o, reason: collision with root package name */
    public MMBottomSheetBehavior f268947o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f268948p;

    /* renamed from: q, reason: collision with root package name */
    public a f268949q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, R.style.f50144rt);
        kotlin.jvm.internal.o.g(context, "context");
        this.f268944i = 1;
        ArrayList arrayList = new ArrayList();
        this.f268945m = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f268946n = arrayList2;
        v(1);
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("VoiceInputLanguageSupportType", 1);
        if (!k2.j()) {
            if (k2.d().equals("en")) {
                arrayList2.add(getContext().getString(R.string.g_1));
                arrayList.add(4);
                arrayList2.add(getContext().getString(R.string.g_2));
                arrayList.add(1);
                if ((iB & 2) != 0) {
                    arrayList2.add(getContext().getString(R.string.g_0));
                    arrayList.add(2);
                    return;
                }
                return;
            }
            return;
        }
        arrayList2.add(getContext().getString(R.string.g_2));
        arrayList.add(1);
        if ((iB & 2) != 0) {
            arrayList2.add(getContext().getString(R.string.g_0));
            arrayList.add(2);
        }
        if ((iB & 4) != 0) {
            arrayList2.add(getContext().getString(R.string.g_1));
            arrayList.add(4);
        }
        if ((iB & 8) != 0) {
            arrayList2.add(getContext().getString(R.string.g_3));
            arrayList.add(8);
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        this.f268941f = LayoutInflater.from(getContext()).inflate(R.layout.bnd, (ViewGroup) null, false);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        View view = this.f268941f;
        kotlin.jvm.internal.o.d(view);
        setContentView(view, layoutParams);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(67108864);
            window.setLayout(-1, -1);
            window.setSoftInputMode(34);
            window.setDimAmount(0.5f);
            window.setWindowAnimations(R.style.f49605dq);
        }
        View view2 = this.f268941f;
        if (view2 != null) {
            this.f268942g = (ImageView) view2.findViewById(R.id.bzn);
            this.f268943h = (LinearLayout) view2.findViewById(R.id.hst);
        }
        ImageView imageView = this.f268942g;
        if (imageView != null) {
            imageView.setOnClickListener(new b(this));
        }
        View view3 = this.f268941f;
        MMBottomSheetBehavior mMBottomSheetBehaviorY = MMBottomSheetBehavior.y(view3 != null ? view3.findViewById(R.id.lj7) : null);
        this.f268947o = mMBottomSheetBehaviorY;
        if (mMBottomSheetBehaviorY != null) {
            mMBottomSheetBehaviorY.f4754w = new c(this);
        }
        w();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f268947o;
        if (mMBottomSheetBehavior == null) {
            return;
        }
        mMBottomSheetBehavior.A(3);
    }

    public final void w() {
        LinearLayout linearLayout = this.f268943h;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        int i16 = 0;
        for (Object obj : this.f268945m) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            int iIntValue = ((Number) obj).intValue();
            View viewInflate = getLayoutInflater().inflate(R.layout.bne, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewInflate;
            ((TextView) frameLayout.findViewById(R.id.hsw)).setText((CharSequence) this.f268946n.get(i16));
            View viewFindViewById = frameLayout.findViewById(R.id.hsv);
            int i18 = iIntValue == this.f268944i ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/LanguageChoiceDialog", "updateSelectedType", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/transvoice/ui/LanguageChoiceDialog", "updateSelectedType", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout.setOnClickListener(new d(this, iIntValue));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            LinearLayout linearLayout2 = this.f268943h;
            if (linearLayout2 != null) {
                linearLayout2.addView(frameLayout, layoutParams);
            }
            i16 = i17;
        }
    }
}
