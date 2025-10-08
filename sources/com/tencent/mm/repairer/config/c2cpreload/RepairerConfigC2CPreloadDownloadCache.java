package com.tencent.mm.repairer.config.c2cpreload;

import com.tencent.mm.repairer.group.RepairerGroupC2CPreload;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/c2cpreload/RepairerConfigC2CPreloadDownloadCache;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigC2CPreloadDownloadCache extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_C2CPreloadDownloadCache";
    }

    @Override // ur4.g
    public String c() {
        return "\u9884\u4e0b\u8f7d\u5230\u7f13\u5b58\u76ee\u5f55";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupC2CPreload.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_c2c_preload_download_cache";
    }
}
