package com.tencent.mm.repairer.config.ilink_voip;

import com.tencent.mm.repairer.group.RepairerGroupILinkVoIP;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ilink_voip/RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VoIPMP_Always_Refresh_TTS_Result_Enable_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u6bcf\u6b21\u90fd\u6e05\u9664 TTS \u6587\u672c\u8f6c\u8bed\u97f3\u7684\u7f13\u5b58";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupILinkVoIP.class;
    }

    @Override // ur4.d
    public Object h() {
        return -1;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u5f00\u542f");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("-1", "1");
    }
}
