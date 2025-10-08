package dq;

/* loaded from: classes10.dex */
public final class a1 extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final bq.c0 f215309b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f215310c;

    /* renamed from: d, reason: collision with root package name */
    public final int f215311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(bq.c0 smileyInfo, boolean z16, int i16) {
        super(1);
        kotlin.jvm.internal.o.g(smileyInfo, "smileyInfo");
        this.f215309b = smileyInfo;
        this.f215310c = z16;
        this.f215311d = i16;
    }

    @Override // dq.u0
    public boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof a1)) {
            a1 a1Var = (a1) obj;
            if (a1Var.f215310c == this.f215310c && kotlin.jvm.internal.o.b(a1Var.f215309b.f17319a, this.f215309b.f17319a)) {
                return true;
            }
        }
        return false;
    }
}
