package g24;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes4.dex */
public final class e0 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a */
    public final /* synthetic */ f0 f235251a;

    /* renamed from: b */
    public final /* synthetic */ List f235252b;

    public e0(f0 f0Var, List list) {
        this.f235251a = f0Var;
        this.f235252b = list;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        f0 f0Var = this.f235251a;
        boolean z16 = ((x14.a) f0Var.f235256d.get(i16)).f419402f;
        List list = this.f235252b;
        return z16 == ((x14.a) list.get(i17)).f419402f && x8.D0(((x14.a) f0Var.f235256d.get(i16)).f419398b, ((x14.a) list.get(i17)).f419398b);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        f0 f0Var = this.f235251a;
        long j16 = ((x14.a) f0Var.f235256d.get(i16)).f419400d;
        List list = this.f235252b;
        return j16 == ((x14.a) list.get(i17)).f419400d && ((x14.a) f0Var.f235256d.get(i16)).f419401e == ((x14.a) list.get(i17)).f419401e;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f235252b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f235251a.f235256d.size();
    }
}
