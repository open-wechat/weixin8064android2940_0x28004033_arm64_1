package am2;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import ia0.h1;
import ja0.h0;
import lq1.v;
import nt0.kc;
import ph5.c1;
import pj0.u;
import r44.f0;
import rg0.j1;

/* loaded from: classes2.dex */
public final class d extends pj0.d implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public final fm2.a f4443f;

    /* renamed from: g, reason: collision with root package name */
    public final em2.a f4444g;

    /* renamed from: h, reason: collision with root package name */
    public bm2.h f4445h;

    public d(fm2.a action, em2.a aVar) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f4443f = action;
        this.f4444g = aVar;
    }

    @Override // pj0.d
    public void a() {
        String str;
        em2.a aVar = this.f4444g;
        if (aVar == null) {
            return;
        }
        fm2.a aVar2 = this.f4443f;
        this.f4445h = new bm2.h(aVar2, aVar);
        long jA = kc.a() - (aVar2.D0().getCreatetime() * 1000);
        long j16 = aVar2.field_tryCount;
        if (j16 < 2 && jA < 1200000) {
            aVar2.field_tryCount = j16 + 1;
            m2.j("MicroMsg.TextStatus.TextStatusActionTask", "doAction " + aVar2 + ' ' + aVar2 + ".field_tryCount", null);
            defpackage.t.f360018f.a().O0(aVar2.field_localCommentId, aVar2, false);
            s1 s1VarD = j1.d();
            bm2.h hVar = this.f4445h;
            if (hVar == null) {
                kotlin.jvm.internal.o.o("curScene");
                throw null;
            }
            s1VarD.g(hVar);
            j1.d().a(9704, this);
            return;
        }
        m2.j("MicroMsg.TextStatus.TextStatusActionTask", "make fail tryNext " + aVar2.y0() + " tryCount " + aVar2.field_tryCount + " createTime: " + aVar2.D0().getCreatetime(), null);
        aVar2.field_state = -1;
        defpackage.t.f360018f.a().O0(aVar2.field_localCommentId, aVar2, true);
        b(u.f327774f);
        boolean zB = kotlin.jvm.internal.o.b(aVar2.K0(), tf1.a.a());
        h0 h0Var = (h0) n0.c(h0.class);
        String strK0 = aVar2.K0();
        ((h1) h0Var).getClass();
        b64.f fVarM = f0.f341985a.M(strK0);
        if (fVarM == null || (str = fVarM.field_StatusID) == null) {
            str = "";
        }
        ((kq1.a) ((v) n0.c(v.class))).hc("view_clk", null, c1.j(new oh5.l("textstatusid", str), new oh5.l("s_self_textstatus", Boolean.valueOf(zB))), 28809);
    }

    @Override // pj0.d
    public String d() {
        StringBuilder sb6 = new StringBuilder();
        fm2.a aVar = this.f4443f;
        sb6.append(aVar.field_actionType);
        sb6.append('_');
        sb6.append(aVar.field_feedId);
        sb6.append('_');
        sb6.append(aVar.field_localCommentId);
        return sb6.toString();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        bm2.h hVar = this.f4445h;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("curScene");
            throw null;
        }
        if (kotlin.jvm.internal.o.b(n1Var, hVar)) {
            j1.d().s(9704, this);
            StringBuilder sb6 = new StringBuilder("onSceneEnd ");
            sb6.append(i16);
            sb6.append(", ");
            sb6.append(i17);
            sb6.append(", ");
            sb6.append(str);
            sb6.append(", ");
            fm2.a aVar = this.f4443f;
            sb6.append(aVar != null ? Long.valueOf(aVar.field_localCommentId) : null);
            m2.j("MicroMsg.TextStatus.TextStatusActionTask", sb6.toString(), null);
            if (aVar != null) {
                if (i16 == 0 && i17 == 0) {
                    defpackage.t.f360018f.a().G0(aVar.field_localCommentId);
                    b(u.f327774f);
                    return;
                }
                if (i16 == 4 && (i17 == -5002 || i17 == -5001 || i17 == -4007 || i17 == -4006)) {
                    defpackage.t.f360018f.a().G0(aVar.field_localCommentId);
                } else {
                    if (i16 >= 4) {
                        aVar.field_state = -1;
                        if (i17 == -4010) {
                            aVar.field_failedFlag = 1;
                        }
                    } else {
                        aVar.field_postTime = kc.a();
                    }
                    defpackage.t.f360018f.a().O0(aVar.field_localCommentId, aVar, false);
                }
                b(u.f327775g);
            }
        }
    }
}
