package com.tencent.mm.ui.chatting.component;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f187253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j8 f187254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(List list, j8 j8Var) {
        super(0);
        this.f187253d = list;
        this.f187254e = j8Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        for (com.tencent.mm.storage.i8 i8Var : this.f187253d) {
            sp.q qVar = this.f187254e.f187580m;
            kotlin.jvm.internal.o.d(i8Var);
            qVar.getClass();
            sp.n nVar = qVar.f357816c;
            Iterator it = nVar.f357812a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((sp.m) next).f357796c == i8Var.getMsgId()) {
                    break;
                }
            }
            sp.m mVar = (sp.m) next;
            if (mVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiAnimViewHolder", "stop: ", null);
                mVar.b();
                nVar.f357812a.remove(mVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
