package f82;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class y extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yh0.c f227317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d15.v f227318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f227319g;

    public y(yh0.c cVar, d15.v vVar, Bitmap bitmap) {
        this.f227317e = cVar;
        this.f227318f = vVar;
        this.f227319g = bitmap;
    }

    @Override // d15.h
    public void c(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.c(animation, performer);
        ImageView imageView = (ImageView) performer.f207552c;
        if (imageView != null) {
            imageView.setImageBitmap(this.f227319g);
        }
    }

    @Override // d15.h
    public void g(Context context, d15.v performer) {
        yh0.c cVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        d15.v vVar = this.f227318f;
        Object objD = vVar.d("key_player_view");
        WeakReference weakReference = objD instanceof WeakReference ? (WeakReference) objD : null;
        Object obj = weakReference != null ? weakReference.get() : null;
        TXCloudVideoView tXCloudVideoView = obj instanceof TXCloudVideoView ? (TXCloudVideoView) obj : null;
        Object objD2 = vVar.d("key_enter_square_preview_mode");
        Integer num = objD2 instanceof Integer ? (Integer) objD2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (tXCloudVideoView == null || (cVar = this.f227317e) == null) {
            return;
        }
        cVar.K(iIntValue);
        xh0.w.L(cVar, tXCloudVideoView, null, 2, null);
    }
}
