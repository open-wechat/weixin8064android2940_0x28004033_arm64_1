package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class m4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f189719d;

    public m4(d4 d4Var) {
        this.f189719d = d4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d4 d4Var = this.f189719d;
        d4Var.f188437a.l1(((com.tencent.mm.modelbase.g1) d4Var.f188438b.b()).d());
        return true;
    }
}
