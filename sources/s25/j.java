package s25;

import com.tencent.mm.repairer.config.chatting.RepairerConfigMvvmListDebug;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.z;
import v55.c1;
import wk5.n0;

/* loaded from: classes.dex */
public final class j extends pb3.a {
    public static final h G = new h(null);
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f351527J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final Set Y;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;

    /* renamed from: d, reason: collision with root package name */
    public final String f351528d;

    /* renamed from: e, reason: collision with root package name */
    public final int f351529e;

    /* renamed from: f, reason: collision with root package name */
    public final String f351530f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence f351531g;

    /* renamed from: h, reason: collision with root package name */
    public final t25.c f351532h;

    /* renamed from: i, reason: collision with root package name */
    public final int f351533i;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f351534m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f351535n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f351536o;

    /* renamed from: p, reason: collision with root package name */
    public String f351537p;

    /* renamed from: q, reason: collision with root package name */
    public int f351538q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f351539r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f351540s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f351541t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f351542u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f351543v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f351544w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f351545x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f351546y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f351547z;

    static {
        i[] iVarArr = i.f351526d;
        H = 1;
        i[] iVarArr2 = i.f351526d;
        I = 2;
        i[] iVarArr3 = i.f351526d;
        f351527J = 3;
        i[] iVarArr4 = i.f351526d;
        K = 4;
        i[] iVarArr5 = i.f351526d;
        L = 5;
        i[] iVarArr6 = i.f351526d;
        M = 6;
        i[] iVarArr7 = i.f351526d;
        N = 7;
        i[] iVarArr8 = i.f351526d;
        P = 8;
        i[] iVarArr9 = i.f351526d;
        Q = 9;
        i[] iVarArr10 = i.f351526d;
        R = 10;
        i[] iVarArr11 = i.f351526d;
        S = 11;
        i[] iVarArr12 = i.f351526d;
        T = 12;
        i[] iVarArr13 = i.f351526d;
        U = 13;
        i[] iVarArr14 = i.f351526d;
        V = 14;
        i[] iVarArr15 = i.f351526d;
        W = 15;
        i[] iVarArr16 = i.f351526d;
        X = 16;
        Y = z.y0(new Integer[]{1, 2, 3, 4});
    }

    public /* synthetic */ j(String str, int i16, String str2, CharSequence charSequence, t25.c cVar, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, charSequence, cVar, (i18 & 32) != 0 ? i16 : i17);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        j other = (j) obj;
        o.g(other, "other");
        return o.b(this.f351530f, other.f351530f) && this.f351536o == other.f351536o && o.b(this.f351537p, other.f351537p) && this.f351538q == other.f351538q && this.f351540s == other.f351540s && this.f351543v == other.f351543v && this.f351544w == other.f351544w && this.f351545x == other.f351545x && o.b(this.f351531g, other.f351531g) && o.b(this.f351534m, other.f351534m) && o.b(this.f351535n, other.f351535n) && this.f351536o == other.f351536o && this.f351546y == other.f351546y && this.f351532h.a(other.f351532h) && this.B == other.B;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        j other = (j) obj;
        o.g(other, "other");
        return this.f351532h.b(this, other, other.f351532h);
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f351529e;
    }

    public final void k(CharSequence charSequence) {
        CharSequence charSequence2 = this.f351535n;
        if ((charSequence2 == null || n0.K(charSequence2)) && c1.f378898a.g(new RepairerConfigMvvmListDebug()) == 1) {
            charSequence = this.f351528d;
        }
        this.f351535n = charSequence;
    }

    public final void m(String str) {
        o.g(str, "<set-?>");
        this.f351537p = str;
    }

    @Override // pb3.d
    public String v() {
        return this.f351528d;
    }

    public j(String id6, int i16, String username, CharSequence title, t25.c extension, int i17) {
        o.g(id6, "id");
        o.g(username, "username");
        o.g(title, "title");
        o.g(extension, "extension");
        this.f351528d = id6;
        this.f351529e = i16;
        this.f351530f = username;
        this.f351531g = title;
        this.f351532h = extension;
        this.f351533i = i17;
        this.f351534m = "";
        this.f351535n = "";
        this.f351537p = "";
        this.f351539r = true;
        this.f351540s = true;
        this.f351546y = true;
        this.F = -1;
    }
}
