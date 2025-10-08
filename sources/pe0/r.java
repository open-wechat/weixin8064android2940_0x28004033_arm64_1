package pe0;

import com.tencent.mm.vfs.w6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lpe0/r;", "Lct4/f0;", "Lpe0/p;", "Lpe0/q;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "imageloader-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class r extends ct4.f0<p, q> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) throws Throwable {
        byte[] bArrO;
        p pVar = (p) bVar;
        String strJ = zVar.j("Common_TargetPath", "");
        Boolean bool = (Boolean) h().d("Common_ForceRefresh");
        if (bool != null ? bool.booleanValue() : false) {
            w6.h(pVar.f326728c);
        }
        boolean zK = w6.k(pVar.f326728c);
        String str = pVar.f326728c;
        if (zK) {
            bArrO = w6.O(str, 0, -1);
            if ((!wk5.n0.K(strJ)) && !w6.k(strJ)) {
                w6.d(str, strJ, true);
            }
        } else {
            bArrO = (!w6.k(strJ) || w6.d(strJ, str, true) <= 0) ? null : w6.O(str, 0, -1);
        }
        return new q(pVar.f326727b, str, bArrO);
    }
}
