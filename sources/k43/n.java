package k43;

import com.tencent.mm.storage.z7;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class n extends bv4.w implements m43.e {

    /* renamed from: d */
    public volatile z7 f286262d;

    public z7 aa() {
        j1.b().c();
        if (this.f286262d == null) {
            synchronized (this) {
                if (this.f286262d == null) {
                    this.f286262d = new z7(j1.u().f345459f);
                }
            }
        }
        return this.f286262d;
    }
}
