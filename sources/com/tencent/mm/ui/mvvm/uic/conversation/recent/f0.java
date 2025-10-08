package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f196148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(x25.l0 l0Var) {
        super(1);
        this.f196148d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Iterator it5 = it.iterator();
        while (it5.hasNext()) {
            ((s25.j) it5.next()).f351545x = this.f196148d.e();
        }
        return oh5.f0.f319900a;
    }
}
