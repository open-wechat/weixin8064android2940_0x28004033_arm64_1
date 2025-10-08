package com.tencent.mm.chatroom.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        super(0);
        this.f61618d = roomSpecialFollowMemberManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f61618d.findViewById(R.id.jbh);
    }
}
