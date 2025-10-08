package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigFileSelectorPermission;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigFileSelectorPermission extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FileSelectorMaxCount";
    }

    @Override // ur4.g
    public String c() {
        return "\u6587\u4ef6\u9009\u62e9\u5668:\u9009\u672c\u5730\u6587\u4ef6\u65f6\u662f\u5426\u7533\u8bf7\u6587\u4ef6\u6743\u9650";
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
        return "clicfg_file_selector_permission_and";
    }
}
