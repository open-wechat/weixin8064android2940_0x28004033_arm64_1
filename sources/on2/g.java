package on2;

import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.PreloadProcessChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.uo;
import mj0.n;
import oe2.q3;
import wq4.q04;

/* loaded from: classes2.dex */
public final class g implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q04 f321104a;

    public g(q04 q04Var) {
        this.f321104a = q04Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            PreloadProcessChangeEvent preloadProcessChangeEvent = new PreloadProcessChangeEvent();
            int iL = (int) w6.l(((q3) aVar.f356742a).getPath());
            q04 q04Var = this.f321104a;
            String string = q04Var.getString(9);
            uo uoVar = preloadProcessChangeEvent.f51973g;
            uoVar.f214274a = string;
            uoVar.f214276c = 2;
            uoVar.f214277d = iL;
            preloadProcessChangeEvent.e();
            m2.j("Finder.ImageBannerAdapter", q04Var.getString(9) + " [" + bitmap.getWidth() + ':' + bitmap.getHeight() + "] fileLength=" + x8.e0(iL) + " allocationByteCount=" + x8.e0(bitmap.getAllocationByteCount()), null);
        }
    }
}
