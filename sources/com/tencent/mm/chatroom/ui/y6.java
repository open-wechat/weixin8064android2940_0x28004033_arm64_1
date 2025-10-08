package com.tencent.mm.chatroom.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        super(0);
        this.f61636d = roomSpecialFollowMemberManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f61636d.findViewById(R.id.gas);
    }
}
