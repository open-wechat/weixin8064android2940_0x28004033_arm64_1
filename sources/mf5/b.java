package mf5;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ho3.g;
import ho3.j;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements j {

    /* renamed from: a */
    public static int f304843a = 11;

    static {
        new a(null);
    }

    public b() {
        boolean z16 = false;
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_image_word_detect_rate_limit, 0);
        if (10 <= iSa && iSa < 16) {
            z16 = true;
        }
        if (z16) {
            f304843a = iSa;
        }
        m2.j("MicroMsg.WordDetectImageCompressStrategy", "initWordDetectImageCompressStrategy ratioLimit: %s, config: %s", Integer.valueOf(f304843a), Integer.valueOf(iSa));
    }

    @Override // ho3.j
    public int a(Object obj, int i16, int i17) {
        float f16;
        g request = (g) obj;
        o.g(request, "request");
        int i18 = i16 < i17 ? i16 : i17;
        int i19 = i16 > i17 ? i16 : i17;
        if (i19 <= i18 * 3) {
            float f17 = i18;
            float f18 = 384;
            f16 = ((i16 * 1.0f) / f17) * f18 * ((i17 * 1.0f) / f17) * f18;
        } else {
            float f19 = i19;
            float f26 = a51.e.CTRL_INDEX;
            f16 = ((i16 * 1.0f) / f19) * f26 * ((i17 * 1.0f) / f19) * f26;
        }
        if ((i16 * i17) / f16 > 1.0f) {
            return (int) Math.ceil((float) Math.sqrt(r5));
        }
        return 1;
    }

    @Override // ho3.j
    public Bitmap b(Object obj, Bitmap bitmap) {
        g request = (g) obj;
        o.g(request, "request");
        return bitmap;
    }

    @Override // ho3.j
    public boolean c(int i16, int i17) {
        boolean z16;
        float f16 = (i17 * 1.0f) / i16;
        float f17 = f304843a;
        if (f16 > f17 || f16 < 1.0f / f17) {
            m2.s("MicroMsg.WordDetectImageCompressStrategy", "isOverRatioLimit ratio invalid " + f16, null);
            z16 = true;
        } else {
            z16 = false;
        }
        return !z16;
    }

    @Override // ho3.j
    public String name() {
        return "MicroMsg.WordDetectImageCompressStrategy";
    }
}
