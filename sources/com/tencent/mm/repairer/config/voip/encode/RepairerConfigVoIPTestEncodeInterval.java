package com.tencent.mm.repairer.config.voip.encode;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIPEncode;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/encode/RepairerConfigVoIPTestEncodeInterval;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigVoIPTestEncodeInterval extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_SetInterval_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u7f16\u7801\u53c2\u6570\u5207\u6362\u65f6\u95f4(s)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIPEncode.class;
    }

    @Override // ur4.d
    public Object h() {
        return 10;
    }

    @Override // ur4.c
    public List n() {
        return c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "60");
    }
}
