package com.tencent.mm.repairer.config.voip.setting;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIP;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/setting/RepairerConfigVoIPProfileReport;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPProfileReport extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_ProfileGranularity_Int";
    }

    @Override // ur4.g
    public String c() {
        return "VoIP\u6e29\u5ea6\u91c7\u96c6\u7c92\u5ea6";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIP.class;
    }

    @Override // ur4.d
    public Object h() {
        return 60;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_xsetting_battery_capture_granularity";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u7ec6\u7c92\u5ea6", "\u5b9e\u9a8c\u914d\u7f6e", "\u7c97\u7c92\u5ea6");
    }

    @Override // ur4.c
    public List n() {
        return c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "0", "60");
    }
}
