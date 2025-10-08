package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupStorage;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigGlobalStorageRefreshInterval;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigGlobalStorageRefreshInterval extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_StorageCleanSessionRefreshInterval";
    }

    @Override // ur4.g
    public String c() {
        return "\u626b\u63cf\u7ed3\u679c\u7f13\u5b58\u591a\u4e45(\u79d2)";
    }

    @Override // ur4.g
    public int d() {
        return 2;
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupStorage.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 180;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_clean_refresh_interval";
    }
}
