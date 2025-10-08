package xp4;

/* loaded from: classes14.dex */
public final class c0 implements xu0.i {

    /* renamed from: a, reason: collision with root package name */
    public final int f425912a;

    /* renamed from: b, reason: collision with root package name */
    public String f425913b = "";

    public c0(int i16) {
        this.f425912a = i16;
    }

    public void a() {
        if (x.f426171a.b(this.f425912a)) {
            com.tencent.mm.pluginsdk.model.g0.a(com.tencent.mm.pluginsdk.model.g0.f179011a, 2, this.f425913b, 0L, 4, null);
        }
    }

    public void b(String str) {
        this.f425913b = str == null ? "" : str;
        if (x.f426171a.b(this.f425912a)) {
            com.tencent.mm.pluginsdk.model.g0 g0Var = com.tencent.mm.pluginsdk.model.g0.f179011a;
            com.tencent.mm.pluginsdk.model.g0.a(g0Var, 8, str, 0L, 4, null);
            com.tencent.mm.pluginsdk.model.g0.c(g0Var, 2, str, 0L, 4, null);
        }
    }
}
