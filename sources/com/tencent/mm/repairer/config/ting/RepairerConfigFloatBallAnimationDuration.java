package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigFloatBallAnimationDuration;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigFloatBallAnimationDuration extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FloatBallAnimationDuration";
    }

    @Override // ur4.g
    public String c() {
        return "\u6d6e\u7a97\u52a8\u753b\u65f6\u957fms";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 300;
    }

    @Override // ur4.c
    public List n() {
        return c0.k("200", "250", "280", "300", "2000");
    }
}
