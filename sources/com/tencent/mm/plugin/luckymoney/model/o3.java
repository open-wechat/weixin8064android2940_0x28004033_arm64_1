package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.R;
import wq4.nh5;
import wq4.nn3;

/* loaded from: classes10.dex */
public class o3 implements a5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f136822a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f136823b;

    public o3(boolean z16, String str) {
        this.f136822a = z16;
        this.f136823b = str;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.a5
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.a5
    public int b(com.tencent.mm.modelbase.o oVar, com.tencent.mm.network.l0 l0Var) {
        nn3 nn3Var = (nn3) oVar.f66621b.f66604a;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gjq);
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gn_);
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gn7);
        String str = this.f136822a ? String.format("{\"retcode\":0,\"retmsg\":\"ok\",\"sendId\":\"1000039401201911277000281247819\",\"amount\":888,\"recNum\":1,\"recAmount\":1,\"totalNum\":1,\"totalAmount\":888,\"hasWriteAnswer\":0,\"hbType\":0,\"isSender\":0,\"isContinue\":0,\"receiveStatus\":2,\"hbStatus\":4,\"statusMess\":\"\",\"wishing\":\"%s\",\"receiveId\":\"1000039401000911277000281247819\",\"headTitle\":\"\",\"canShare\":0,\"operationHeader\":[],\"record\":[],\"watermark\":\"\",\"jumpChange\":1,\"changeWording\":\"%s\",\"sendUserName\":\"1@fackuser\",\"changeUrl\":\"weixin:\\/\\/wxpay\\/change\",\"real_name_info\":{\"guide_flag\":0},\"sessionUserName\":\"1@fackuser\",\"jumpChangeType\":1,\"changeIconUrl\":\"\",\"showSourceOpen\":{\"source\":{\"subType\":0,\"sourceObject\":{\"detailImage\":\"\",\"detailImageMd5\":\"\"}, \"detail_link_type\":\"%s\",\"detail_link_appname\":\"%s\",\"detail_link_url\":\"%s\",\"detail_link_title\":\"%s\"},\"operation\":{\"name\":\"%s\",\"type\":\"Text\",\"content\":\"%s\",\"enable\":1,\"iconUrl\":\"\",\"ossKey\":4294967295}},\"expression_md5\":\"%s\",\"expression_type\":0,\"showYearExpression\":1,\"showOpenNormalExpression\":1,\"enableAnswerByExpression\":1,\"enableAnswerBySelfie\":0}", string, string2, "0", "", "", "", string3, "", this.f136823b) : String.format("{\"retcode\":0,\"retmsg\":\"ok\",\"sendId\":\"1000039401201911277000281247819\",\"amount\":888,\"recNum\":1,\"recAmount\":1,\"totalNum\":1,\"totalAmount\":888,\"hasWriteAnswer\":0,\"hbType\":0,\"isSender\":0,\"isContinue\":0,\"receiveStatus\":2,\"hbStatus\":4,\"statusMess\":\"\",\"wishing\":\"%s\",\"receiveId\":\"1000039401000911277000281247819\",\"headTitle\":\"\",\"canShare\":0,\"operationHeader\":[],\"record\":[],\"watermark\":\"\",\"jumpChange\":1,\"changeWording\":\"%s\",\"sendUserName\":\"1@fackuser\",\"changeUrl\":\"weixin:\\/\\/wxpay\\/change\",\"real_name_info\":{\"guide_flag\":0},\"sessionUserName\":\"1@fackuser\",\"jumpChangeType\":1,\"changeIconUrl\":\"\",\"showSourceOpen\":{\"source\":{\"subType\":0,\"sourceObject\":{\"detailImage\":\"\",\"detailImageMd5\":\"\"},\"detail_link_type\":\"%s\",\"detail_link_appname\":\"%s\",\"detail_link_url\":\"%s\",\"detail_link_title\":\"%s\"},\"operation\":{\"name\":\"%s\",\"type\":\"Text\",\"content\":\"%s\",\"enable\":1,\"iconUrl\":\"\",\"ossKey\":4294967295}},\"expression_md5\":\"\",\"expression_type\":0,\"showYearExpression\":1,\"showOpenNormalExpression\":1,\"enableAnswerByExpression\":1,\"enableAnswerBySelfie\":0}", string, string2, "0", "", "", "", string3, "");
        nh5 nh5Var = new nh5();
        nh5Var.d(str.getBytes());
        nn3Var.f405824d = nh5Var;
        l0Var.onGYNetEnd(0, 0, 0, "", oVar, null);
        return 0;
    }
}
