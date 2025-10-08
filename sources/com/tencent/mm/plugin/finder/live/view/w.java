package com.tencent.mm.plugin.finder.live.view;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f110340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(k0 k0Var) {
        super(1);
        this.f110340d = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        String uId = (String) obj;
        kotlin.jvm.internal.o.g(uId, "uId");
        List listL3 = ((zd2.d4) this.f110340d.business(zd2.d4.class)).L3();
        kotlin.jvm.internal.o.f(listL3, "<get-allLinkMicUserList>(...)");
        synchronized (listL3) {
            Iterator it = listL3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, uId)) {
                    break;
                }
            }
        }
        return (xd2.p) next;
    }
}
