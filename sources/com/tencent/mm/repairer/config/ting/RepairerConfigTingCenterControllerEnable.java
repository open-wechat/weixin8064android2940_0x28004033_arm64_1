package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingCenterControllerEnable;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingCenterControllerEnable extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingCenterControllerEnable";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u663e\u793a\u4e0b\u62c9\u4e2d\u63a7";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_taskbar_xlab_force_control";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u6839\u636e\u64ad\u653e\u884c\u4e3a\u51b3\u5b9a\u662f\u5426\u663e\u793a\u4e2d\u63a7", "\u663e\u793a\u4e2d\u63a7", "\u4e0d\u663e\u793a\u4e2d\u63a7");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
