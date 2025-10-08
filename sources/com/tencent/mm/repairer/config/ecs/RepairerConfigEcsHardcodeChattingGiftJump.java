package com.tencent.mm.repairer.config.ecs;

import com.tencent.mm.repairer.group.RepairerGroupEcs;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ecs/RepairerConfigEcsHardcodeChattingGiftJump;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigEcsHardcodeChattingGiftJump extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_EcsHardcodeChattingGiftJump";
    }

    @Override // ur4.g
    public String c() {
        return "\u4f1a\u8bdd\u52a0\u53f7\u793c\u7269\u8df3\u8f6c\u672c\u5730\u5f00\u5173";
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
        return c0.i("\u8ddf\u968f\u540e\u53f0\u5f00\u5173", "\u539f\u751f", "\u4eff\u539f\u751f");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
