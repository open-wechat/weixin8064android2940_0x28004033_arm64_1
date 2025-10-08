package eh0;

import androidx.lifecycle.o;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.p8;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.b0;

/* loaded from: classes9.dex */
public final class e implements y {

    /* renamed from: e */
    public boolean f221312e;

    /* renamed from: f */
    public boolean f221313f;

    /* renamed from: g */
    public boolean f221314g;

    /* renamed from: d */
    public final g f221311d = h.a(d.f221310d);

    /* renamed from: h */
    public final et4.a f221315h = new et4.a(this);

    public final c a() {
        return (c) ((n) this.f221311d).getValue();
    }

    public final boolean b() {
        ((p8) ((n15.e) n0.c(n15.e.class))).getClass();
        return LauncherUI.getCurrentTabIndex() == 2;
    }

    public final void c(boolean z16) {
        boolean z17 = this.f221314g;
        if (z17 && !z16) {
            this.f221314g = false;
            a().notify(b0.c(new a(b.f221308n, this)));
            m2.j("MicroMsg.FindMoreTabStateOwner", "OnTabFromExposeToUnExpose", null);
        } else {
            if (z17 || !z16) {
                return;
            }
            this.f221314g = true;
            a().notify(b0.c(new a(b.f221307m, this)));
            m2.j("MicroMsg.FindMoreTabStateOwner", "OnTabFromUnExposeToExpose", null);
        }
    }

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f221315h;
    }
}
