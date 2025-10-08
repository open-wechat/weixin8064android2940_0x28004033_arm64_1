package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupMsgSend;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigMsgOriginVideoSend;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigMsgOriginVideoSend extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MsgOriginVideoSend";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u5141\u8bb8\u53d1\u9001\u539f\u89c6\u9891\uff08\u8fc7\u5e74\u671f\u95f4\u53ef\u80fd\u5173\u95ed\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSend.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_send_origin_video_enable";
    }
}
