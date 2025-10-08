package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import com.tencent.mm.autogen.events.WebviewReportTmplTransferEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import wq4.ex5;
import wq4.q84;

/* loaded from: classes4.dex */
public class r2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154866d;

    /* renamed from: e */
    public final TimeLineObject f154867e;

    /* renamed from: f */
    public TimeLineObject f154868f;

    /* renamed from: g */
    public final int f154869g;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f154871i;

    /* renamed from: n */
    public final WebviewReportPublisherIdEvent f154873n;

    /* renamed from: o */
    public final WebviewReportTmplTransferEvent f154874o;

    /* renamed from: p */
    public final int f154875p;

    /* renamed from: x */
    public final IListener f154883x;

    /* renamed from: y */
    public final IListener f154884y;

    /* renamed from: h */
    public long f154870h = 0;

    /* renamed from: m */
    public boolean f154872m = false;

    /* renamed from: q */
    public final HashMap f154876q = new HashMap();

    /* renamed from: r */
    public int f154877r = 0;

    /* renamed from: s */
    public String f154878s = "";

    /* renamed from: t */
    public final HashMap f154879t = new HashMap();

    /* renamed from: u */
    public final HashMap f154880u = new HashMap();

    /* renamed from: v */
    public final HashMap f154881v = new HashMap();

    /* renamed from: w */
    public String f154882w = "";

    /* JADX WARN: Removed duplicated region for block: B:209:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r2(java.lang.String r20, int r21, int r22, java.util.List r23, com.tencent.mm.protocal.protobuf.TimeLineObject r24, int r25, java.lang.String r26, int r27, java.util.LinkedList r28, int r29, wq4.r84 r30, boolean r31, java.util.LinkedList r32, wq4.cx5 r33, com.tencent.mm.protobuf.g r34, java.lang.String r35, int r36, java.lang.String r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 1493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.r2.<init>(java.lang.String, int, int, java.util.List, com.tencent.mm.protocal.protobuf.TimeLineObject, int, java.lang.String, int, java.util.LinkedList, int, wq4.r84, boolean, java.util.LinkedList, wq4.cx5, com.tencent.mm.protobuf.g, java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    public static /* synthetic */ HashMap K(r2 r2Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        HashMap map = r2Var.f154880u;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return map;
    }

    public static void L(r2 r2Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        r2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkRemoveQRListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        if (r2Var.f154880u.isEmpty()) {
            r2Var.f154883x.dead();
            r2Var.f154884y.dead();
            if (r2Var.f154877r != 0 && !x8.K0(r2Var.f154878s)) {
                TimeLineObject timeLineObject = r2Var.f154868f;
                wq4.d8 d8Var = timeLineObject.AppInfo;
                String str = d8Var == null ? "" : d8Var.f397209d;
                int size = timeLineObject.ContentObj.f408750h.size();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPost", "report qrCodeImgSns(13627), snsId:%s, size:%d, info:%s, appId:%s", r2Var.f154868f.Id, Integer.valueOf(size), r2Var.f154878s, str);
                j50.x xVar = (j50.x) bv4.n0.c(j50.x.class);
                String str2 = String.format(Locale.US, "%s,%d,%s,%s", r2Var.f154868f.Id, Integer.valueOf(size), r2Var.f154878s, str);
                ((i50.u) xVar).getClass();
                com.tencent.mm.modelstat.l0.g(13627, str2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkRemoveQRListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
    }

    public static int M(r2 r2Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        r2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getSourceMap", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        Integer num = (Integer) r2Var.f154881v.get(Integer.valueOf(i16));
        if (num == null) {
            SnsMethodCalculate.markEndTimeMs("getSourceMap", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        } else {
            i17 = num.intValue();
            SnsMethodCalculate.markEndTimeMs("getSourceMap", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        }
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return i17;
    }

    public static void N(r2 r2Var, String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        r2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("reportMultiMediaInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        o73.o oVar = new o73.o();
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        long j16 = r2Var.f154870h;
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        oVar.f317177d = j16;
        oVar.f317178e = 1;
        oVar.f317179f = i16;
        oVar.f317182i = ((q84) r2Var.f154879t.get(str)).f408102g;
        oVar.f317185o = str3;
        if (((ex5) r2Var.f154866d.f66621b.f66604a).f398592d != null) {
            oVar.f317186p = r12.CreateTime;
        }
        oVar.f317187q = 0;
        oVar.f317188r = 0;
        oVar.f317195y = str2;
        if (l4.ic().G1(r2Var.O()) != null) {
            ((r50.e) ((s50.f) bv4.n0.c(s50.f.class))).aa(oVar, 3, r9.getCreateTime(), str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsPost", "report error", null);
        }
        SnsMethodCalculate.markEndTimeMs("reportMultiMediaInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
    }

    public int O() {
        SnsMethodCalculate.markStartTimeMs("getLocalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        SnsMethodCalculate.markEndTimeMs("getLocalId", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return this.f154869g;
    }

    public final void P(long j16, LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("reportEcsSnsPostInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str)) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("ecs_share_wxec_action", "ecs_event_succ", new t2(this, j16, str), 12, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportEcsSnsPostInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        this.f154871i = u0Var;
        int iDispatch = dispatch(sVar, this.f154866d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
        return 209;
    }

    /* JADX WARN: Removed duplicated region for block: B:499:0x053a  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r32, int r33, int r34, java.lang.String r35, com.tencent.mm.network.v0 r36, byte[] r37) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2972
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.r2.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
