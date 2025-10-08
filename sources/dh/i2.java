package dh;

import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public long f211375a;

    /* renamed from: b, reason: collision with root package name */
    public List f211376b = Collections.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f211377c = true;

    public int a(String str) {
        for (h2 h2Var : this.f211376b) {
            String str2 = h2Var.f211369a;
            if (str2 != null && str2.equals(str)) {
                return h2Var.f211370b;
            }
        }
        return 0;
    }

    public h2 b() {
        if (this.f211376b.size() >= 1) {
            return (h2) this.f211376b.get(0);
        }
        return null;
    }

    public h2 c() {
        if (this.f211376b.size() >= 2) {
            return (h2) this.f211376b.get(1);
        }
        return null;
    }
}
