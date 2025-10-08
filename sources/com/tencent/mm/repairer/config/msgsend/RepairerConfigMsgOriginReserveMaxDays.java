package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupMsgSend;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigMsgOriginReserveMaxDays;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigMsgOriginReserveMaxDays extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MsgOriginReserveMaxDays";
    }

    @Override // ur4.g
    public String c() {
        return "\u6d88\u606f\u539f\u56fe\u539f\u89c6\u9891\u6700\u957f\u4fdd\u7559\u65f6\u95f4\uff08\u5929\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSend.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 14;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_msg_origin_reserve_max_days";
    }
}
