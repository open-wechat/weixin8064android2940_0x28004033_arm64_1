package rg;

/* loaded from: classes11.dex */
public final class y2 extends a3 {

    /* renamed from: f, reason: collision with root package name */
    public final String f345433f;

    /* renamed from: g, reason: collision with root package name */
    public final int f345434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(String pattern, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(pattern, "pattern");
        this.f345433f = pattern;
        this.f345434g = i16;
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        String str = threadIdCard.f345280a;
        String str2 = this.f345433f;
        if (!kotlin.jvm.internal.o.b(str, str2)) {
            if (!kotlin.jvm.internal.o.b(str, str2 + 'J')) {
                return 0;
            }
        }
        return this.f345434g;
    }

    public /* synthetic */ y2(String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, (i17 & 2) != 0 ? 1 : i16);
    }
}
