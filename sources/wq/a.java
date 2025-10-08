package wq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import th5.n;
import uh5.f;
import yo.s0;
import yo.t0;

/* loaded from: classes3.dex */
public final class a extends vq.b {
    @Override // vq.b
    public Object a(t0 t0Var, Continuation continuation) {
        n nVar = new n(f.b(continuation));
        m2.j("MicroMsg.LivePhotoExportCheckFileChain", "detectImpl >> start " + System.currentTimeMillis() + ' ' + Thread.currentThread().getName(), null);
        if (!w6.k(t0Var.f438068a)) {
            m2.j("MicroMsg.LivePhotoExportCheckFileChain", "video file is no exist", null);
            nVar.resumeWith(Result.m311constructorimpl(new s0(false, 102)));
        } else if (w6.k(t0Var.f438069b)) {
            if (t0Var.f438070c.length() == 0) {
                m2.j("MicroMsg.LivePhotoExportCheckFileChain", "export path is null", null);
                nVar.resumeWith(Result.m311constructorimpl(new s0(false, 103)));
            } else {
                nVar.resumeWith(Result.m311constructorimpl(new s0(true, 0)));
            }
        } else {
            m2.j("MicroMsg.LivePhotoExportCheckFileChain", "cover file is no exist", null);
            nVar.resumeWith(Result.m311constructorimpl(new s0(false, 101)));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
