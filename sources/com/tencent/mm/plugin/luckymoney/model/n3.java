package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.R;
import wq4.nh5;
import wq4.nn3;

/* loaded from: classes10.dex */
public class n3 implements a5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f136806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f136807b;

    public n3(boolean z16, String str) {
        this.f136806a = z16;
        this.f136807b = str;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.a5
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.a5
    public int b(com.tencent.mm.modelbase.o oVar, com.tencent.mm.network.l0 l0Var) {
        nn3 nn3Var = (nn3) oVar.f66621b.f66604a;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gjq);
        String str = this.f136806a ? String.format("{\"retcode\":0,\"retmsg\":\"ok\",\"sendId\":\"1000039401201911277000281247819\",\"wishing\":\"%s\",\"isSender\":0,\"receiveStatus\":0,\"hbStatus\":2,\"statusMess\":\"\u7ed9\u4f60\u53d1\u4e86\u4e00\u4e2a\u7ea2\u5305\",\"hbType\":0,\"watermark\":\"\",\"scenePicSwitch\":1,\"preStrainFlag\":1,\"agree_duty\":{\"title\":\"\",\"service_protocol_wording\":\"\",\"service_protocol_url\":\"\",\"button_wording\":\"\",\"delay_expired_time\":0,\"agreed_flag\":1},\"sendUserName\":\"1@fackuser\",\"timingIdentifier\":\"BC1985F636763728826336B3251529F4\",\"showYearExpression\":1,\"expression_md5\":\"%s\",\"expression_type\":\"2\",\"showRecNormalExpression\":1}", string, this.f136807b) : String.format("{\"retcode\":0,\"retmsg\":\"ok\",\"sendId\":\"1000039401201911277000281247819\",\"wishing\":\"%s\",\"isSender\":0,\"receiveStatus\":0,\"hbStatus\":2,\"statusMess\":\"\u7ed9\u4f60\u53d1\u4e86\u4e00\u4e2a\u7ea2\u5305\",\"hbType\":0,\"watermark\":\"\",\"scenePicSwitch\":1,\"preStrainFlag\":1,\"agree_duty\":{\"title\":\"\",\"service_protocol_wording\":\"\",\"service_protocol_url\":\"\",\"button_wording\":\"\",\"delay_expired_time\":0,\"agreed_flag\":1},\"sendUserName\":\"1@fackuser\",\"timingIdentifier\":\"BC1985F636763728826336B3251529F4\",\"showYearExpression\":1,\"expression_md5\":\"\",\"showRecNormalExpression\":1}", string);
        nh5 nh5Var = new nh5();
        nh5Var.d(str.getBytes());
        nn3Var.f405824d = nh5Var;
        l0Var.onGYNetEnd(0, 0, 0, "", oVar, null);
        return 0;
    }
}
