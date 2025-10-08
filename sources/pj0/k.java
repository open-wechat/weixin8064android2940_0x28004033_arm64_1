package pj0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f327745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f327746e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, p pVar) {
        super(0);
        this.f327745d = oVar;
        this.f327746e = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        o oVar = this.f327745d;
        LinkedList linkedList = oVar.f327756d;
        boolean z17 = linkedList instanceof Collection;
        p pVar = this.f327746e;
        if (z17 && linkedList.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b((p) it.next(), pVar)) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (z16) {
            oVar.f327756d.add(pVar);
        }
        return f0.f319900a;
    }
}
