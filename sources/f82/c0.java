package f82;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.Map;

/* loaded from: classes3.dex */
public final class c0 implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public ImageView f227210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f227211b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f227212c;

    public c0(Map map, long j16) {
        this.f227211b = map;
        this.f227212c = j16;
    }

    @Override // d15.i
    public void a(Context context, View view, FrameLayout parent, d15.v performer) {
        TXCloudVideoView view2 = (TXCloudVideoView) view;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view2, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        view2.removeView(this.f227210a);
        y72.m mVar = y72.m.f432745a;
        long j16 = this.f227212c;
        y72.r rVarF = mVar.f(j16);
        StringBuilder sb6 = new StringBuilder("onDetachPerformView feedId: ");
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
        LiveVideoView liveVideoView = new LiveVideoView(context);
        SurfaceView surfaceViewA = liveVideoView.a(false);
        surfaceViewA.getHolder().setFormat(-3);
        surfaceViewA.setZOrderOnTop(true);
        Object obj = this.f227211b.get("key_enter_bitmap");
        Bitmap bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
        if (bitmap != null) {
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f227210a = imageView;
            liveVideoView.addView(imageView, -1, -1);
        }
        return liveVideoView;
    }
}
