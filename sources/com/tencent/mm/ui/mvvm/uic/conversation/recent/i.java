package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.ui.contact.t8;

/* loaded from: classes.dex */
public final class i implements t8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f196155a;

    public i(q qVar) {
        this.f196155a = qVar;
    }

    @Override // com.tencent.mm.ui.contact.t8
    public void a(int i16, String name) {
        kotlin.jvm.internal.o.g(name, "name");
        q.I3(this.f196155a, name, i16);
        b.f(i16, name);
    }

    @Override // com.tencent.mm.ui.contact.t8
    public void onFinish() {
        q.J3(this.f196155a);
    }
}
