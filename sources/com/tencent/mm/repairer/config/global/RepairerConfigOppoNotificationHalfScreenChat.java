package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.e;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigOppoNotificationHalfScreenChat;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigOppoNotificationHalfScreenChat extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_OppoNotificationHalfScreenChat";
    }

    @Override // ur4.g
    public String c() {
        return "\u5fae\u4fe1\u5185\u6d88\u606f\u901a\u77e5\u534a\u5c4f(oppo)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return (i16 == 788529167 || i16 == 788529166) || c.a() ? "oneplus&35,oppo&35,realme&35" : "";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_oppo_notification_half_screen_chat_enable";
    }
}
