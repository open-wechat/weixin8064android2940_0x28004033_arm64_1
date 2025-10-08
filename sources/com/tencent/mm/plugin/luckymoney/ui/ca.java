package com.tencent.mm.plugin.luckymoney.ui;

import java.util.Map;
import wq4.ha5;
import wq4.x63;

/* loaded from: classes10.dex */
public final class ca implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138133a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.f f138134b;

    public ca(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, com.tencent.mm.plugin.luckymoney.model.f fVar) {
        this.f138133a = luckyMoneyNewPrepareUI;
        this.f138134b = fVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        Object[] objArr = new Object[2];
        objArr[0] = fVar2 != null ? Integer.valueOf(fVar2.f66520a) : null;
        objArr[1] = fVar2 != null ? Integer.valueOf(fVar2.f66521b) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cerrType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", objArr);
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138133a;
        if (luckyMoneyNewPrepareUI.isFinishing() || luckyMoneyNewPrepareUI.isDestroyed() || fVar2 == null || (fVar = fVar2.f66523d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cisFinishing() || isDestroyed() || cgiBack.resp == null", null);
            return Boolean.TRUE;
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, failed", null);
            return Boolean.TRUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, resp.cover_info_buff_base64: %s", ((x63) fVar).f414054d);
        i13.f fVar3 = (i13.f) bv4.n0.c(i13.f.class);
        x63 x63Var = (x63) fVar2.f66523d;
        ha5 ha5VarDa = ((com.tencent.mm.plugin.luckymoney.model.r2) fVar3).da(x63Var != null ? x63Var.f414054d : null);
        if (ha5VarDa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, coverInfoDetailCgi is null", null);
            return Boolean.TRUE;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyNewPrepareUI.f137602y0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cmMsgXml is null", null);
            return Boolean.TRUE;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(luckyMoneyNewPrepareUI.f137602y0, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cvalues is null", null);
            return Boolean.TRUE;
        }
        String str2 = (String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid");
        com.tencent.mm.plugin.luckymoney.model.f fVar4 = this.f138134b;
        String str3 = fVar4.f136601m;
        String str4 = luckyMoneyNewPrepareUI.f137593u1;
        String str5 = ha5VarDa.f400676p;
        String str6 = fVar4.f136602n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0c order_xml paymsgid\uff1a %s\uff0ccgi_sendid : %s , order_sendid: %s , cgi_xml packet_id : %s , cgi_pakcetid: %s", str2, str3, str4, str5, str6);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            String str7 = fVar4.f136601m;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str7) && !com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                if (kotlin.jvm.internal.o.b(str2, luckyMoneyNewPrepareUI.f137593u1) && kotlin.jvm.internal.o.b(str7, luckyMoneyNewPrepareUI.f137593u1) && kotlin.jvm.internal.o.b(str6, ha5VarDa.f400676p)) {
                    String str8 = luckyMoneyNewPrepareUI.f137602y0;
                    x63 x63Var2 = (x63) fVar2.f66523d;
                    luckyMoneyNewPrepareUI.f137602y0 = ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).ob(str8, "<coverinfo>", "</coverinfo>", rn0.q.g(x63Var2 != null ? x63Var2.f414054d : null));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31063, str2, 1, 5);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cpakcetid or send_id not match", null);
                }
                return Boolean.TRUE;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cUtil.isNullOrNil(payMsgid) || Util.isNullOrNil(cgi.getMSendId()) || Util.isNullOrNil(cgi.getMPacketId())", null);
        return Boolean.TRUE;
    }
}
