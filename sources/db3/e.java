package db3;

/* loaded from: classes9.dex */
public final class e implements c75.c {

    /* renamed from: d */
    public final xa3.u f209781d;

    public e(xa3.u mv5) {
        kotlin.jvm.internal.o.g(mv5, "mv");
        this.f209781d = mv5;
    }

    @Override // c75.c
    public long getItemId() {
        xa3.u uVar = this.f209781d;
        Long l16 = uVar.f421964a;
        if (l16 != null) {
            return l16.longValue();
        }
        Long l17 = uVar.f421966c;
        if (l17 != null) {
            return l17.longValue();
        }
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
