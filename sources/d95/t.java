package d95;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public final class t {
    public t(kotlin.jvm.internal.i iVar) {
    }

    public final u a(ByteBuffer byteData) {
        kotlin.jvm.internal.o.g(byteData, "byteData");
        byteData.clear();
        byteData.order(ByteOrder.LITTLE_ENDIAN);
        short s16 = byteData.getShort();
        byte b16 = byteData.get();
        byte b17 = byteData.get();
        byte b18 = byteData.get();
        byte b19 = byteData.get();
        byte b26 = byteData.get();
        byte b27 = byteData.get();
        byte b28 = byteData.get();
        byte b29 = byteData.get();
        short s17 = byteData.getShort();
        if (s17 < 5) {
            s17 = u.f209346n[s17];
        }
        short s18 = u.f209344l[b18];
        int i16 = s17 > 100 ? 10000 / s17 : s17;
        int i17 = (i16 < 10 || b18 < 4) ? s18 : u.f209345m[(b18 / 2) - 2][(i16 - 8) / 5];
        short s19 = s17 >= 100 ? s18 : i17 == true ? 1 : 0;
        if (s17 < 100) {
            i17 = s18;
        }
        return new u(s19, i17, s16, b16, b17, b19, b26 == 1, b27 == 1, b28 == 1, b29, null);
    }
}
