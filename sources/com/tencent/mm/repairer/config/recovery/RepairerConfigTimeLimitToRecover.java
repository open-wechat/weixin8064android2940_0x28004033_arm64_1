package com.tencent.mm.repairer.config.recovery;

import com.tencent.mm.repairer.group.RepairerGroupRecovery;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/recovery/RepairerConfigTimeLimitToRecover;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigTimeLimitToRecover extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TimeLimitToRecover";
    }

    @Override // ur4.g
    public String c() {
        return "crash\u540e\u6062\u590d\u5f53\u524d\u9875\u9762\u6709\u6548\u65f6\u95f4";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRecovery.class;
    }

    @Override // ur4.d
    public Object h() {
        return 2;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_time_limit_to_recover";
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("1", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "60");
    }
}
