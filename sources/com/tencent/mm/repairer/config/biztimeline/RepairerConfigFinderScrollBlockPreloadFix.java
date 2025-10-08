package com.tencent.mm.repairer.config.biztimeline;

import com.tencent.mm.repairer.group.RepairerGroupBizTimeline;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/biztimeline/RepairerConfigFinderScrollBlockPreloadFix;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigFinderScrollBlockPreloadFix extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FinderScrollPreload";
    }

    @Override // ur4.g
    public String c() {
        return "\u5c4f\u853d\u5c01\u9762\u56fe\u9884\u52a0\u8f7d\u7684bug\u4fee\u590d";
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
        return "clicfg_biz_timeline_finder_scroll_block_preload_fix";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u4fdd\u6301\u4fee\u590d", "\u56de\u9000\u4fee\u590d\u5230\u65e7\u7248\u672c\uff0c\u9884\u52a0\u8f7d\u6982\u7387\u5931\u6548");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
