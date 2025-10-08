package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupStorage;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigGlobalStorageAvailableBytes;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RepairerConfigGlobalStorageAvailableBytes extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_StorageAvailableBytes";
    }

    @Override // ur4.g
    public String c() {
        return "\u5269\u4f59\u5b58\u50a8\u7a7a\u95f4\u6a21\u62df(MB)";
    }

    @Override // ur4.g
    public int d() {
        return 1;
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupStorage.class;
    }

    @Override // ur4.d
    public Object h() {
        return "10000";
    }
}
