package jd;

import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f279305d;

    public u(o oVar) {
        this.f279305d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f279305d;
        ImageView imageView = oVar.f279273q;
        if (imageView == null) {
            return;
        }
        if (imageView.getDrawable() instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) oVar.f279273q.getDrawable();
            oVar.f279273q.setImageDrawable(null);
            try {
                bitmapDrawable.getBitmap().recycle();
            } catch (Exception e16) {
                m2.n("Luggage.Game.WAGamePageViewRenderer", e16, "hy: cleanupCoverScreenshot error!", new Object[0]);
            }
        }
        oVar.f279273q.setVisibility(8);
    }
}
