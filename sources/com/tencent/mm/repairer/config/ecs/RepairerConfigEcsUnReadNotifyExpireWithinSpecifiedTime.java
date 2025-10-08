package com.tencent.mm.repairer.config.ecs;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ecs/RepairerConfigEcsUnReadNotifyExpireWithinSpecifiedTime;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigEcsUnReadNotifyExpireWithinSpecifiedTime extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EcsUnReadNotifyExpireWithinSpecifiedTime";
    }

    @Override // ur4.g
    public String c() {
        return "\u670d\u52a1\u53f7\u901a\u77e5\u5230\u671f\u53d6\u6d88\u7f6e\u9876\u65f6\u95f4";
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
        return c0.i("\u9ed8\u8ba4(\u73b0\u7f513\u5c0f\u65f6\uff0c\u73ab\u7470\u91d110\u5206\u949f)", "1\u5206\u949f", "5\u5206\u949f", "30\u5206\u949f");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3");
    }
}
