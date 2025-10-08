package am2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import pj0.u;
import rg0.j1;

/* loaded from: classes2.dex */
public final class i extends pj0.d implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public final fm2.c f4453f;

    /* renamed from: g, reason: collision with root package name */
    public final em2.b f4454g;

    /* renamed from: h, reason: collision with root package name */
    public bm2.i f4455h;

    public i(fm2.c action, em2.b bVar) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f4453f = action;
        this.f4454g = bVar;
    }

    @Override // pj0.d
    public void a() {
        em2.b bVar = this.f4454g;
        if (bVar == null) {
            return;
        }
        fm2.c cVar = this.f4453f;
        this.f4455h = new bm2.i(cVar, bVar);
        long jA = kc.a() - (cVar.D0().getCreatetime() * 1000);
        long j16 = cVar.field_tryCount;
        if (j16 >= 2 || jA >= 1200000) {
            m2.j("MicroMsg.MusicUni.ActionTask", "make fail tryNext " + cVar.y0() + " tryCount " + cVar.field_tryCount + " createTime: " + cVar.D0().getCreatetime(), null);
            cVar.field_state = -1;
            fm2.h.f231783f.a().O0(cVar.field_localCommentId, cVar, true);
            b(u.f327774f);
            return;
        }
        cVar.field_tryCount = j16 + 1;
        m2.j("MicroMsg.MusicUni.ActionTask", "doAction " + cVar + ' ' + cVar + ".field_tryCount", null);
        fm2.h.f231783f.a().O0(cVar.field_localCommentId, cVar, false);
        s1 s1VarD = j1.d();
        bm2.i iVar = this.f4455h;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("curScene");
            throw null;
        }
        s1VarD.g(iVar);
        j1.d().a(6964, this);
    }

    @Override // pj0.d
    public String d() {
        StringBuilder sb6 = new StringBuilder();
        fm2.c cVar = this.f4453f;
        sb6.append(cVar.field_actionType);
        sb6.append('_');
        sb6.append(cVar.field_feedId);
        sb6.append('_');
        sb6.append(cVar.field_localCommentId);
        return sb6.toString();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        bm2.i iVar = this.f4455h;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("curScene");
            throw null;
        }
        if (kotlin.jvm.internal.o.b(n1Var, iVar)) {
            j1.d().s(6964, this);
            StringBuilder sb6 = new StringBuilder("onSceneEnd ");
            sb6.append(i16);
            sb6.append(", ");
            sb6.append(i17);
            sb6.append(", ");
            sb6.append(str);
            sb6.append(", ");
            fm2.c cVar = this.f4453f;
            sb6.append(cVar != null ? Long.valueOf(cVar.field_localCommentId) : null);
            m2.j("MicroMsg.MusicUni.ActionTask", sb6.toString(), null);
            if (cVar != null) {
                if (i16 == 0 && i17 == 0) {
                    fm2.h.f231783f.a().G0(cVar.field_localCommentId);
                    b(u.f327774f);
                    return;
                }
                if (i16 == 4 && (i17 == -5002 || i17 == -5001 || i17 == -4007 || i17 == -4006)) {
                    fm2.h.f231783f.a().G0(cVar.field_localCommentId);
                } else {
                    if (i16 >= 4) {
                        cVar.field_state = -1;
                        if (i17 == -4010) {
                            cVar.field_failedFlag = 1;
                        }
                    } else {
                        cVar.field_postTime = kc.a();
                    }
                    fm2.h.f231783f.a().O0(cVar.field_localCommentId, cVar, false);
                }
                b(u.f327775g);
            }
        }
    }
}
