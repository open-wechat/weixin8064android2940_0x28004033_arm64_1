package com.tencent.mm.repairer.config.remark;

import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/remark/RepairerConfigRecommendRemarkChattingTimeLimit;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigRecommendRemarkChattingTimeLimit extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RecommendRemarkChattingTimeLimit";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u573a\u666f\u53ef\u751f\u6210\u63a8\u8350\u7684\u65f6\u95f4(\u5206\u949f)";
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
        return 1440;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_recommend_remark_chatting_time_limit";
    }
}
