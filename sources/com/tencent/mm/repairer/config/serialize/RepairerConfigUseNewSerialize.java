package com.tencent.mm.repairer.config.serialize;

import com.tencent.mm.repairer.group.RepairerGroupSerialize;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/serialize/RepairerConfigUseNewSerialize;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigUseNewSerialize extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_UseNewSerialize";
    }

    @Override // ur4.g
    public String c() {
        return "\u4f7f\u7528\u65b0\u5e8f\u5217\u5316\u89e3\u6790\u65b9\u6848\uff08\u4fee\u6539\u540e\u9700\u624b\u52a8\u70b9\u51fb\u66f4\u65b0\u624d\u80fd\u751f\u6548\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSerialize.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        int i17 = 1;
        if (!((i16 == 788529167 || i16 == 788529166) || c.a()) && !y8.a(z.f182623h)) {
            i17 = 0;
        }
        return Integer.valueOf(i17);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_serialize_use_new";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u65e7\u65b9\u6848", "\u65b0\u65b9\u6848");
    }
}
