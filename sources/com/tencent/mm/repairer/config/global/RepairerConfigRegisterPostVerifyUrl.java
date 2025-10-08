package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigRegisterPostVerifyUrl;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RepairerConfigRegisterPostVerifyUrl extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RegisterPostVerifyUrl";
    }

    @Override // ur4.g
    public String c() {
        return "\u5feb\u6377\u6ce8\u518c\u540e\u9a8c\u8bc1\u7684Url";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.d
    public Object h() {
        return "https://weixin110.qq.com/security/acct/newreadtemplate?t=literegverify/index";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_register_post_verify_url_and";
    }
}
