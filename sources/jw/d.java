package jw;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes7.dex */
public class d implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f284377d;

    public d() {
        HashMap map = new HashMap();
        this.f284377d = map;
        map.put(884755567, new a(this));
        map.put(1197383787, new b(this));
        map.put(-2082148996, new c(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f284377d;
    }
}
