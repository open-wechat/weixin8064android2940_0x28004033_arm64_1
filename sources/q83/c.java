package q83;

import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import um0.h;
import um0.i;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f333676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0);
        this.f333676d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f333676d;
        ((lm0.c) ((n) gVar.f333691l).getValue()).close();
        rm0.c cVar = gVar.f333685f;
        if (cVar != null) {
            cVar.n();
        }
        h hVar = gVar.f333689j;
        if (hVar != null) {
            i.f374260a.s(hVar);
        }
        return f0.f319900a;
    }
}
