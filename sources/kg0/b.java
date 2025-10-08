package kg0;

import com.tencent.mm.vfs.q7;

/* loaded from: classes6.dex */
public class b extends a {
    static {
        q7.b("PublicResource");
    }

    public b(String str) {
        this.f289149c = str;
    }

    @Override // kg0.a
    public String b() {
        return c();
    }

    @Override // kg0.a
    public String c() {
        return g.f289157c + "/" + this.f289149c + ".json";
    }

    @Override // kg0.a
    public boolean d() {
        return true;
    }

    @Override // kg0.a
    public String toString() {
        return "FewshotModel{moduleName='" + this.f289149c + '}';
    }
}
