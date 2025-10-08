package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.config.global.RepairerConfigSensitiveUser;
import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import qy1.d;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigScrollFpsDetector;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigScrollFpsDetector extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ScrollFpsDetector";
    }

    @Override // ur4.g
    public String c() {
        return "\u6ed1\u52a8\u5e27\u7387\u68c0\u6d4b";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        return d.g().c(new RepairerConfigSensitiveUser()) == 1 ? 0 : 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chattinglist_enable_fps_rpt";
    }
}
