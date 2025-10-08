package com.tencent.mm.repairer.group;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.h0;
import ur4.f;
import wq4.ad5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/group/RepairerGroupPay;", "Lur4/f;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerGroupPay extends f {
    @Override // ur4.g
    public String b() {
        return "RepairerGroup_Pay";
    }

    @Override // ur4.g
    public String c() {
        return "\u652f\u4ed8";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMain.class;
    }

    public final List g() {
        ArrayList arrayList = new ArrayList();
        ad5 ad5Var = new ad5();
        ad5Var.f394669d = "RepairerGroup_OldPay";
        ad5Var.f394670e = "\u5fae\u4fe1\u652f\u4ed8\u8c03\u8bd5";
        ad5Var.f394671f = 1;
        LinkedList linkedList = ad5Var.f394674i;
        ad5 ad5Var2 = new ad5();
        ad5Var2.f394669d = "RepairerConfig_Pay_KindaConfigEnable_Int";
        ad5Var2.f394670e = "\u8de8\u5e73\u53f0\u672c\u5730\u5f00\u5173\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var2.f394671f = 3;
        LinkedList values = ad5Var2.f394672g;
        o.f(values, "values");
        h0.v(values, new String[]{"0", "1", "2"});
        linkedList.add(ad5Var2);
        ad5 ad5Var3 = new ad5();
        ad5Var3.f394669d = "RepairerConfig_Pay_993TEST_Int";
        ad5Var3.f394670e = "993\u652f\u4ed8-\u56fd\u5bc6\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var3.f394671f = 3;
        LinkedList values2 = ad5Var3.f394672g;
        o.f(values2, "values");
        h0.v(values2, new String[]{"0", "1", "2"});
        linkedList.add(ad5Var3);
        ad5 ad5Var4 = new ad5();
        ad5Var4.f394669d = "RepairerGroup_PayLuckyMoney";
        ad5Var4.f394670e = "\u7ea2\u5305\u8c03\u8bd5";
        ad5Var4.f394671f = 1;
        LinkedList linkedList2 = ad5Var4.f394674i;
        ad5 ad5Var5 = new ad5();
        ad5Var5.f394669d = "RepairerConfig_Pay_LuckyMoneyEnvelopeFirstGuide_Int";
        ad5Var5.f394670e = "\u7ea2\u5305\u5c01\u9762\u6559\u80b2\u52a8\u753b\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var5.f394671f = 3;
        LinkedList values3 = ad5Var5.f394672g;
        o.f(values3, "values");
        h0.v(values3, new String[]{"0", "1", "2"});
        linkedList2.add(ad5Var5);
        ad5 ad5Var6 = new ad5();
        ad5Var6.f394669d = "RepairerConfig_Pay_LuckyMoneyEnvelopePreviewVideo_Int";
        ad5Var6.f394670e = "\u7ea2\u5305\u5c01\u9762\u81ea\u52a8\u9884\u89c8\u89c6\u9891\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var6.f394671f = 3;
        LinkedList values4 = ad5Var6.f394672g;
        o.f(values4, "values");
        h0.v(values4, new String[]{"0", "1", "2"});
        linkedList2.add(ad5Var6);
        linkedList.add(ad5Var4);
        ad5 ad5Var7 = new ad5();
        ad5Var7.f394669d = "RepairerConfig_Pay_YSFDebugEnv_Int";
        ad5Var7.f394670e = "ysf\u8c03\u8bd5\u73af\u5883\uff080\uff1a\u6b63\u5f0f\u30011\uff1a\u6d4b\u8bd5\uff09";
        ad5Var7.f394671f = 3;
        LinkedList values5 = ad5Var7.f394672g;
        o.f(values5, "values");
        h0.v(values5, new String[]{"0", "1"});
        linkedList.add(ad5Var7);
        ad5 ad5Var8 = new ad5();
        ad5Var8.f394669d = "RepairerConfig_Pay_UseBiometricPrompt_Int";
        ad5Var8.f394670e = "\u5f3a\u5236\u4f7f\u7528BiometricPrompt\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u4f7f\u7528\u30012\uff1a\u4e0d\u4f7f\u7528\uff09";
        ad5Var8.f394671f = 3;
        LinkedList values6 = ad5Var8.f394672g;
        o.f(values6, "values");
        h0.v(values6, new String[]{"0", "1", "2"});
        linkedList.add(ad5Var8);
        ad5 ad5Var9 = new ad5();
        ad5Var9.f394669d = "RepairerConfig_Pay_KindaHotReload_Int";
        ad5Var9.f394670e = "kinda hot reload\uff080\uff1a\u5173\u95ed\u30011\uff1a\u5f00\u542f\uff09";
        ad5Var9.f394671f = 3;
        LinkedList values7 = ad5Var9.f394672g;
        o.f(values7, "values");
        h0.v(values7, new String[]{"0", "1"});
        linkedList.add(ad5Var9);
        ad5 ad5Var10 = new ad5();
        ad5Var10.f394669d = "RepairerActivity_PayDebugUI";
        ad5Var10.f394670e = "\u652f\u4ed8\u8c03\u8bd5\u9875\u9762";
        ad5Var10.f394671f = 2;
        ad5Var10.f394672g.add("com.tencent.mm.plugin.repairer.ui.RepairerPayDebugUI");
        linkedList.add(ad5Var10);
        ad5 ad5Var11 = new ad5();
        ad5Var11.f394669d = "RepairerConfig_Pay_HoneyPayCross_Int";
        ad5Var11.f394670e = "\u4eb2\u5c5e\u5361\u8de8\u5e73\u53f0\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var11.f394671f = 3;
        LinkedList values8 = ad5Var11.f394672g;
        o.f(values8, "values");
        h0.v(values8, new String[]{"0", "1", "2"});
        linkedList.add(ad5Var11);
        ad5 ad5Var12 = new ad5();
        ad5Var12.f394669d = "RepairerConfig_Pay_FaceCheckCross_Int";
        ad5Var12.f394670e = "\u4eba\u8138\u8de8\u5e73\u53f0\uff080\uff1a\u9ed8\u8ba4\u30011\uff1a\u5f00\u542f\u30012\uff1a\u5173\u95ed\uff09";
        ad5Var12.f394671f = 3;
        LinkedList values9 = ad5Var12.f394672g;
        o.f(values9, "values");
        h0.v(values9, new String[]{"0", "1", "2"});
        linkedList.add(ad5Var12);
        ad5 ad5Var13 = new ad5();
        ad5Var13.f394669d = "RepairerConfig_Pay_UnionTransfer_Int";
        ad5Var13.f394670e = "\u5f3a\u5236\u6253\u5f00\u4e92\u901a\u8f6c\u8d26\uff080\uff1a\u4e0d\u5f3a\u5236\u6253\u5f00\u30011\uff1a\u5f3a\u5236\u6253\u5f00\uff09";
        ad5Var13.f394671f = 3;
        LinkedList values10 = ad5Var13.f394672g;
        o.f(values10, "values");
        h0.v(values10, new String[]{"0", "1"});
        linkedList.add(ad5Var13);
        arrayList.add(ad5Var);
        ad5 ad5Var14 = new ad5();
        ad5Var14.f394669d = "RepairerActivity_PaySetEnvId";
        ad5Var14.f394670e = "\u8bbe\u7f6e\u6d4b\u8bd5\u73af\u5883ID";
        ad5Var14.f394671f = 2;
        ad5Var14.f394672g.add("com.tencent.mm.plugin.paytest.ui.PayTestEnvInfoSettingUI");
        arrayList.add(ad5Var14);
        ad5 ad5Var15 = new ad5();
        ad5Var15.f394669d = "RepairerActivity_SetH5Proxy";
        ad5Var15.f394670e = "\u5f00\u542f\u6d4b\u8bd5H5\u4ee3\u7406";
        ad5Var15.f394671f = 2;
        ad5Var15.f394672g.add("com.tencent.mm.plugin.paytest.ui.SetH5ProxySettingUI");
        arrayList.add(ad5Var15);
        return arrayList;
    }
}
