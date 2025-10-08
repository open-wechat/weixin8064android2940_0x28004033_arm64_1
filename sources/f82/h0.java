package f82;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.live.core.view.LiveVideoViewCompatCover;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class h0 implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f227231a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f227232b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f227233c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f227234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dc5.f f227235e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f227236f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f227237g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f227238h;

    public h0(boolean z16, boolean z17, dc5.f fVar, kotlin.jvm.internal.h0 h0Var, View view, long j16) {
        this.f227233c = z16;
        this.f227234d = z17;
        this.f227235e = fVar;
        this.f227236f = h0Var;
        this.f227237g = view;
        this.f227238h = j16;
    }

    @Override // d15.i
    public void a(Context context, View view, FrameLayout parent, d15.v performer) {
        LiveVideoViewCompatCover view2 = (LiveVideoViewCompatCover) view;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view2, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        ViewGroup viewGroup = this.f227231a;
        if (viewGroup != null) {
            viewGroup.removeView(this.f227232b);
        }
        y72.m mVar = y72.m.f432745a;
        long j16 = this.f227238h;
        y72.r rVarF = mVar.f(j16);
        StringBuilder sb6 = new StringBuilder("triggerLiveEnterAnim onDetachPerformView feedId: ");
        sb6.append(j16);
        sb6.append(" director: ");
        sb6.append(rVarF);
        sb6.append(" isDetach: ");
        sb6.append(rVarF != null ? Boolean.valueOf(rVarF.i()) : null);
        m2.j("FinderLiveSurfaceViewService", sb6.toString(), null);
        if ((rVarF == null || rVarF.i()) ? false : true) {
            rVarF.g();
        }
        super.a(context, view2, parent, performer);
    }

    @Override // d15.i
    public View b(Context context, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        LiveVideoViewCompatCover liveVideoViewCompatCover = new LiveVideoViewCompatCover(context);
        boolean z16 = this.f227233c;
        boolean z17 = this.f227234d;
        View view = this.f227237g;
        if (z16 && z17) {
            dc5.f fVar = this.f227235e;
            View viewP = fVar.p();
            ViewParent parent2 = viewP.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                this.f227231a = viewGroup;
                viewGroup.removeView(viewP);
                ImageView imageView = new ImageView(context);
                imageView.setImageBitmap(d15.x.b(viewP));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.f227232b = imageView;
                viewGroup.addView(imageView, -1, -1);
            }
            liveVideoViewCompatCover.removeAllViews();
            liveVideoViewCompatCover.addView(viewP, -1, -1);
            fVar.g((Rect) this.f227236f.f292782d);
            performer.f("key_enter_voice_mode", Boolean.TRUE);
            performer.f("key_enter_bitmap", d15.x.b(view));
        } else if (z17) {
            liveVideoViewCompatCover.a();
        } else {
            Bitmap bitmapB = d15.x.b(view);
            liveVideoViewCompatCover.setCoverImage(bitmapB);
            performer.f("key_enter_bitmap", bitmapB);
        }
        return liveVideoViewCompatCover;
    }
}
