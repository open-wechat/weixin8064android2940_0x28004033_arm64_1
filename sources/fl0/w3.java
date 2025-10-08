package fl0;

import com.tencent.mm.matrix.battery.AccNetworkStats;

/* loaded from: classes11.dex */
public final class w3 implements rg.e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final w3 f231231a = new w3();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f231232b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f231233c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f231234d;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f231232b = oh5.h.b(iVar, q3.f231153d);
        f231233c = oh5.h.b(iVar, o3.f231131d);
        f231234d = nl.o.j(false, 1, null);
    }

    public final AccNetworkStats a() {
        return (AccNetworkStats) f231233c.getValue();
    }

    public boolean b() {
        return ((Boolean) f231232b.getValue()).booleanValue();
    }

    @Override // rg.e2
    public void d() {
        b();
    }

    @Override // rg.e2
    public void f() {
        if (b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkTracker", "#clearStats", null);
            a().lock(p3.f231140d);
        }
    }
}
