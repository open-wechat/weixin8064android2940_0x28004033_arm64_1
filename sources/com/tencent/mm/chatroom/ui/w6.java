package com.tencent.mm.chatroom.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        super(0);
        this.f61602d = roomSpecialFollowMemberManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f61602d.findViewById(R.id.dbd);
    }
}
