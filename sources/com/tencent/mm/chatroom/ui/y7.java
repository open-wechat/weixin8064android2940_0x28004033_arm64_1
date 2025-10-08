package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public class y7 implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ String f61637a;

    /* renamed from: b */
    public final /* synthetic */ RoomUpgradeResultUI f61638b;

    public y7(RoomUpgradeResultUI roomUpgradeResultUI, String str) {
        this.f61638b = roomUpgradeResultUI;
        this.f61637a = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            this.f61638b.f60946g.post(new x7(this));
        }
    }
}
