package pj0;

import java.util.Iterator;
import oh5.f0;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f327749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f327750e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, di5.l lVar) {
        super(0);
        this.f327749d = oVar;
        this.f327750e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        o oVar = this.f327749d;
        Iterator it = oVar.f327757e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) this.f327750e.invoke(next)).booleanValue()) {
                break;
            }
        }
        q qVar = (q) next;
        if (qVar != null) {
            oVar.f327757e.remove(qVar);
        }
        return f0.f319900a;
    }
}
