package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigViewOriginMediaSwitch;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigViewOriginMediaSwitch extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ViewOriginMediaSwitch";
    }

    @Override // ur4.g
    public String c() {
        return "\u67e5\u770b\u539f\u56fe/\u539f\u89c6\u9891\u662f\u5426\u9700\u8981\u7533\u8bf7\u5b58\u50a8\u6743\u9650";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf((((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0) ^ 1);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_view_origin_media_switch";
    }
}
