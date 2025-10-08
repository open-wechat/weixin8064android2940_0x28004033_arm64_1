package com.tencent.mm.repairer.config.ecs;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ecs/RepairerConfigEcsDestroyFlutterImmediately;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigEcsDestroyFlutterImmediately extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EcsDestroyFlutterImmediately";
    }

    @Override // ur4.g
    public String c() {
        return "\u9000\u76d2\u5b50\u7acb\u5373\u9500\u6bc1Flutter";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupEcs.class;
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u6253\u5f00");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
