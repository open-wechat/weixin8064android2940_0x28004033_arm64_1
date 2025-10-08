package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes3.dex */
public final class z6 implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n7 f180364a;

    public z6(n7 n7Var) {
        this.f180364a = n7Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u4
    public final void a(int i16) {
        n7 n7Var = this.f180364a;
        if (n7Var.n()) {
            n7Var.h().post(new f7(n7Var));
        }
    }
}
