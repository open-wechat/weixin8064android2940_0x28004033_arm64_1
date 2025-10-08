package nf;

import uc.f;

/* loaded from: classes6.dex */
public interface d extends uc.b {
    static d getInstance() {
        d dVar = (d) f.a(d.class);
        return dVar == null ? b.getInstance() : dVar;
    }

    c createClientProxy();
}
