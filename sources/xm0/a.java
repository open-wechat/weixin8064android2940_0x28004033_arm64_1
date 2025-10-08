package xm0;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f424777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f424777d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap image = (Bitmap) obj;
        o.g(image, "image");
        c cVar = this.f424777d;
        m2.j(cVar.f424782c, "onImageAvailableListener, image:" + image + ", width:" + image.getWidth() + ", height:" + image.getHeight(), null);
        l lVar = cVar.f424785f;
        if (lVar != null) {
        }
        if (o.b(ym0.c.f437748c, ym0.c.f437746a.b(1))) {
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCaptureSuccessUseImageBack", null);
            g0.INSTANCE.B(1099L, 14L, 1L);
        } else {
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCaptureSuccessUseImageFront", null);
            g0.INSTANCE.B(1099L, 15L, 1L);
        }
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCaptureUseImageSuccess", null);
        g0.INSTANCE.B(1099L, 16L, 1L);
        ym0.l lVar2 = cVar.f424786g;
        if (lVar2 != null) {
            lVar2.b();
        }
        cVar.f424786g = null;
        return f0.f319900a;
    }
}
