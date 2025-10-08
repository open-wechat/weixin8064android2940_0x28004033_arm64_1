package com.tencent.mm.ui.contact.item;

import com.tencent.mm.ui.contact.t8;

/* loaded from: classes.dex */
public final class j1 implements t8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f193963a;

    public j1(q1 q1Var) {
        this.f193963a = q1Var;
    }

    @Override // com.tencent.mm.ui.contact.t8
    public void a(int i16, String name) {
        kotlin.jvm.internal.o.g(name, "name");
        q1.g(this.f193963a, name, i16);
        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f(i16, name);
    }

    @Override // com.tencent.mm.ui.contact.t8
    public void onFinish() {
        this.f193963a.i(false);
    }
}
