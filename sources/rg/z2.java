package rg;

/* loaded from: classes11.dex */
public final class z2 extends a3 {

    /* renamed from: f, reason: collision with root package name */
    public final String f345445f;

    /* renamed from: g, reason: collision with root package name */
    public final int f345446g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(String pattern, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(pattern, "pattern");
        this.f345445f = pattern;
        this.f345446g = i16;
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        String str = threadIdCard.f345280a;
        String str2 = this.f345445f;
        if (!wk5.i0.x(str, str2, false, 2, null)) {
            if (!kotlin.jvm.internal.o.b(str, str2 + 'J')) {
                return 0;
            }
        }
        return this.f345446g;
    }

    public /* synthetic */ z2(String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, (i17 & 2) != 0 ? 1 : i16);
    }
}
