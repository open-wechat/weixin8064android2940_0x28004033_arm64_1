package com.tencent.mm.repairer.config.ecs;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ecs/RepairerConfigEcsInitCGIGlobalSwitch;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigEcsInitCGIGlobalSwitch extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EcsInitCGIGlobalSwitch";
    }

    @Override // ur4.g
    public String c() {
        return "\u670d\u52a1\u53f7\u76d2\u5b50 ecsInitCGI \u6d4b\u8bd5\u5f00\u5173";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupEcs.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u5f3a\u5236\u8bf7\u6c42+\u65e0\u89c6\u65f6\u95f4\u6233\u4fdd\u62a4");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
