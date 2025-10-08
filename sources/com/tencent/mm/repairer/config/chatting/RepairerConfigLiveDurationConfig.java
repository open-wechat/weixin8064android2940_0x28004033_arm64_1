package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigLiveDurationConfig;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigLiveDurationConfig extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Chatting_C2C_Live_Duration";
    }

    @Override // ur4.g
    public String c() {
        return "\u6700\u5927Live\u652f\u6301\u65f6\u957f (\u5355\u4f4d\u6beb\u79d2, by realhe)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return "4000";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chatting_c2c_live_duration";
    }
}
