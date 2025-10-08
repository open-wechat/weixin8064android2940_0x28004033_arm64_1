package com.tencent.mm.plugin.appbrand.appusage;

import wq4.eu6;
import wq4.fu6;
import wq4.gi3;

/* loaded from: classes8.dex */
public class g2 extends i3 {

    /* renamed from: m */
    public final /* synthetic */ com.tencent.mm.plugin.newtips.model.k f72035m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(fu6 fu6Var, com.tencent.mm.plugin.newtips.model.k kVar) {
        super(fu6Var);
        this.f72035m = kVar;
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        fu6 fu6Var;
        gi3 gi3Var = (gi3) fVar;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewTipsUpdate", "acc not Ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "onCgiBack, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (gi3Var == null || (fu6Var = gi3Var.f399946d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewTipsUpdate", "null == resp || null == resp.msg_info", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "extInfo:%s, update_interval_time:%d", fu6Var.f399410g, Integer.valueOf(gi3Var.f399947e));
        fu6 fu6Var2 = gi3Var.f399946d;
        int i18 = h2.f72049d + 1;
        h2.f72049d = i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "updateRate:%d", Integer.valueOf(i18));
        String str2 = fu6Var2.f399410g;
        com.tencent.mm.plugin.newtips.model.k kVar = this.f72035m;
        kVar.field_extInfo = str2;
        eu6 eu6Var = fu6Var2.f399409f;
        if (eu6Var != null) {
            String str3 = eu6Var.f398522e;
            kVar.field_title = str3;
            String str4 = eu6Var.f398523f;
            kVar.field_icon_url = str4;
            int i19 = eu6Var.f398521d;
            kVar.field_showType = i19;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "title:%s, icon_url:%s, show_type:%d", str3, str4, Integer.valueOf(i19));
        }
        long j16 = gi3Var.f399947e * 1000;
        if (j16 >= 60000) {
            h2.f72048c = j16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNewTipsUpdate", "updateNewTips uniqueId:%s", kVar.field_uniqueId);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().getClass();
        nc3.b bVarFa = jc3.i.fa();
        bVarFa.getClass();
        bVarFa.update(kVar.systemRowid, kVar);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().n(43);
    }
}
