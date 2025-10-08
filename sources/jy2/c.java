package jy2;

import com.tencent.mm.sdk.platformtools.l8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes11.dex */
public final class c implements e {

    /* renamed from: a */
    public Boolean f284689a = null;

    public c(a aVar) {
    }

    @Override // jy2.e
    public void a(l8 l8Var) {
        if (this.f284689a == null) {
            this.f284689a = Boolean.valueOf(af5.c.c(f.f284692c));
        }
        l8Var.a("is_patched", this.f284689a);
        l8Var.a("patch_client_version", Integer.valueOf(z.f182623h));
        l8Var.a("patch_rev", z.f182620e);
        l8Var.a("base_client_version", Integer.valueOf(x8.y1(vj0.a.f383343c)));
        l8Var.a("base_rev", vj0.a.f383342b);
    }
}
