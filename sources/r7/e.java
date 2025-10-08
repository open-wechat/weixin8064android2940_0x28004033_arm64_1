package r7;

import java.io.IOException;

/* loaded from: classes14.dex */
public class e extends l {

    /* renamed from: d, reason: collision with root package name */
    public final String f342897d;

    public e(String str) {
        if (str == null) {
            throw new NullPointerException("string is null");
        }
        this.f342897d = str;
    }

    @Override // r7.l
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            return this.f342897d.equals(((e) obj).f342897d);
        }
        return false;
    }

    @Override // r7.l
    public void g(m mVar) throws IOException {
        mVar.f342925a.write(this.f342897d);
    }

    @Override // r7.l
    public int hashCode() {
        return this.f342897d.hashCode();
    }

    @Override // r7.l
    public String toString() {
        return this.f342897d;
    }
}
