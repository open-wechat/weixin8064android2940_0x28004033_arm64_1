package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class m9 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61387a;

    public m9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61387a = seeRoomMemberUI;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        tl.a aVarB = tl.a.b(str);
        SeeRoomMemberUI seeRoomMemberUI = this.f61387a;
        if (aVarB != null) {
            aVarB.c(seeRoomMemberUI, null, null);
        } else if (i17 == -66) {
            tw4.e1.r(seeRoomMemberUI, seeRoomMemberUI.getString(R.string.bo_), seeRoomMemberUI.getString(R.string.f46545yv));
            seeRoomMemberUI.i1();
            seeRoomMemberUI.c1();
        }
    }
}
