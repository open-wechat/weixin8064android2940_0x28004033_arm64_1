package bt;

import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.q2;
import oh5.g;
import oh5.h;
import us4.i;
import xn4.w;

/* loaded from: classes4.dex */
public final class d extends qb3.a {

    /* renamed from: d */
    public final w f17747d;

    /* renamed from: e */
    public final g f17748e;

    public d(w recordInfoItem) {
        o.g(recordInfoItem, "recordInfoItem");
        this.f17747d = recordInfoItem;
        this.f17748e = h.a(new a(this));
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        i.d(scope, null, new c(this, request, h2VarB, null), 1, null);
        return h2VarB;
    }
}
