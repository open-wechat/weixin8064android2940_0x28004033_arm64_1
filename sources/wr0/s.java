package wr0;

import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f416773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar) {
        super(1);
        this.f416773d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n nVar = this.f416773d.f416779b;
        if (nVar != null) {
            synchronized (nVar.f416757j) {
                switch (nVar.f416751d.ordinal()) {
                    case 1:
                    case 2:
                    case 3:
                        nVar.f416751d = e.f416727h;
                        nVar.c();
                        nVar.d();
                        nVar.b();
                        di5.l lVar = nVar.f416758k;
                        if (lVar != null) {
                            h2 h2Var = h2.f293122d;
                            o0 o0Var = p1.f293214a;
                            kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new g(lVar, null), 2, null);
                            nVar.f416758k = null;
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return f0.f319900a;
    }
}
