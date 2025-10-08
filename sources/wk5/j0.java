package wk5;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ char[] f393293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f393294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(char[] cArr, boolean z16) {
        super(2);
        this.f393293d = cArr;
        this.f393294e = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        CharSequence $receiver = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        int iJ = n0.J($receiver, this.f393293d, iIntValue, this.f393294e);
        if (iJ < 0) {
            return null;
        }
        return new oh5.l(Integer.valueOf(iJ), 1);
    }
}
