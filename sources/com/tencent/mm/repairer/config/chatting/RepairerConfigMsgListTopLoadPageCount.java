package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigMsgListTopLoadPageCount;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RepairerConfigMsgListTopLoadPageCount extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MsgListTopLoadPageCount";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u6d88\u606f\u5217\u8868\u4e0b\u62c9\u52a0\u8f7d\u4e00\u5c4f\u6d88\u606f\u6570(\u4e2a\u6570)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        return "48";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chattinglist_topload_page_count";
    }
}
