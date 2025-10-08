package f82;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class u implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f227307a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f227308b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f227309c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f227310d;

    public u(View view, long j16) {
        this.f227309c = view;
        this.f227310d = j16;
    }

    @Override // d15.i
    public void a(Context context, View view, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        View view2 = this.f227309c;
        if (view2 != null) {
            view2.setTag(R.id.szl, Boolean.FALSE);
        }
        ViewGroup viewGroup = this.f227307a;
        if (viewGroup != null) {
            viewGroup.removeView(this.f227308b);
        }
        ViewParent parent2 = view2.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view2);
        }
        ViewGroup viewGroup3 = this.f227307a;
        if (viewGroup3 != null) {
            viewGroup3.addView(view2);
        }
        y72.m mVar = y72.m.f432745a;
        long j16 = this.f227310d;
        y72.r rVarF = mVar.f(j16);
        StringBuilder sb6 = new StringBuilder("onDetachPerformView feedId: ");
        sb6.append(j16);
        sb6.append(" director: ");
        sb6.append(rVarF);
        sb6.append(" isDetach: ");
        sb6.append(rVarF != null ? Boolean.valueOf(rVarF.i()) : null);
        m2.j("FinderLiveSurfaceViewService", sb6.toString(), null);
        boolean z16 = false;
        if (rVarF != null && !rVarF.i()) {
            z16 = true;
        }
        if (z16) {
            rVarF.g();
        }
        super.a(context, view, parent, performer);
    }

    @Override // d15.i
    public View b(Context context, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        View view = this.f227309c;
        ViewParent parent2 = view.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            if (view != null) {
                view.setTag(R.id.szl, Boolean.TRUE);
            }
            this.f227307a = viewGroup;
            viewGroup.removeView(view);
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(d15.x.b(view));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f227308b = imageView;
            viewGroup.addView(imageView, -1, -1);
            viewGroup.setVisibility(0);
        }
        return view;
    }
}
