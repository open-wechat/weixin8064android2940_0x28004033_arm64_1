package go3;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k1 f254928d = new k1();

    public k1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Number) ((oh5.n) o1.f254975f).getValue()).intValue();
        for (int i16 = 0; i16 < iIntValue; i16++) {
            arrayList.add("ScanCamera_" + i16);
        }
        return arrayList;
    }
}
