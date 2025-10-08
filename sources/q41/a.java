package q41;

import bv4.n0;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.wxmm.v2helper;
import gc5.k0;
import gc5.w;
import gc5.x;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oh5.n;
import v80.w2;
import w80.t2;
import w80.u2;

/* loaded from: classes13.dex */
public class a extends b {

    /* renamed from: d, reason: collision with root package name */
    public final String f333028d;

    /* renamed from: e, reason: collision with root package name */
    public t2 f333029e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f333030f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f333031g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f333032h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f333033i;

    public a(e eVar, String str) {
        super(eVar);
        ((w2) ((u2) n0.c(u2.class))).getClass();
        x type = (x) ((n) k0.f237391b).getValue();
        o.g(type, "type");
        this.f333029e = new w();
        this.f333030f = new Object();
        this.f333031g = false;
        this.f333028d = str;
    }

    public int[] a(String str) {
        HashSet hashSet = new HashSet();
        if (str.contains("barcode")) {
            hashSet.add(1);
        }
        if (str.contains("qrcode")) {
            hashSet.add(2);
        }
        int[] iArr = new int[hashSet.size()];
        Iterator it = hashSet.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num != null) {
                iArr[i16] = num.intValue();
                i16++;
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[PHI: r7
  0x0029: PHI (r7v8 int) = (r7v4 int), (r7v11 int) binds: [B:20:0x003c, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect b(android.graphics.Rect r10, android.graphics.Point r11, int r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q41.a.b(android.graphics.Rect, android.graphics.Point, int, int, int, int):android.graphics.Rect");
    }

    public final void c(QbarNative$QBarPoint qbarNative$QBarPoint, int i16, int i17, int i18, int i19, int i26) {
        int i27;
        int i28;
        if (qbarNative$QBarPoint == null) {
            return;
        }
        if (i26 == 90 || i26 == 270) {
            i27 = i16;
            i28 = i17;
        } else {
            i28 = i16;
            i27 = i17;
        }
        float f16 = qbarNative$QBarPoint.f201847x0;
        float f17 = qbarNative$QBarPoint.f201848x1;
        float f18 = qbarNative$QBarPoint.f201849x2;
        float f19 = qbarNative$QBarPoint.f201850x3;
        float f26 = qbarNative$QBarPoint.f201851y0;
        float f27 = qbarNative$QBarPoint.f201852y1;
        float f28 = qbarNative$QBarPoint.f201853y2;
        float f29 = qbarNative$QBarPoint.f201854y3;
        int i29 = 360 - ((i26 * 2) % v2helper.VOIP_ENC_HEIGHT_LV1);
        if (i29 == 90) {
            float f36 = i28;
            qbarNative$QBarPoint.f201847x0 = f36 - f19;
            qbarNative$QBarPoint.f201848x1 = f36 - f16;
            qbarNative$QBarPoint.f201849x2 = f36 - f17;
            qbarNative$QBarPoint.f201850x3 = f36 - f18;
            qbarNative$QBarPoint.f201851y0 = f29;
            qbarNative$QBarPoint.f201852y1 = f26;
            qbarNative$QBarPoint.f201853y2 = f27;
            qbarNative$QBarPoint.f201854y3 = f28;
        } else if (i29 == 180) {
            float f37 = i28;
            qbarNative$QBarPoint.f201847x0 = f37 - f18;
            qbarNative$QBarPoint.f201848x1 = f37 - f19;
            qbarNative$QBarPoint.f201849x2 = f37 - f16;
            qbarNative$QBarPoint.f201850x3 = f37 - f17;
            float f38 = i27;
            qbarNative$QBarPoint.f201851y0 = f38 - f28;
            qbarNative$QBarPoint.f201852y1 = f38 - f29;
            qbarNative$QBarPoint.f201853y2 = f38 - f26;
            qbarNative$QBarPoint.f201854y3 = f38 - f27;
        } else if (i29 == 270) {
            qbarNative$QBarPoint.f201847x0 = f17;
            qbarNative$QBarPoint.f201848x1 = f18;
            qbarNative$QBarPoint.f201849x2 = f19;
            qbarNative$QBarPoint.f201850x3 = f16;
            float f39 = i27;
            qbarNative$QBarPoint.f201851y0 = f39 - f27;
            qbarNative$QBarPoint.f201852y1 = f39 - f28;
            qbarNative$QBarPoint.f201853y2 = f39 - f29;
            qbarNative$QBarPoint.f201854y3 = f39 - f26;
        }
        float fMax = Math.max((i19 * 1.0f) / i27, (i18 * 1.0f) / i28);
        qbarNative$QBarPoint.f201847x0 *= fMax;
        qbarNative$QBarPoint.f201848x1 *= fMax;
        qbarNative$QBarPoint.f201849x2 *= fMax;
        qbarNative$QBarPoint.f201850x3 *= fMax;
        qbarNative$QBarPoint.f201851y0 *= fMax;
        qbarNative$QBarPoint.f201852y1 *= fMax;
        qbarNative$QBarPoint.f201853y2 *= fMax;
        qbarNative$QBarPoint.f201854y3 *= fMax;
    }
}
