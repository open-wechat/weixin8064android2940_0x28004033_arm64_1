package v61;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class w implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ a0 f379286d;

    public w(a0 a0Var) {
        this.f379286d = a0Var;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        x xVar;
        int i16 = bVar == null ? -1 : v.f379285a[bVar.ordinal()];
        boolean z16 = false;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            m2.j("MicroMsg.AppBrand.SecuritySnapshotContext", "runtime(" + this.f379286d.f379227a.f70470m + ")->BACKGROUND, stop", null);
            this.f379286d.b(false);
            return;
        }
        a0 a0Var = this.f379286d;
        if (!a0Var.f379228b.get() && (xVar = (x) a0Var.f379231e.get()) != null) {
            a0Var.a(xVar.f379287a, xVar.f379288b);
            z16 = true;
        }
        m2.j("MicroMsg.AppBrand.SecuritySnapshotContext", "runtime(" + this.f379286d.f379227a.f70470m + ")->FOREGROUND, started:" + z16, null);
    }
}
