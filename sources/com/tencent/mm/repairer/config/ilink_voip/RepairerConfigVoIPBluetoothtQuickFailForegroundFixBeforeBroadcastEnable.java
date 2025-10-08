package com.tencent.mm.repairer.config.ilink_voip;

import com.tencent.mm.repairer.group.RepairerGroupILinkVoIP;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ilink_voip/RepairerConfigVoIPBluetoothtQuickFailForegroundFixBeforeBroadcastEnable;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPBluetoothtQuickFailForegroundFixBeforeBroadcastEnable extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VoIP_Bluetooth_Quick_Fail_Pull_Videoactivity_Fix_Broadcast_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u542f\u7528\u65e0\u6cd5\u62c9\u8d77 videoActivity \u4fee\u590d(\u64ad\u62a5\u524d)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupILinkVoIP.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ilink_bluetooth_fail_foreground_before_broadcast";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u5b9e\u9a8c\u914d\u7f6e", "\u5f00\u542f");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("-1", "0", "1");
    }
}
