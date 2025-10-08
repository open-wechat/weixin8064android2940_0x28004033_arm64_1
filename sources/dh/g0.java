package dh;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f211356d = new g0();

    public g0() {
        super(2);
    }

    public final String a(int i16, float f16) {
        String str = String.valueOf(fi5.d.b(f16)) + "%";
        if (str.length() > i16 - 2) {
            return wk5.i0.q("\u2588", i16);
        }
        int length = (i16 - str.length()) / 2;
        return wk5.i0.q("\u2588", length) + str + wk5.i0.q("\u2588", (i16 - length) - str.length());
    }

    @Override // di5.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Number) obj).intValue(), ((Number) obj2).floatValue());
    }
}
