package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigC2CLiveAlbumAutoEnableConfig;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigC2CLiveAlbumAutoEnableConfig extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Chatting_C2C_Live_Album_Auto_Enable";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u53d1\u9001Live\u65f6\u662f\u5426\u81ea\u52a8\u6253\u5f00 (\u5355\u4f4d\u6beb\u79d2, by realhe)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public String g() {
        return "Int";
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chatting_c2c_live_album_auto_enable";
    }
}
