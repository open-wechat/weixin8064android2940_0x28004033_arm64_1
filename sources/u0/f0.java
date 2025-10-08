package u0;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f368585d = new f0();

    public f0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.t it = (v0.t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        float f16 = it.f377613a;
        float f17 = it.f377614b;
        return new a2.i1((Float.floatToIntBits(f16) << 32) | (Float.floatToIntBits(f17) & KeyboardMap.kValueMask));
    }
}
