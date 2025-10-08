package r7;

import java.io.IOException;

/* loaded from: classes14.dex */
public class d extends l {

    /* renamed from: d, reason: collision with root package name */
    public final String f342896d;

    public d(String str) {
        this.f342896d = str;
        "null".equals(str);
        "true".equals(str);
        "false".equals(str);
    }

    @Override // r7.l
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            return this.f342896d.equals(((d) obj).f342896d);
        }
        return false;
    }

    @Override // r7.l
    public void g(m mVar) throws IOException {
        mVar.f342925a.write(this.f342896d);
    }

    @Override // r7.l
    public int hashCode() {
        return this.f342896d.hashCode();
    }

    @Override // r7.l
    public String toString() {
        return this.f342896d;
    }
}
