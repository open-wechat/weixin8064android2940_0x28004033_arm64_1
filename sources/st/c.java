package st;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes11.dex */
public class c implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f358804d;

    public c() {
        HashMap map = new HashMap();
        this.f358804d = map;
        map.put(202507063, new a(this));
        map.put(819972452, new b(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f358804d;
    }
}
