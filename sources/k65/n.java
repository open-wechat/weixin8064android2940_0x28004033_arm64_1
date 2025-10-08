package k65;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n {

    /* renamed from: q, reason: collision with root package name */
    public boolean f286690q = false;

    /* renamed from: a, reason: collision with root package name */
    public int f286674a = 35;

    /* renamed from: e, reason: collision with root package name */
    public float f286678e = 1.2f;

    /* renamed from: f, reason: collision with root package name */
    public float f286679f = 1.2f;

    /* renamed from: d, reason: collision with root package name */
    public int f286677d = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f286675b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f286676c = 6;

    /* renamed from: i, reason: collision with root package name */
    public boolean f286682i = false;

    /* renamed from: j, reason: collision with root package name */
    public int f286683j = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f286680g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f286681h = 0;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f286686m = new float[6];

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f286687n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final int[] f286688o = new int[10];

    /* renamed from: p, reason: collision with root package name */
    public final int[] f286689p = new int[10];

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f286684k = ByteBuffer.allocate(6125);

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f286685l = ByteBuffer.allocate(6125);

    public final int a(ByteBuffer byteBuffer, int i16, int i17) {
        int i18 = byteBuffer.get(i17) & 255;
        int i19 = byteBuffer.get(i17 - 1) & 255;
        int i26 = byteBuffer.get(i17 - 2) & 255;
        int i27 = byteBuffer.get(i17 + 1) & 255;
        int i28 = byteBuffer.get(i17 + 2) & 255;
        int i29 = i17 - i16;
        int i36 = byteBuffer.get(i29) & 255;
        int i37 = i16 * 2;
        int i38 = i17 - i37;
        int i39 = byteBuffer.get(i38) & 255;
        int i46 = i17 + i16;
        int i47 = byteBuffer.get(i46) & 255;
        int i48 = i17 + i37;
        int i49 = byteBuffer.get(i48) & 255;
        int i56 = byteBuffer.get(i29 - 1) & 255;
        int i57 = byteBuffer.get(i38 - 2) & 255;
        int i58 = byteBuffer.get(i46 + 1) & 255;
        int i59 = byteBuffer.get(i48 + 2) & 255;
        int i66 = byteBuffer.get(i29 + 1) & 255;
        int i67 = byteBuffer.get(i38 + 2) & 255;
        int i68 = byteBuffer.get(i46 - 1) & 255;
        int i69 = byteBuffer.get(i48 - 2) & 255;
        int i76 = i18 * 4;
        int i77 = (i76 - i19) - i26;
        int i78 = (i76 - i36) - i39;
        return Math.abs((i77 - i27) - i28) + Math.abs((i78 - i47) - i49) + Math.abs((((i76 - i56) - i57) - i58) - i59) + Math.abs((((i76 - i66) - i67) - i68) - i69) + Math.abs((i78 - i27) - i28) + Math.abs((i77 - i47) - i49) + Math.abs((i77 - i36) - i39) + Math.abs((((i76 - i47) - i49) - i27) - i28);
    }

    public final float b(float f16, float f17) {
        float f18 = 0.0f;
        if (f17 >= 80.0f && f17 >= 120.0f) {
            f18 = 0.5f;
        }
        return (f16 < 0.8f ? 4.0f : f16 < 1.5f ? 3.6f : f16 < 2.4f ? 3.2f : 2.8f) - f18;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x031d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c(byte[] r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k65.n.c(byte[], int, int):int");
    }
}
