package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingFloatBallAutoCollapseDelayTime;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingFloatBallAutoCollapseDelayTime extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingFloatBallAutoCollapseDelayTime";
    }

    @Override // ur4.g
    public String c() {
        return "\u542c\u4e00\u542c\u6d6e\u7a97\u81ea\u52a8\u6536\u8d77\u5ef6\u8fdf\u65f6\u957f(\u79d2)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 7;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_minimize_window_auto_collapse_delay_sec_android";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("5\u79d2", "7\u79d2", "10\u79d2");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("5", "7", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
    }
}
