package ca2;

import kotlin.jvm.internal.q;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f21281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f21281d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f21281d;
        jVar.d(8);
        q2 q2Var = jVar.A;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        jVar.A = null;
        s72.d dVar = (s72.d) jVar.f21287b.A3(s72.d.class);
        if (dVar != null) {
            dVar.f352868h = null;
        }
        return f0.f319900a;
    }
}
