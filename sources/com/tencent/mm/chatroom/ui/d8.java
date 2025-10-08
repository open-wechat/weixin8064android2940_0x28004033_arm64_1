package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public class d8 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f61202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61203b;

    public d8(RoomUpgradeUI roomUpgradeUI, String str) {
        this.f61203b = roomUpgradeUI;
        this.f61202a = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            this.f61203b.f60956h.post(new c8(this));
        }
    }
}
