package com.tencent.mm.chatroom.ui;

import java.util.List;

/* loaded from: classes7.dex */
public class k9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f61343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61344e;

    public k9(SeeRoomMemberUI seeRoomMemberUI, List list) {
        this.f61344e = seeRoomMemberUI;
        this.f61343d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        s9 s9Var = this.f61344e.f60997f;
        if (s9Var != null) {
            s9Var.d(this.f61343d);
        }
    }
}
