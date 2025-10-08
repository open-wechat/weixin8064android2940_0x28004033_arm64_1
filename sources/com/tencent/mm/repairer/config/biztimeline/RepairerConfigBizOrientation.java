package com.tencent.mm.repairer.config.biztimeline;

import com.tencent.mm.repairer.group.RepairerGroupBizTimeline;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/biztimeline/RepairerConfigBizOrientation;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigBizOrientation extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_BizOrientation";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u4e0b\u6389\u300e\u7981\u6b62Timeline\u6a2a\u5c4f\u300f\u4ee3\u7801";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupBizTimeline.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_biz_timeline_block_force_portrait_orientation";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5c4f\u853dtimeline\u7684\u6a2a\u5c4f", "\u4e0b\u6389\u4fee\u590d\u5e26\u4ee3\u7801\uff0c\u5141\u8bb8timeline\u6a2a\u5c4f");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
