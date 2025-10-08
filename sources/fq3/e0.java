package fq3;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes9.dex */
public class e0 implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f232825d;

    public e0() {
        HashMap map = new HashMap();
        this.f232825d = map;
        map.put(2041163496, new a0(this));
        map.put(1408569642, new b0(this));
        map.put(1810417979, new c0(this));
        map.put(1878471698, new d0(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f232825d;
    }
}
