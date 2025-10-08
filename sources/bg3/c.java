package bg3;

import com.tencent.mm.sdk.platformtools.a3;
import di5.p;
import java.util.List;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: d, reason: collision with root package name */
    public final int f15678d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15679e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15680f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence f15681g;

    /* renamed from: h, reason: collision with root package name */
    public int f15682h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15683i;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f15684m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f15685n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f15686o;

    /* renamed from: p, reason: collision with root package name */
    public String f15687p;

    /* renamed from: q, reason: collision with root package name */
    public f f15688q;

    /* renamed from: r, reason: collision with root package name */
    public List f15689r;

    /* renamed from: s, reason: collision with root package name */
    public p f15690s;

    /* renamed from: t, reason: collision with root package name */
    public di5.a f15691t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, int i17, int i18, CharSequence charSequence, int i19, boolean z16, Integer num, Integer num2, Integer num3, String str, f displayPolicy, List images, p pVar, di5.a onClick) {
        super(i16, null);
        kotlin.jvm.internal.o.g(displayPolicy, "displayPolicy");
        kotlin.jvm.internal.o.g(images, "images");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        this.f15678d = i16;
        this.f15679e = i17;
        this.f15680f = i18;
        this.f15681g = charSequence;
        this.f15682h = i19;
        this.f15683i = z16;
        this.f15684m = num;
        this.f15685n = num2;
        this.f15686o = num3;
        this.f15687p = str;
        this.f15688q = displayPolicy;
        this.f15689r = images;
        this.f15690s = pVar;
        this.f15691t = onClick;
    }

    @Override // pb3.d
    public Object F0() {
        int i16 = this.f15678d;
        int i17 = this.f15679e;
        int i18 = this.f15680f;
        CharSequence charSequence = this.f15681g;
        int i19 = this.f15682h;
        boolean z16 = this.f15683i;
        Integer num = this.f15684m;
        Integer num2 = this.f15685n;
        Integer num3 = this.f15686o;
        String str = this.f15687p;
        f displayPolicy = this.f15688q;
        List images = this.f15689r;
        p pVar = this.f15690s;
        di5.a onClick = this.f15691t;
        kotlin.jvm.internal.o.g(displayPolicy, "displayPolicy");
        kotlin.jvm.internal.o.g(images, "images");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        return new c(i16, i17, i18, charSequence, i19, z16, num, num2, num3, str, displayPolicy, images, pVar, onClick);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (other instanceof c) {
            if (this.f15678d == other.i()) {
                c cVar = (c) other;
                if (this.f15679e == cVar.f15679e && this.f15680f == cVar.f15680f && kotlin.jvm.internal.o.b(this.f15681g, cVar.f15681g) && this.f15682h == cVar.f15682h && this.f15683i == cVar.f15683i && kotlin.jvm.internal.o.b(this.f15684m, cVar.f15684m) && kotlin.jvm.internal.o.b(this.f15685n, cVar.f15685n) && kotlin.jvm.internal.o.b(this.f15686o, cVar.f15686o) && this.f15688q == cVar.f15688q && kotlin.jvm.internal.o.b(this.f15689r, cVar.f15689r) && kotlin.jvm.internal.o.b(this.f15690s, cVar.f15690s) && kotlin.jvm.internal.o.b(this.f15691t, cVar.f15691t) && kotlin.jvm.internal.o.b(this.f15687p, cVar.f15687p)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f15678d, other.i());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f15678d == cVar.f15678d && this.f15679e == cVar.f15679e && this.f15680f == cVar.f15680f && kotlin.jvm.internal.o.b(this.f15681g, cVar.f15681g) && this.f15682h == cVar.f15682h && this.f15683i == cVar.f15683i && kotlin.jvm.internal.o.b(this.f15684m, cVar.f15684m) && kotlin.jvm.internal.o.b(this.f15685n, cVar.f15685n) && kotlin.jvm.internal.o.b(this.f15686o, cVar.f15686o) && kotlin.jvm.internal.o.b(this.f15687p, cVar.f15687p) && this.f15688q == cVar.f15688q && kotlin.jvm.internal.o.b(this.f15689r, cVar.f15689r) && kotlin.jvm.internal.o.b(this.f15690s, cVar.f15690s) && kotlin.jvm.internal.o.b(this.f15691t, cVar.f15691t);
    }

    @Override // c75.c
    public long getItemId() {
        return this.f15679e;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f15678d) * 31) + Integer.hashCode(this.f15679e)) * 31) + Integer.hashCode(this.f15680f)) * 31;
        CharSequence charSequence = this.f15681g;
        int iHashCode2 = (((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.f15682h)) * 31) + Boolean.hashCode(this.f15683i)) * 31;
        Integer num = this.f15684m;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f15685n;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f15686o;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.f15687p;
        int iHashCode6 = (((((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + this.f15688q.hashCode()) * 31) + this.f15689r.hashCode()) * 31;
        p pVar = this.f15690s;
        return ((iHashCode6 + (pVar != null ? pVar.hashCode() : 0)) * 31) + this.f15691t.hashCode();
    }

    @Override // bg3.e
    public int i() {
        return this.f15678d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j() {
        /*
            r4 = this;
            bg3.f r0 = r4.f15688q
            bg3.f r1 = bg3.f.f15697e
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L21
            java.lang.CharSequence r0 = r4.f15681g
            if (r0 == 0) goto L15
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = r2
            goto L16
        L15:
            r0 = r3
        L16:
            if (r0 == 0) goto L27
            java.util.List r0 = r4.f15689r
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            if (r0 != 0) goto L27
        L21:
            bg3.f r0 = r4.f15688q
            bg3.f r1 = bg3.f.f15696d
            if (r0 != r1) goto L28
        L27:
            r2 = r3
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bg3.c.j():boolean");
    }

    @Override // pb3.d
    public boolean q0(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (other instanceof c) {
            if (this.f15680f == ((c) other).f15680f) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.j(this.f15680f));
        sb6.append('\t');
        sb6.append((Object) this.f15681g);
        sb6.append(" (max: ");
        sb6.append(this.f15682h);
        sb6.append(") ");
        sb6.append(this.f15683i ? ">" : "");
        sb6.append(", margin_bottom: ");
        sb6.append(this.f15684m);
        sb6.append(", displayPolicy: ");
        sb6.append(this.f15688q);
        sb6.append(" images: ");
        sb6.append(this.f15689r);
        return sb6.toString();
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f15679e);
    }
}
