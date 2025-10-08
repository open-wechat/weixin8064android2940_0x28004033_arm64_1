package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class pe implements x20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yd f196352a;

    public pe(yd ydVar) {
        this.f196352a = ydVar;
    }

    @Override // x20.j
    public void a(com.tencent.mm.storage.y2 y2Var, int i16, String str) {
        if (y2Var == com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC) {
            this.f196352a.b();
        }
    }

    @Override // x20.j
    public void b(int i16, int i17, String str) {
        yd ydVar = this.f196352a;
        if (i16 == 262145 || i16 == 262156 || i16 == 262152 || i16 == 266260 || i16 == 266267) {
            ydVar.b();
        }
        if (i16 == 262147 || i16 == 262149 || i16 == 352279 || i16 == 352280) {
            ydVar.b();
        }
    }
}
