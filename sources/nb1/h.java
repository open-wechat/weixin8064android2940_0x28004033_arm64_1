package nb1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public abstract class h {
    public static int a(int i16) {
        int i17 = i16 != 0 ? i16 != 8 ? i16 != 9 ? 0 : 180 : -90 : 90;
        m2.j("Luggage.WXA.WindowFullscreenHandler.Factory", "convertActivityOrientation2Direction [%d]->[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
        return i17;
    }
}
