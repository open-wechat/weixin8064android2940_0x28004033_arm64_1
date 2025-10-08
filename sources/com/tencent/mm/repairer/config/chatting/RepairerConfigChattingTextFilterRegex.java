package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigChattingTextFilterRegex;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RepairerConfigChattingTextFilterRegex extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FilterSpecialTextRegex";
    }

    @Override // ur4.g
    public String c() {
        return "\u7279\u6b8a\u5b57\u7b26\u6b63\u5219";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        return "[\u0736-\u0737\u202e]";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_filter_special_text_regex_and";
    }
}
