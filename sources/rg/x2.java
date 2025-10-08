package rg;

/* loaded from: classes11.dex */
public final class x2 extends a3 {

    /* renamed from: f, reason: collision with root package name */
    public final String f345423f;

    /* renamed from: g, reason: collision with root package name */
    public final int f345424g;

    /* JADX WARN: Illegal instructions before constructor call */
    public x2(String pattern, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(pattern, "pattern");
        super(i16);
        this.f345423f = pattern;
        this.f345424g = i16;
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        String str = threadIdCard.f345280a;
        String str2 = this.f345423f;
        if (!wk5.i0.m(str, str2, false, 2, null)) {
            if (!wk5.i0.m(str, str2 + 'J', false, 2, null)) {
                return 0;
            }
        }
        return this.f345424g;
    }
}
