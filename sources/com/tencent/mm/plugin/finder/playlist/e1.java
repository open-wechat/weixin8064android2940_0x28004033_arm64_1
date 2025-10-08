package com.tencent.mm.plugin.finder.playlist;

import java.util.Iterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t1 f115388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(t1 t1Var) {
        super(1);
        this.f115388d = t1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        a2 item = (a2) obj;
        kotlin.jvm.internal.o.g(item, "item");
        Iterator it = this.f115388d.f115525b.f115399a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((j5) next).getItemId() == item.getItemId()) {
                break;
            }
        }
        return Boolean.valueOf(next != null);
    }
}
