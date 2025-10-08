package su0;

import bv4.n0;
import bv4.w;
import nt0.n8;
import nt0.w6;
import nt0.z7;
import rg0.j1;
import vr.z1;

@cv4.b
/* loaded from: classes7.dex */
public class p extends w implements z1 {

    /* renamed from: d, reason: collision with root package name */
    public f f359011d;

    /* renamed from: e, reason: collision with root package name */
    public volatile w6 f359012e;

    public static f da() {
        j1.b().c();
        if (((p) n0.c(p.class)).f359011d == null) {
            ((p) n0.c(p.class)).f359011d = new f(n8.b().t());
        }
        return ((p) n0.c(p.class)).f359011d;
    }

    public z7 aa() {
        if (this.f359012e == null) {
            synchronized (this) {
                if (this.f359012e == null) {
                    this.f359012e = new w6(new g());
                }
            }
        }
        return this.f359012e;
    }
}
