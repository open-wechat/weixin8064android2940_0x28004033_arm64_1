package im2;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import nt0.kc;
import wq4.al2;
import wq4.mo0;
import wq4.mt0;

/* loaded from: classes2.dex */
public class b extends pj0.d {

    /* renamed from: f */
    public final ld0 f270941f;

    /* renamed from: g */
    public final com.tencent.mm.protobuf.g f270942g;

    /* renamed from: h */
    public final int f270943h;

    public /* synthetic */ b(ld0 ld0Var, com.tencent.mm.protobuf.g gVar, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(ld0Var, (i17 & 2) != 0 ? null : gVar, (i17 & 4) != 0 ? 0 : i16);
    }

    @Override // pj0.d
    public void a() {
        ld0 ld0Var = this.f270941f;
        mo0 mo0Var = ld0Var.field_actionInfo;
        zo.i iVar = new zo.i(ld0Var, mo0Var != null ? (al2) mo0Var.getCustom(7) : null, null, this.f270942g, this.f270943h);
        long jA = kc.a() - (ld0Var.G0() * 1000);
        if (ld0Var.field_tryCount >= 2 || jA >= 1200000) {
            m2.j("Finder.ActionTask", "make fail tryNext " + ld0Var.y0() + " tryCount " + ld0Var.field_tryCount + " createTime: " + ld0Var.G0(), null);
            ld0Var.field_state = -1;
            ((w6) bv4.n0.c(w6.class)).qc().S0(ld0Var.field_localCommentId, ld0Var, true);
            b(pj0.u.f327774f);
            return;
        }
        if (((Boolean) ((q32.a) ((oh5.n) a20.f118977c7).getValue()).p()).booleanValue()) {
            e(4, TXLiteAVCode.ERR_BGM_INVALID_URL, "\u8bc4\u8bba\u53d1\u8868\u5931\u8d25\u6d4b\u8bd5", null);
            return;
        }
        ld0Var.field_tryCount++;
        m2.j("Finder.ActionTask", "doAction " + ld0Var + ' ' + ld0Var + ".field_tryCount", null);
        ((w6) bv4.n0.c(w6.class)).qc().S0(ld0Var.field_localCommentId, ld0Var, false);
        iVar.j().i(new a(this));
    }

    @Override // pj0.d
    public String d() {
        StringBuilder sb6 = new StringBuilder();
        ld0 ld0Var = this.f270941f;
        sb6.append(ld0Var.field_actionType);
        sb6.append('_');
        sb6.append(ld0Var.field_feedId);
        sb6.append('_');
        sb6.append(ld0Var.field_localCommentId);
        return sb6.toString();
    }

    public void e(int i16, int i17, String str, mt0 mt0Var) {
        StringBuilder sb6 = new StringBuilder("onSceneEnd ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(", ");
        ld0 ld0Var = this.f270941f;
        sb6.append(ld0Var.field_localCommentId);
        m2.j("Finder.ActionTask", sb6.toString(), null);
        if (i16 == 0 && i17 == 0) {
            ((w6) bv4.n0.c(w6.class)).qc().R0(ld0Var.field_localCommentId);
            b(pj0.u.f327774f);
            return;
        }
        if (i16 == 4 && (i17 == -5002 || i17 == -5001 || i17 == -4007 || i17 == -4006)) {
            ld0Var.field_failedFlag = 2;
            String str2 = "";
            if (i16 == 4 && (i17 == -4007 || i17 == -4006)) {
                if (str == null) {
                    str = "";
                }
                str2 = str;
            }
            ld0Var.f119983y0 = str2;
            ld0Var.field_state = -1;
            ((w6) bv4.n0.c(w6.class)).qc().R0(ld0Var.field_localCommentId);
            com.tencent.mm.plugin.finder.storage.l lVarQc = ((w6) bv4.n0.c(w6.class)).qc();
            long j16 = ld0Var.field_feedId;
            long jY0 = ld0Var.y0();
            long j17 = ld0Var.field_localCommentId;
            ht4.e0 e0Var = kd0.L;
            lVarQc.O0(j16, jY0, j17, kd0.P, ld0Var);
        } else {
            if (i16 >= 4) {
                ld0Var.field_state = -1;
                if (i17 == -4010) {
                    ld0Var.field_failedFlag = 1;
                }
            } else {
                ld0Var.field_postTime = kc.a();
            }
            ((w6) bv4.n0.c(w6.class)).qc().S0(ld0Var.field_localCommentId, ld0Var, false);
        }
        b(pj0.u.f327775g);
    }

    public b(ld0 action, com.tencent.mm.protobuf.g gVar, int i16) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f270941f = action;
        this.f270942g = gVar;
        this.f270943h = i16;
    }
}
