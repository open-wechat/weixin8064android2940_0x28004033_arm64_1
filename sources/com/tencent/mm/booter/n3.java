package com.tencent.mm.booter;

/* loaded from: classes11.dex */
public abstract class n3 extends Enum {

    /* renamed from: e */
    public static final n3 f60544e;

    /* renamed from: f */
    public static final n3 f60545f;

    /* renamed from: g */
    public static final n3 f60546g;

    /* renamed from: h */
    public static final /* synthetic */ n3[] f60547h;

    /* renamed from: d */
    public final int f60548d = Math.min(4, Runtime.getRuntime().availableProcessors());

    static {
        k3 k3Var = new k3("MAIN_PROCESS", 0);
        f60544e = k3Var;
        final String str = "TOOL_PROCESS";
        final int i16 = 1;
        n3 n3Var = new n3(str, i16) { // from class: com.tencent.mm.booter.l3
            @Override // com.tencent.mm.booter.n3
            public rd5.c a(rd5.b bVar) {
                int i17 = this.f60548d;
                rd5.c cVar = bVar.f344475a;
                cVar.f344479b = i17 * 4;
                cVar.f344478a = i17 * 6;
                int iH = h();
                rd5.c cVar2 = bVar.f344475a;
                cVar2.f344480c = iH;
                cVar2.f344481d = 259200000L;
                cVar2.f344483f = true;
                cVar2.f344482e = ae5.i.FS_POLICY;
                return cVar2;
            }

            public int h() {
                return (int) Math.max(8.0f, this.f60548d * 1.5f);
            }
        };
        f60545f = n3Var;
        final String str2 = "OTHER";
        final int i17 = 2;
        n3 n3Var2 = new n3(str2, i17) { // from class: com.tencent.mm.booter.m3
            @Override // com.tencent.mm.booter.n3
            public rd5.c a(rd5.b bVar) {
                int i18 = this.f60548d;
                rd5.c cVar = bVar.f344475a;
                cVar.f344479b = i18 * 4;
                cVar.f344478a = i18 * 6;
                int iH = h();
                rd5.c cVar2 = bVar.f344475a;
                cVar2.f344480c = iH;
                cVar2.f344481d = 259200000L;
                cVar2.f344483f = true;
                cVar2.f344482e = ae5.i.FS_POLICY;
                return cVar2;
            }

            public int h() {
                return (int) Math.max(8.0f, this.f60548d * 1.5f);
            }
        };
        f60546g = n3Var2;
        f60547h = new n3[]{k3Var, n3Var, n3Var2};
    }

    public n3(String str, int i16, h3 h3Var) {
        super(str, i16);
        this.f60548d = Math.min(4, Runtime.getRuntime().availableProcessors());
    }

    public static n3 valueOf(String str) {
        return (n3) Enum.valueOf(n3.class, str);
    }

    public static n3[] values() {
        return (n3[]) f60547h.clone();
    }

    public abstract rd5.c a(rd5.b bVar);
}
