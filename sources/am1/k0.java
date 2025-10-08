package am1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public abstract class k0 implements x {

    /* renamed from: d, reason: collision with root package name */
    public static final y f4371d;

    /* renamed from: e, reason: collision with root package name */
    public static final k0 f4372e;

    /* renamed from: f, reason: collision with root package name */
    public static final k0 f4373f;

    /* renamed from: g, reason: collision with root package name */
    public static final k0 f4374g;

    /* renamed from: h, reason: collision with root package name */
    public static final k0 f4375h;

    /* renamed from: i, reason: collision with root package name */
    public static final k0 f4376i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ k0[] f4377m;

    static {
        j0 j0Var = new j0("PROVINCE", 0);
        f4372e = j0Var;
        final String str = "ORG";
        final int i16 = 1;
        k0 k0Var = new k0(str, i16) { // from class: am1.f0

            /* renamed from: n, reason: collision with root package name */
            public final oh5.g f4341n = oh5.h.a(e0.f4337d);

            /* renamed from: o, reason: collision with root package name */
            public final CharSequence[] f4342o;

            /* renamed from: p, reason: collision with root package name */
            public final int f4343p;

            {
                l0 l0Var = m0.f4393a;
                l0Var.getClass();
                this.f4342o = l0.f4389b;
                l0Var.getClass();
                this.f4343p = l0.f4390c;
            }

            @Override // am1.x
            public int h() {
                return this.f4343p;
            }

            @Override // am1.x
            public CharSequence[] i() {
                return this.f4342o;
            }

            @Override // am1.x
            public CharSequence j() {
                return (CharSequence) ((oh5.n) this.f4341n).getValue();
            }
        };
        f4373f = k0Var;
        final String str2 = "LETTER";
        final int i17 = 2;
        k0 k0Var2 = new k0(str2, i17) { // from class: am1.a0

            /* renamed from: n, reason: collision with root package name */
            public final oh5.g f4319n = oh5.h.a(z.f4437d);

            /* renamed from: o, reason: collision with root package name */
            public final CharSequence[] f4320o;

            /* renamed from: p, reason: collision with root package name */
            public final int f4321p;

            {
                l0 l0Var = m0.f4393a;
                l0Var.getClass();
                this.f4320o = l0.f4389b;
                l0Var.getClass();
                this.f4321p = l0.f4390c;
            }

            @Override // am1.x
            public int h() {
                return this.f4321p;
            }

            @Override // am1.x
            public CharSequence[] i() {
                return this.f4320o;
            }

            @Override // am1.x
            public CharSequence j() {
                return (CharSequence) ((oh5.n) this.f4319n).getValue();
            }
        };
        f4374g = k0Var2;
        final String str3 = "LETTER_6";
        final int i18 = 3;
        k0 k0Var3 = new k0(str3, i18) { // from class: am1.b0

            /* renamed from: n, reason: collision with root package name */
            public final CharSequence f4326n = k0.f4374g.j();

            /* renamed from: o, reason: collision with root package name */
            public final CharSequence[] f4327o;

            /* renamed from: p, reason: collision with root package name */
            public final int f4328p;

            {
                l0 l0Var = m0.f4393a;
                l0Var.getClass();
                this.f4327o = l0.f4389b;
                l0Var.getClass();
                this.f4328p = l0.f4390c;
            }

            @Override // am1.x
            public int h() {
                return this.f4328p;
            }

            @Override // am1.x
            public CharSequence[] i() {
                return this.f4327o;
            }

            @Override // am1.x
            public CharSequence j() {
                return this.f4326n;
            }
        };
        f4375h = k0Var3;
        final String str4 = "LETTER_7_8";
        final int i19 = 4;
        k0 k0Var4 = new k0(str4, i19) { // from class: am1.d0

            /* renamed from: n, reason: collision with root package name */
            public final oh5.g f4331n = oh5.h.a(c0.f4329d);

            /* renamed from: o, reason: collision with root package name */
            public final CharSequence[] f4332o;

            /* renamed from: p, reason: collision with root package name */
            public final int f4333p;

            {
                l0 l0Var = m0.f4393a;
                l0Var.getClass();
                this.f4332o = l0.f4389b;
                l0Var.getClass();
                this.f4333p = l0.f4390c;
            }

            @Override // am1.x
            public int h() {
                return this.f4333p;
            }

            @Override // am1.x
            public CharSequence[] i() {
                return this.f4332o;
            }

            @Override // am1.x
            public CharSequence j() {
                Object value = ((oh5.n) this.f4331n).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                return (CharSequence) value;
            }
        };
        f4376i = k0Var4;
        k0[] k0VarArr = {j0Var, k0Var, k0Var2, k0Var3, k0Var4};
        f4377m = k0VarArr;
        wh5.b.a(k0VarArr);
        f4371d = new y(null);
    }

    public k0(String str, int i16, kotlin.jvm.internal.i iVar) {
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f4377m.clone();
    }
}
