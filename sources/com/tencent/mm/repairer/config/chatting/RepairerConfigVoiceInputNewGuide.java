package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigVoiceInputNewGuide;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoiceInputNewGuide extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VoiceInput_New_Guide";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u8f93\u5165\u680f\u8bed\u97f3\u8f93\u5165\u65b0\u5b9e\u9a8c\u5f15\u5bfc";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chatting_voice_input_new_guide";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u5b9e\u9a8c1\uff1a\u4ec5\u66f4\u6362icon", "\u5b9e\u9a8c2\uff1a\u4ec5\u6309\u94ae\u5916\u653e", "\u5b9e\u9a8c3\uff1a\u5f15\u5bfc +\u6309\u94ae\u5916\u653e", "\u5b9e\u9a8c4\uff1a\u5f15\u5bfc+\u6309\u94ae\u5916\u653e+\u66f4\u6362icon");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3", "4");
    }
}
