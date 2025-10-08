package xb0;

import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes6.dex */
public final class m2 extends bv4.w implements yb0.p2 {
    public String aa(String str, int i16) {
        vk4.c cVar = vk4.c.f383985a;
        if (x8.K0(str)) {
            return "";
        }
        if (-1 == i16) {
            return vk4.c.b(cVar, String.valueOf(str), false, 2, null);
        }
        return vk4.c.b(cVar, String.valueOf(str), false, 2, null) + "|itemShowType=" + i16;
    }
}
