package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class f1 implements nt0.y7 {

    /* renamed from: a */
    public final String f61226a;

    public f1(String str) {
        this.f61226a = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16 && this.f61226a.equals(str)) {
            rg0.j1.e().j(new e1(this, str));
        }
    }
}
