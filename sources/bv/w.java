package bv;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes.dex */
public class w implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f18219d;

    public w() {
        HashMap map = new HashMap();
        this.f18219d = map;
        map.put(970329282, new t(this));
        map.put(1891277140, new u(this));
        map.put(-1604134256, new v(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f18219d;
    }
}
