package r7;

import java.io.IOException;
import java.io.Writer;

/* loaded from: classes14.dex */
public class k extends l {

    /* renamed from: d, reason: collision with root package name */
    public final String f342916d;

    public k(String str) {
        if (str == null) {
            throw new NullPointerException("string is null");
        }
        this.f342916d = str;
    }

    @Override // r7.l
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            return this.f342916d.equals(((k) obj).f342916d);
        }
        return false;
    }

    @Override // r7.l
    public void g(m mVar) throws IOException {
        Writer writer = mVar.f342925a;
        writer.write(34);
        mVar.d(this.f342916d);
        writer.write(34);
    }

    @Override // r7.l
    public int hashCode() {
        return this.f342916d.hashCode();
    }
}
