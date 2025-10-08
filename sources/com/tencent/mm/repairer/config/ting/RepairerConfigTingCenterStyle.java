package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingCenterStyle;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingCenterStyle extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingCenterStyle";
    }

    @Override // ur4.g
    public String c() {
        return "\u4e0b\u62c9\u4e2d\u63a7\u6837\u5f0f";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 2;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_taskbar_style";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u63a8\u8350\u6837\u5f0fV1", "\u97f3\u4e50/\u97f3\u9891\u56fe\u6807 + \u6700\u8fd1\u64ad\u653e");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "2");
    }
}
