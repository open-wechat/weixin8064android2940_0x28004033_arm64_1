package db5;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f209880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i16) {
        super(1);
        this.f209880d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf((((Number) obj).intValue() & this.f209880d) != 0);
    }
}
