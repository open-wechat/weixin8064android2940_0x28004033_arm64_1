package r7;

import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;

/* loaded from: classes14.dex */
public abstract class l implements Serializable {
    static {
        l lVar = a.f342891a;
        l lVar2 = a.f342891a;
        l lVar3 = a.f342891a;
    }

    public i d() {
        throw new UnsupportedOperationException("Not an object: " + toString());
    }

    public String e(p pVar) {
        StringWriter stringWriter = new StringWriter();
        try {
            if (pVar == null) {
                throw new NullPointerException("config is null");
            }
            q qVar = new q(stringWriter, 128);
            g(pVar.a(qVar));
            qVar.flush();
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    public abstract boolean equals(Object obj);

    public abstract void g(m mVar);

    public abstract int hashCode();

    public String toString() {
        return e(p.f342926a);
    }
}
