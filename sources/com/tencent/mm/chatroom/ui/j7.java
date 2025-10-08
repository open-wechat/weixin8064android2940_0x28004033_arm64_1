package com.tencent.mm.chatroom.ui;

import com.tencent.mm.chatroom.ui.preference.StillNotifyMessageManagerFollowMemberPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class j7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61321d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f61321d.getPreferenceScreen();
        Preference preferenceH = preferenceScreen != null ? ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("still_notify_message_follow_member") : null;
        if (preferenceH instanceof StillNotifyMessageManagerFollowMemberPreference) {
            return (StillNotifyMessageManagerFollowMemberPreference) preferenceH;
        }
        return null;
    }
}
