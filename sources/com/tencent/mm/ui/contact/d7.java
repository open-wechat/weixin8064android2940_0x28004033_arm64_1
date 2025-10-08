package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class d7 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e7 f193738d;

    public d7(e7 e7Var) {
        this.f193738d = e7Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e7 e7Var = this.f193738d;
        String string = e7Var.f193758e.f193581i.getText().toString();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            e7Var.f193758e.f193580h.setVisible(com.tencent.mm.sdk.platformtools.x8.K0(string));
        }
        i7 i7Var = e7Var.f193758e.f193578f;
        if (!i7Var.f193885q.equalsIgnoreCase(string)) {
            i7Var.f193885q = string;
        }
        i7Var.s();
        return false;
    }
}
