package com.tencent.mm.repairer.config.msgrefactor;

import com.tencent.mm.repairer.group.RepairerGroupMsgRefactor;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgrefactor/RepairerConfigDataCleanBackgroundLimit;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigDataCleanBackgroundLimit extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_DataCleanBackgroundLimit";
    }

    @Override // ur4.g
    public String c() {
        return "\u6d88\u606f\u6e05\u7406\u540e\u53f0\u6279\u91cf\u5904\u7406\u4e2a\u6570";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgRefactor.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 50;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_msg_refactor_data_clean_bg_limit";
    }
}
