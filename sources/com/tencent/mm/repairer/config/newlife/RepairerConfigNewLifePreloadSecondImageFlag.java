package com.tencent.mm.repairer.config.newlife;

import com.tencent.mm.repairer.group.RepairerGroupNewLife;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/newlife/RepairerConfigNewLifePreloadSecondImageFlag;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigNewLifePreloadSecondImageFlag extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_NewLifePreloadSecondImageFlag";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u9884\u52a0\u8f7d\u7b2c\u4e8c\u7b2c\u4e09\u5f20\u56fe\u7247";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupNewLife.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_biz_newlife_preload_second_image_flag_android";
    }
}
