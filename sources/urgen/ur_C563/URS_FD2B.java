package urgen.ur_C563;

import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.j;
import kotlin.Metadata;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import u01.a0;
import u01.l;
import u01.l0;
import u01.m;
import u01.p;
import u01.z;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a8\u0006\n"}, d2 = {"Lurgen/ur_C563/URS_FD2B;", "", "", "request", "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_8E47", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class URS_FD2B {
    public static final URS_FD2B INSTANCE = new URS_FD2B();

    private URS_FD2B() {
    }

    public static final void UR_8E47(byte[] bArr, BaseObjectDef baseObjectDef) {
        p pVar;
        j jVar = bArr != null ? (j) l.a(bArr, new j()) : null;
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            pVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            pVar = new p(mVar);
        }
        if (jVar == null || pVar == null) {
            m2.e("MicroMsg.NativeCgi", "invalid request / callback", null);
            return;
        }
        long j16 = jVar.f241145n;
        StringBuilder sb6 = new StringBuilder("request ");
        sb6.append(j16);
        sb6.append(", cmdid ");
        sb6.append(jVar.b().f240481d);
        sb6.append(", data ");
        sb6.append((jVar.f241148q[4] ? jVar.f241138d : g.f181695b).f181696a.length);
        sb6.append(", baseRequest ");
        sb6.append(jVar.f241146o);
        m2.j("MicroMsg.NativeCgi", sb6.toString(), null);
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new l0(jVar, j16, pVar, null), 2, null);
    }
}
