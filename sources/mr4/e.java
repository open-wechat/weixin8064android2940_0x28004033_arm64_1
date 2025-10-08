package mr4;

/* loaded from: classes9.dex */
public final class e extends kr4.i {

    /* renamed from: e, reason: collision with root package name */
    public String f306419e;

    /* renamed from: f, reason: collision with root package name */
    public int f306420f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f306421g;

    public e(long j16) {
        super(j16);
        this.f306419e = "";
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (kotlin.jvm.internal.o.b(eVar.f306419e, this.f306419e) && eVar.f306421g == this.f306421g && eVar.f306420f == this.f306420f) {
                return true;
            }
        }
        return false;
    }

    @Override // kr4.i
    public String toString() {
        return super.toString() + "curRedDotText [" + this.f306419e + "] curRedDotUnReadCnt [" + this.f306420f + "] curIsRedDot = [" + this.f306421g + ']';
    }
}
