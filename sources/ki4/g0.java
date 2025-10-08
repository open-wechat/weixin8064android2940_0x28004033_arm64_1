package ki4;

import java.lang.ref.WeakReference;
import ji4.o0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class g0 extends c0 {

    /* renamed from: f, reason: collision with root package name */
    public final int f290381f;

    /* renamed from: g, reason: collision with root package name */
    public final int f290382g;

    /* renamed from: h, reason: collision with root package name */
    public final int f290383h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(y session, boolean z16, String title, int i16, int i17, int i18, boolean z17) {
        super(session, z16, title, z17);
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(title, "title");
        this.f290381f = i16;
        this.f290382g = i17;
        this.f290383h = i18;
    }

    @Override // ki4.c0
    public String c() {
        if (this.f290357b) {
            hi4.g[] gVarArr = hi4.g.f262029d;
            return "1006";
        }
        hi4.g[] gVarArr2 = hi4.g.f262029d;
        return "1007";
    }

    @Override // ki4.c0
    public boolean d() {
        return this.f290357b;
    }

    @Override // ki4.c0
    public void e(boolean z16) throws JSONException {
        li4.d dVar;
        this.f290357b = z16;
        WeakReference weakReference = this.f290360e;
        if (weakReference == null || (dVar = (li4.d) weakReference.get()) == null) {
            return;
        }
        ((o0) dVar).l(this.f290381f, z16);
    }
}
