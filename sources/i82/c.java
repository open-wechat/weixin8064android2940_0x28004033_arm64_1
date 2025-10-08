package i82;

import android.graphics.PointF;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f268275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PointF f268276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f268277f;

    public c(ImageView imageView, PointF pointF, di5.a aVar) {
        this.f268275d = imageView;
        this.f268276e = pointF;
        this.f268277f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PointF pointF = this.f268276e;
        float f16 = pointF.x;
        ImageView imageView = this.f268275d;
        imageView.setX(f16 - (imageView.getWidth() / 2));
        imageView.setY(pointF.y - (imageView.getHeight() / 2));
        imageView.setVisibility(0);
        this.f268277f.invoke();
    }
}
