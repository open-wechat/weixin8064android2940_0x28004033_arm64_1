package com.tencent.mm.repairer.config.remark;

import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/remark/RepairerConfigRecommendRemarkCount;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigRecommendRemarkCount extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RecommendRemarkCount";
    }

    @Override // ur4.g
    public String c() {
        return "\u52a0\u597d\u53cb\u540e\u7528\u4e8e\u63d0\u53d6\u63a8\u8350\u7684\u6d88\u606f\u6570";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRemarkRecommendExpt.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 5;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_recommend_remark_msg_count_limit";
    }
}
