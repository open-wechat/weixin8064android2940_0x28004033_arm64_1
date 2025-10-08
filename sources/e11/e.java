package e11;

import bv4.n0;
import bv4.w;
import com.tencent.mm.storage.i;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class e extends w {

    /* renamed from: d */
    public volatile i f217682d;

    public static e da() {
        return (e) n0.c(e.class);
    }

    public i aa() {
        j1.b().c();
        if (this.f217682d == null) {
            synchronized (this) {
                if (this.f217682d == null) {
                    this.f217682d = new i(j1.u().f345459f);
                }
            }
        }
        return this.f217682d;
    }
}
