package com.tencent.mm.repairer.config.mjtemplate;

import com.tencent.mm.repairer.group.RepairerGroupMJTemplate;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjtemplate/RepairerConfigSnsEditVideoJumpSecondCutMaxDuration;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigSnsEditVideoJumpSecondCutMaxDuration extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SnsEditVideoJumpSecondCutMaxDuration";
    }

    @Override // ur4.g
    public String c() {
        return "\u670b\u53cb\u5708\u89c6\u9891\u8df3\u8f6c\u79d2\u526a\u7ee7\u7eed\u7f16\u8f91\u6700\u5927\u65f6\u957f(\u79d2)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJTemplate.class;
    }

    @Override // ur4.d
    public Object h() {
        return 30;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_phoneix_sns_video_duration";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u9ed8\u8ba4(\u8d70X\u5b9e\u9a8c)", "\u5f3a\u5236\u65b0\u914d\u7f6e", "\u5f3a\u5236\u65e7\u914d\u7f6e");
    }

    @Override // ur4.c
    public List n() {
        return c0.k(PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "60", PayuSecureEncrypt.ENCRYPT_VERSION_HASH);
    }
}
