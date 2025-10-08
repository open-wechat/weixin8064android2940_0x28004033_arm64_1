package x14;

import di5.r;
import java.util.Iterator;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f419418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h0 h0Var) {
        super(0);
        this.f419418d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = l.f419430p.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            h0 h0Var = this.f419418d;
            Long lValueOf = Long.valueOf(((e24.b) h0Var.f292782d).field_storyId);
            Boolean bool = Boolean.FALSE;
            e24.b bVar = (e24.b) h0Var.f292782d;
            rVar.E(lValueOf, bool, bVar.f218033x, bVar.f218034y);
        }
        return f0.f319900a;
    }
}
