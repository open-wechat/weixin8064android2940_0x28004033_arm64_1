package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class s implements p64.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LongTextView f164304a;

    public s(LongTextView longTextView) {
        this.f164304a = longTextView;
    }

    @Override // p64.g1
    public void onChange(int i16) {
        p64.g1 g1Var = this.f164304a.f163510r;
        if (g1Var != null) {
            g1Var.onChange(i16);
        }
    }
}
