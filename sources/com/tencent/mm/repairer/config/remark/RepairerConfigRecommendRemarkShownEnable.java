package com.tencent.mm.repairer.config.remark;

import com.tencent.mm.repairer.group.RepairerGroupRemark;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/remark/RepairerConfigRecommendRemarkShownEnable;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigRecommendRemarkShownEnable extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RecommendRemarkShownEnable";
    }

    @Override // ur4.g
    public String c() {
        return "\u3010\u667a\u80fd\u5907\u6ce8\u3011\u5f3a\u5236\u5c55\u793a\u63a8\u8350\u7ed3\u679c";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRemark.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u5ffd\u7565\u66dd\u5149\u4e0e\u6dfb\u52a0\u65f6\u95f4", "\u4ec5\u5ffd\u7565\u6dfb\u52a0\u65f6\u95f4");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
