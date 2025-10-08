package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Point;
import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class p2 {
    public p2(kotlin.jvm.internal.i iVar) {
    }

    public static final vn.q1 a(p2 p2Var, vn.d1 d1Var, int i16, int i17) {
        p2Var.getClass();
        kotlin.jvm.internal.o.d(d1Var);
        Camera.Parameters parametersC = d1Var.c();
        Point point = new Point(i16, i17);
        String str = parametersC.get("preview-size-values");
        if (str == null) {
            str = parametersC.get("preview-size-value");
        }
        Point point2 = null;
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.CaptureRender", "preview-size-values parameter: ".concat(str), null);
            String[] strArrSplit = r2.f141284w.split(str);
            kotlin.jvm.internal.o.f(strArrSplit, "split(...)");
            int length = strArrSplit.length;
            int i18 = Integer.MAX_VALUE;
            int i19 = 0;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                if (i19 >= length) {
                    break;
                }
                String str2 = strArrSplit[i19];
                kotlin.jvm.internal.o.d(str2);
                int length2 = str2.length() - 1;
                int i28 = 0;
                boolean z16 = false;
                while (i28 <= length2) {
                    boolean z17 = kotlin.jvm.internal.o.i(str2.charAt(!z16 ? i28 : length2), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        }
                        length2--;
                    } else if (z17) {
                        i28++;
                    } else {
                        z16 = true;
                    }
                }
                String string = str2.subSequence(i28, length2 + 1).toString();
                int iH = wk5.n0.H(string, 'x', 0, false, 6, null);
                if (iH < 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.CaptureRender", "Bad preview-size: ".concat(string), null);
                } else {
                    try {
                        String strSubstring = string.substring(0, iH);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        int iO = x8.O(strSubstring, 0);
                        String strSubstring2 = string.substring(iH + 1);
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        int iO2 = x8.O(strSubstring2, 0);
                        int iAbs = Math.abs(iO - point.x) + Math.abs(iO2 - point.y);
                        if (iAbs == 0) {
                            i27 = iO2;
                            i26 = iO;
                            break;
                        }
                        if (iAbs < i18 && iO != iO2) {
                            i27 = iO2;
                            i18 = iAbs;
                            i26 = iO;
                        }
                    } catch (NumberFormatException unused) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.CaptureRender", "Bad preview-size: ".concat(string), null);
                    }
                }
                i19++;
            }
            if (i26 > 0 && i27 > 0) {
                point2 = new Point(i26, i27);
            }
        }
        if (point2 == null) {
            point2 = new Point((point.x >> 3) << 3, (point.y >> 3) << 3);
        }
        return new vn.q1(point2.x, point2.y);
    }
}
