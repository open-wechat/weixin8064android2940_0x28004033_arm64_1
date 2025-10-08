package com.tencent.mm.repairer.config.c2cpreload;

import com.tencent.mm.repairer.group.RepairerGroupC2CPreload;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/c2cpreload/RepairerConfigC2CPreloadServerPriority;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigC2CPreloadServerPriority extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Global_C2CPreload_DefaultServerPriority";
    }

    @Override // ur4.g
    public String c() {
        return "\u9ed8\u8ba4\u540e\u53f0\u4f18\u5148\u7ea7\uff08\u540e\u53f0\u6ca1\u6709msgPd\u65f6\u751f\u6548\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupC2CPreload.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u4e0d\u9884\u52a0\u8f7d", "\u4f4e\u4f18\u5148\u7ea7", "\u4e2d\u4f18\u5148\u7ea7", "\u9ad8\u4f18\u5148\u7ea7");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "40", "50");
    }
}
