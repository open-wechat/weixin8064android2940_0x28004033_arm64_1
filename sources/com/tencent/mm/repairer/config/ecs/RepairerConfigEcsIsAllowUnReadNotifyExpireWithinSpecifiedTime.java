package com.tencent.mm.repairer.config.ecs;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ecs/RepairerConfigEcsIsAllowUnReadNotifyExpireWithinSpecifiedTime;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigEcsIsAllowUnReadNotifyExpireWithinSpecifiedTime extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EcsUnReadNotifyExpireWithinSpecifiedTimeSwitch";
    }

    @Override // ur4.g
    public String c() {
        return "\u670d\u52a1\u53f7\u901a\u77e5\u5230\u671f\u53d6\u6d88\u7f6e\u9876-\u5f00\u5173";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupEcs.class;
    }

    @Override // ur4.d
    public Object h() {
        String str = z.f182616a;
        return Integer.valueOf((c.a() || v9.f182561c) ? 2 : 0);
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u5f3a\u5236\u5173\u95ed", "\u5f3a\u5236\u6253\u5f00");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
