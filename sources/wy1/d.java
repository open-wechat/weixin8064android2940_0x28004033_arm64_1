package wy1;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes15.dex */
public class d implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f418109d;

    public d() {
        HashMap map = new HashMap();
        this.f418109d = map;
        map.put(-232050438, new a(this));
        map.put(1448103419, new b(this));
        map.put(-2052534794, new c(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f418109d;
    }
}
