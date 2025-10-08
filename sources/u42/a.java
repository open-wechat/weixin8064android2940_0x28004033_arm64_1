package u42;

import c75.s0;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f369877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f369877d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f369877d;
        Iterator it = new HashSet(bVar.f369881d.keySet()).iterator();
        while (it.hasNext()) {
            s0 s0Var = (s0) it.next();
            o.d(s0Var);
            bVar.b(s0Var);
        }
        bVar.f369881d.clear();
        return f0.f319900a;
    }
}
