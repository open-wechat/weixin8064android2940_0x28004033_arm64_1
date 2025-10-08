package ep4;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.repairer.config.global.RepairerConfigSendFilePipeline;
import com.tencent.mm.repairer.config.global.RepairerConfigSendFileRealtime;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import fp4.u;
import fp4.v;
import iw1.e0;
import java.util.HashSet;
import nt0.u6;
import oh5.n;
import p53.n1;
import p53.o1;
import sn0.g0;
import ug0.o;
import uv.h0;
import xv.z;

@cv4.b
/* loaded from: classes7.dex */
public final class l extends o implements h0 {

    /* renamed from: m */
    public final oh5.g f223028m = oh5.h.a(new k(this));

    public void Ca(long j16, String str) {
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(j16, str);
        if (dVarR0 != null) {
            w6.h(dVarR0.field_fileFullPath);
            l5.aa().delete(dVarR0, "msgInfoId");
        }
        if (!ug0.g.class.isAssignableFrom(fp4.a.class)) {
            throw new IllegalArgumentException(l.class.getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(getViewModel(), new ug0.e(this)).a(fp4.a.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((fp4.a) ((ug0.g) c1VarA)).f232622f.remove(String.valueOf(j16));
        n1 n1Var = o1.f324448a;
        if (str == null) {
            str = "";
        }
        n1Var.k(str, j16);
    }

    public boolean Fa() {
        if (!ap4.c.a()) {
            m2.s("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "isAllow2UseCdnWithXLab = false", null);
            return false;
        }
        if (!((wv.l) ((z) n0.c(z.class))).sa(4)) {
            m2.s("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "summerbig cdntra not use cdn flag", null);
            return false;
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigSendFilePipeline()) != 1) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigSendFileRealtime()) != 1) {
                return false;
            }
        }
        return true;
    }

    public void Ia(String str, long j16) {
        i8 i8VarN = g0.U0.n(str, j16);
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(j16, str);
        if (dVarR0 == null || i8VarN == null || i8VarN.getMsgId() <= 0) {
            StringBuilder sb6 = new StringBuilder("resumeSendFile error input, msgid:");
            sb6.append(j16);
            sb6.append(", getMsgId:");
            sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getMsgId()) : null);
            sb6.append(", ");
            sb6.append(dVarR0 != null ? Long.valueOf(dVarR0.systemRowid) : null);
            m2.e("MicroMsg.SendFilePPC.SendFileMsgFeatureService", sb6.toString(), null);
            return;
        }
        if (dVarR0.field_status == 199) {
            m2.e("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "resumeSendFile but appAttachInfo status is STATUS_FINISH_PROC", null);
            return;
        }
        bn4.b bVar = new bn4.b();
        String strJ = i8VarN.j();
        if (strJ == null) {
            strJ = "";
        }
        bVar.fromXml(strJ);
        bn4.a aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
        boolean z16 = aVar != null && aVar.C() == 1;
        StringBuilder sb7 = new StringBuilder("getFileSendStatus: isSend = ");
        sb7.append(true);
        sb7.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb7.append(new c4());
        m2.j("MicroMsg.FilePreviewUtil", sb7.toString(), null);
        dVarR0.field_status = 101;
        l5.aa().update(dVarR0.systemRowid, dVarR0);
        if (!ug0.g.class.isAssignableFrom(u.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(getViewModel(), new ug0.e(this)).a(u.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        u uVar = (u) ((ug0.g) c1VarA);
        if (uVar.N3(i8VarN.getMsgId())) {
            m2.s("MicroMsg.SendFileMsgSecondFSC", "addResumeSendMsg msg, " + i8VarN.getMsgId() + ", realTimeUpload:" + z16 + ", is already uploading!!!", null);
            return;
        }
        m2.j("MicroMsg.SendFileMsgSecondFSC", "addResumeSendMsg msg, " + i8VarN.getMsgId() + ", realTimeUpload:" + z16, null);
        uVar.M3().add(new v(i8VarN.V0(), i8VarN.getMsgId(), z16, true, null, 16, null));
        uVar.L3();
    }

    public void Ka(vv.b params) {
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "send file " + params.f386251b + ", " + params.f386250a, null);
        us4.i.d((SequenceLifecycleScope) ((n) this.f223028m).getValue(), null, new j(params, this, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ma(com.tencent.mm.storage.i8 r17, nt0.u6 r18) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ep4.l.Ma(com.tencent.mm.storage.i8, nt0.u6):void");
    }

    public void Na(String str, long j16, u6 u6Var) {
        if (!ug0.g.class.isAssignableFrom(u.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(getViewModel(), new ug0.e(this)).a(u.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((u) ((ug0.g) c1VarA)).N3(j16)) {
            m2.e("MicroMsg.SendFilePPC.SendFileMsgFeatureService", "uploading!!! msgid:" + j16, null);
            return;
        }
        i8 i8VarN = g0.U0.n(str, j16);
        if (i8VarN != null && i8VarN.S0() == 1) {
            Ma(i8VarN, u6Var);
            return;
        }
        StringBuilder sb6 = new StringBuilder("msg status maybe error, msgId:");
        sb6.append(j16);
        sb6.append(", status:");
        sb6.append(i8VarN != null ? Integer.valueOf(i8VarN.S0()) : null);
        m2.e("MicroMsg.SendFilePPC.SendFileMsgFeatureService", sb6.toString(), null);
        if (i8VarN != null && i8VarN.S0() == 2) {
            Ia(str, j16);
        }
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(fp4.k.class);
        set.add(u.class);
        set.add(fp4.a.class);
    }
}
