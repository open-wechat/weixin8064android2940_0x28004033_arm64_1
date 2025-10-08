package com.tencent.mm.chatroom.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61256d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f61256d.getPreferenceScreen()).h("still_notify_message_at_all_pref");
        if (preferenceH instanceof CheckBoxPreference) {
            return (CheckBoxPreference) preferenceH;
        }
        return null;
    }
}
