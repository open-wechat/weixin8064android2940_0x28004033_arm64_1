package com.tencent.mm.repairer.config.ilink_voip;

import com.tencent.mm.repairer.group.RepairerGroupILinkVoIP;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ilink_voip/RepairerConfigVoIPMPNewComingVolume;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigVoIPMPNewComingVolume extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VoIPMPNewComingVolume";
    }

    @Override // ur4.g
    public String c() {
        return "\u65b0\u6765\u7535\u94c3\u58f0\u97f3\u91cf\u8bbe\u7f6e";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupILinkVoIP.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Float";
    }

    @Override // ur4.d
    public Object h() {
        return Float.valueOf(0.1f);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_voip_sub_call_volume_android";
    }
}
