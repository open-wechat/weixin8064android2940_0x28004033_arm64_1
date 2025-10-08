package d01;

import bv4.n0;
import bv4.w;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class k extends w {

    /* renamed from: d, reason: collision with root package name */
    public i f207331d;

    public static i aa() {
        k kVar;
        k kVar2;
        k kVar3;
        j1.b().c();
        synchronized (k.class) {
            kVar = (k) n0.c(k.class);
        }
        if (kVar.f207331d == null) {
            synchronized (k.class) {
                kVar3 = (k) n0.c(k.class);
            }
            kVar3.f207331d = new i(j1.u().f345459f);
        }
        synchronized (k.class) {
            kVar2 = (k) n0.c(k.class);
        }
        return kVar2.f207331d;
    }
}
