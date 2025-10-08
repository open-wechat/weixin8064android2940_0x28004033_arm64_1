package r30;

import com.tencent.mm.vfs.w6;
import ct4.f0;
import ct4.r;
import ct4.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lr30/c;", "Lct4/f0;", "Lf30/c;", "Lf30/d;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "feature-img_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class c extends f0<f30.c, f30.d> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(z zVar, ft4.b bVar, Continuation continuation) throws Throwable {
        byte[] bArrO;
        f30.c cVar = (f30.c) bVar;
        String strJ = zVar.j("key_thumb_path", "");
        String strJ2 = zVar.j("key_hd_thumb_path", "");
        boolean z16 = false;
        if (w6.k(strJ2)) {
            bArrO = w6.O(strJ2, 0, -1);
            z16 = true;
        } else {
            bArrO = w6.k(strJ) ? w6.O(strJ, 0, -1) : null;
        }
        return new f30.d(cVar.f225753b, z16, bArrO);
    }
}
