package ls;

import com.tencent.mm.sdk.platformtools.f4;
import ct4.f0;
import ct4.r;
import ct4.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import rd5.t0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lls/m;", "Lct4/f0;", "Lf30/e;", "Lf30/f;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "feature-appmsg_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class m extends f0<f30.e, f30.f> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(z zVar, ft4.b bVar, Continuation continuation) {
        l lVar = new l(this, (f30.e) bVar, zVar);
        if (zVar.e("Common_MakeSureUIThread", false)) {
            f4.f182064b.f182065a.d(lVar);
        } else {
            ((t0) t0.f344539d).B(lVar);
        }
        return new f30.f();
    }
}
