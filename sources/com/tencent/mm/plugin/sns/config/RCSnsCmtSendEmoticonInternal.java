package com.tencent.mm.plugin.sns.config;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/config/RCSnsCmtSendEmoticonInternal;", "Lur4/h;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RCSnsCmtSendEmoticonInternal extends h {
    @Override // ur4.g
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        return "RepairerConfig_SnsCmtSendEmoticonInternal";
    }

    @Override // ur4.g
    public String c() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        return "\u670b\u53cb\u5708\u8bc4\u8bba\u652f\u6301\u53d1\u8868\u8868\u60c5";
    }

    @Override // ur4.g
    public Class e() {
        SnsMethodCalculate.markStartTimeMs("getParentGroup", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        SnsMethodCalculate.markEndTimeMs("getParentGroup", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        return RepairerGroupSnsNew.class;
    }

    @Override // ur4.d
    public Object h() {
        SnsMethodCalculate.markStartTimeMs("getDefaultValue", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        SnsMethodCalculate.markEndTimeMs("getDefaultValue", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        return 1;
    }

    @Override // ur4.d
    public String j() {
        SnsMethodCalculate.markStartTimeMs("getExptKey", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        SnsMethodCalculate.markEndTimeMs("getExptKey", "com.tencent.mm.plugin.sns.config.RCSnsCmtSendEmoticonInternal");
        return "clicfg_sns_cmt_send_emoticon_internal";
    }
}
