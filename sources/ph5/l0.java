package ph5;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f327414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(int i16) {
        super(1);
        this.f327414d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f327414d + '.');
    }
}
