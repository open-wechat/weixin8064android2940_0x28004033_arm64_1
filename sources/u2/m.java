package u2;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.LinkedHashMap;
import java.util.Map;
import q2.c1;
import q2.r1;

/* loaded from: classes12.dex */
public final class m extends q2.p0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c1 wrapped, n modifier) {
        super(wrapped, modifier);
        kotlin.jvm.internal.o.g(wrapped, "wrapped");
        kotlin.jvm.internal.o.g(modifier, "modifier");
    }

    @Override // q2.p0
    public void a() {
        this.f332456g = true;
        r1 r1Var = this.f332453d.f332354h.f332488m;
        if (r1Var != null) {
            ((AndroidComposeView) r1Var).n();
        }
    }

    @Override // q2.p0
    public void b() {
        this.f332456g = false;
        r1 r1Var = this.f332453d.f332354h.f332488m;
        if (r1Var != null) {
            ((AndroidComposeView) r1Var).n();
        }
    }

    public final k c() {
        m mVar = (m) this.f332455f;
        m mVar2 = null;
        if (mVar == null) {
            c1 c1VarG0 = this.f332453d.g0();
            if (c1VarG0 != null) {
                while (c1VarG0 != null && !q2.p.a(c1VarG0.f332368y, 2)) {
                    c1VarG0 = c1VarG0.g0();
                }
                if (c1VarG0 != null && (mVar = (m) c1VarG0.f332368y[2]) != null) {
                    c1 c1VarG02 = mVar.f332453d;
                    while (c1VarG02 != null) {
                        if (mVar != null) {
                            mVar2 = mVar;
                            break;
                        }
                        c1VarG02 = c1VarG02.g0();
                        mVar = c1VarG02 != null ? (m) c1VarG02.f332368y[2] : null;
                    }
                }
            }
        } else {
            c1 c1VarG03 = mVar.f332453d;
            while (c1VarG03 != null) {
                if (mVar != null) {
                    mVar2 = mVar;
                    break;
                }
                c1VarG03 = c1VarG03.g0();
                mVar = c1VarG03 != null ? (m) c1VarG03.f332368y[2] : null;
            }
        }
        v1.t tVar = this.f332454e;
        if (mVar2 != null) {
            k kVar = ((p) ((n) tVar)).f369089e;
            if (!kVar.f369070f) {
                kVar.getClass();
                k kVar2 = new k();
                kVar2.f369069e = kVar.f369069e;
                kVar2.f369070f = kVar.f369070f;
                kVar2.f369068d.putAll(kVar.f369068d);
                k peer = mVar2.c();
                kotlin.jvm.internal.o.g(peer, "peer");
                if (peer.f369069e) {
                    kVar2.f369069e = true;
                }
                if (peer.f369070f) {
                    kVar2.f369070f = true;
                }
                for (Map.Entry entry : ((LinkedHashMap) peer.f369068d).entrySet()) {
                    n0 n0Var = (n0) entry.getKey();
                    Object value = entry.getValue();
                    Map map = kVar2.f369068d;
                    if (!map.containsKey(n0Var)) {
                        map.put(n0Var, value);
                    } else if (value instanceof a) {
                        Object obj = ((LinkedHashMap) map).get(n0Var);
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                        }
                        a aVar = (a) obj;
                        String str = aVar.f368995a;
                        if (str == null) {
                            str = ((a) value).f368995a;
                        }
                        oh5.b bVar = aVar.f368996b;
                        if (bVar == null) {
                            bVar = ((a) value).f368996b;
                        }
                        map.put(n0Var, new a(str, bVar));
                    } else {
                        continue;
                    }
                }
                return kVar2;
            }
        }
        return ((p) ((n) tVar)).f369089e;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        sb6.append(" id: ");
        v1.t tVar = this.f332454e;
        sb6.append(((p) ((n) tVar)).f369088d);
        sb6.append(" config: ");
        sb6.append(((p) ((n) tVar)).f369089e);
        return sb6.toString();
    }
}
