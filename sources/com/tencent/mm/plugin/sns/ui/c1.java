package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.mv5;

/* loaded from: classes4.dex */
public class c1 implements yf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f158251a;

    public c1(l1 l1Var) {
        this.f158251a = l1Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yf
    public void a(ny3.a aVar) throws NoSuchAlgorithmException {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$4");
        SnsInfo snsInfo = (SnsInfo) this.f158251a.f159697l.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "onCommentSend click type: %d", Integer.valueOf(aVar.a()));
        String strD = aVar.d();
        if (!aVar.f()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseTimeLine", "onCommentSend tosendText is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$4");
            return;
        }
        mv5 commentInfo = this.f158251a.f159697l.getCommentInfo();
        SnsObject snsObjectE = com.tencent.mm.plugin.sns.model.s5.e(snsInfo);
        if (tv0.w.d((commentInfo.f405210m == 0 && commentInfo.f405215r == 0) ? 708 : 709).f367140c == 708) {
            pw3.x0.V(snsInfo);
            int i16 = snsInfo.field_type;
            snsInfo.isAd();
            snsInfo.getUxinfo();
            int i17 = snsObjectE.LikeCount;
        } else {
            pw3.x0.V(snsInfo);
            int i18 = snsInfo.field_type;
            snsInfo.isAd();
            snsInfo.getUxinfo();
            int i19 = snsObjectE.LikeCount;
        }
        com.tencent.mm.plugin.sns.model.s7 s7Var = this.f158251a.f159689d;
        if (s7Var != null) {
            com.tencent.mm.plugin.sns.statistics.o oVarA = s7Var.a();
            oVarA.getClass();
            SnsMethodCalculate.markStartTimeMs("onCommentSendEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("onCommentSendEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            } else {
                oVarA.E0.add(snsInfo.getLocalid());
                oVarA.B0 = oVarA.D0.size();
                oVarA.w(snsInfo);
                SnsMethodCalculate.markEndTimeMs("onCommentSendEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            }
        }
        int commentFlag = this.f158251a.f159697l.getCommentFlag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "onCommentSend click %s", Integer.valueOf(commentFlag));
        if (com.tencent.mm.plugin.sns.ui.widget.q2.g(commentFlag, 8)) {
            aVar.i(strD.substring(this.f158251a.f159697l.getCommentAtPrefix().length()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "send atFriend ad timeline comment", null);
            com.tencent.mm.plugin.sns.model.d6.q(snsInfo, 16, aVar, this.f158251a.f159697l.getCommentInfo(), commentFlag, 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "send timeline comment", null);
            com.tencent.mm.plugin.sns.model.d6.q(snsInfo, snsInfo.isAd() ? 8 : 2, aVar, this.f158251a.f159697l.getCommentInfo(), commentFlag, 0);
        }
        l1 l1Var = this.f158251a;
        pp ppVar = l1Var.f159696k;
        hy hyVar = l1Var.f159699n;
        Runnable runnable = hyVar != null ? hyVar.f158736k : null;
        ppVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doWhileSendComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ppVar.f160243a.a2("");
        if (runnable != null) {
            ((ey) runnable).run();
        }
        SnsMethodCalculate.markEndTimeMs("doWhileSendComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        this.f158251a.g();
        l1 l1Var2 = this.f158251a;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        String str = l1Var2.f159702q;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Iterator it = l1.B.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                t1 t1Var = (t1) it.next();
                l1 l1Var3 = this.f158251a;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                String str2 = l1Var3.f159702q;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                if (str2.equals(t1Var.f160631a)) {
                    ((LinkedList) l1.B).remove(t1Var);
                    break;
                }
            }
        }
        if (snsInfo.isAd()) {
            nr3.z2.f313937a.d(snsInfo);
            if (snsInfo.isAdIpInteractVideo() && !pw3.l0.n()) {
                pw3.l0.n0();
            }
            if (snsInfo.isAdIpInteractVideo()) {
                SnsMethodCalculate.markStartTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                wz3.c2.f418335w.c(snsInfo, 3, 1);
                SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
            }
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.n(pw3.x0.t0(snsInfo.field_snsId));
        snsInfo.field_withTa = System.currentTimeMillis() + "";
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).T3(snsInfo, kt4.b.f294021d);
        SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$4");
    }
}
