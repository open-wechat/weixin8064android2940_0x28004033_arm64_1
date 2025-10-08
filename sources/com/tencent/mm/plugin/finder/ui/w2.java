package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderConversationFragment f122206d;

    public w2(FinderConversationFragment finderConversationFragment) {
        this.f122206d = finderConversationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderConversationFragment fragment = this.f122206d;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment).a(d05.e.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d05.e.launch$default((d05.e) c1VarA, null, null, new v2(fragment, null), 3, null);
        fk2.u5 u5Var = fragment.E;
        boolean z16 = false;
        if (u5Var != null && u5Var.a()) {
            z16 = true;
        }
        if (z16) {
            fragment.r0();
        }
    }
}
