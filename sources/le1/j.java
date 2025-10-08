package le1;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import tw4.d5;

/* loaded from: classes6.dex */
public final class j extends d5 {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f297964c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f297965d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f297966e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        this(context, true);
        o.g(context, "context");
    }

    public final j a(CharSequence charSequence) {
        boolean z16 = this.f297964c;
        TextView textView = this.f297965d;
        if (!z16) {
            textView.setText(charSequence);
            textView.setContentDescription(charSequence);
            return this;
        }
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(4);
        } else {
            textView.setLineSpacing(0.0f, 1.0f);
            textView.setSpannableFactory(new m(is4.a.b(getContentView().getContext(), 17)));
            textView.setText(charSequence, TextView.BufferType.SPANNABLE);
            textView.setVisibility(0);
            getContentView().findViewById(R.id.mvs).setPadding(0, is4.a.b(getContentView().getContext(), 27), 0, 0);
            textView.setContentDescription(charSequence);
        }
        return this;
    }

    public final void b(long j16) {
        Activity activityA = mt4.a.a(getContentView().getContext());
        if (activityA != null) {
            showAtLocation(activityA.findViewById(android.R.id.content), 17, 0, 0);
            this.f297965d.requestFocus();
            if (j16 != Database.DictDefaultMatchValue) {
                x3.i(new k(this), j16);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, boolean z16) {
        super(context);
        o.g(context, "context");
        this.f297964c = z16;
        Drawable drawable = null;
        if (z16) {
            FrameLayout frameLayout = new FrameLayout(context);
            View.inflate(context, R.layout.f44189h2, frameLayout);
            setContentView(frameLayout);
            View viewFindViewById = getContentView().findViewById(R.id.lbi);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "<init>", "(Landroid/content/Context;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "<init>", "(Landroid/content/Context;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = (ImageView) getContentView().findViewById(R.id.hlr);
            this.f297966e = imageView;
            View viewFindViewById2 = getContentView().findViewById(R.id.obc);
            o.f(viewFindViewById2, "findViewById(...)");
            this.f297965d = (TextView) viewFindViewById2;
            Object obj = u3.j.f369215a;
            Drawable drawableB = u3.e.b(context, R.drawable.bds);
            if (drawableB != null) {
                drawableB.mutate().setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
                drawable = drawableB;
            }
            o.d(imageView);
            imageView.setVisibility(0);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            View viewFindViewById3 = getContentView().findViewById(R.id.lbi);
            if (viewFindViewById3 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)Lcom/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)Lcom/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            FrameLayout frameLayout2 = new FrameLayout(context);
            View.inflate(context, R.layout.f44188h1, frameLayout2);
            setContentView(frameLayout2);
            View viewFindViewById4 = getContentView().findViewById(R.id.obc);
            o.f(viewFindViewById4, "findViewById(...)");
            this.f297965d = (TextView) viewFindViewById4;
            this.f297966e = null;
        }
        setFocusable(true);
        getContentView().setFocusable(true);
        this.f297965d.setFocusable(true);
    }
}
