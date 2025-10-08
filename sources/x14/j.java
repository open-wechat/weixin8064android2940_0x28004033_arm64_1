package x14;

import bv4.n0;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f419419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16) {
        super(0);
        this.f419419d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = l.f419431q.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        ke0.a.g().r(352279, this.f419419d);
        return f0.f319900a;
    }
}
