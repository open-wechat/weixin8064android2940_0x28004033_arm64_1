package u21;

import java.util.HashSet;

/* loaded from: classes8.dex */
public class g0 implements tn5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f369126d;

    public g0(i0 i0Var) {
        this.f369126d = i0Var;
    }

    @Override // tn5.b
    public void call(Object obj) {
        Throwable th6 = (Throwable) obj;
        ((HashSet) this.f369126d.f369141g).clear();
        if (th6 == null || th6.getMessage() == null) {
            int i16 = i0.f369134h;
            r21.b.a("i0", "get mDevice info err");
        } else {
            int i17 = i0.f369134h;
            r21.b.a("i0", "get mDevice info err:" + th6.getMessage());
        }
    }
}
