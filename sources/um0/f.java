package um0;

import android.media.MediaFormat;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;
import ph5.p0;
import wk5.i0;

/* loaded from: classes7.dex */
public abstract class f {
    public static final List a(String str, double[] result, int i16) {
        boolean z16;
        int i17;
        kotlin.jvm.internal.o.g(result, "result");
        if (str == null || !w6.k(str)) {
            return p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        fo.c cVar = new fo.c();
        try {
            try {
                cVar.k(str);
                int iD = cVar.d();
                int i18 = 0;
                while (true) {
                    if (i18 >= iD) {
                        z16 = false;
                        break;
                    }
                    MediaFormat mediaFormatE = cVar.e(i18);
                    kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
                    String string = mediaFormatE.getString("mime");
                    kotlin.jvm.internal.o.d(string);
                    if (i0.w(string, "video/", false)) {
                        cVar.i(i18);
                        z16 = true;
                        break;
                    }
                    i18++;
                }
                if (z16) {
                    ArrayList arrayList2 = new ArrayList();
                    int iMin = Integer.MAX_VALUE;
                    int iMax = 0;
                    int i19 = 0;
                    int i26 = 1000000;
                    do {
                        long jB = cVar.b();
                        if (jB == -1) {
                            break;
                        }
                        arrayList.add(Long.valueOf(jB));
                        if (jB > i26) {
                            arrayList2.add(Integer.valueOf(i19));
                            i17 = i19;
                            iMax = Math.max(iMax, i17);
                            iMin = Math.min(iMin, i17);
                            if (iMax - iMin >= i16) {
                                break;
                            }
                            i26 += 1000000;
                            i19 = 0;
                        } else {
                            i19++;
                        }
                    } while (cVar.a());
                    i17 = i19;
                    if (i26 <= 1000000) {
                        arrayList2.add(Integer.valueOf(i17));
                        iMax = Math.max(iMax, i17);
                        iMin = Math.min(iMin, i17);
                    }
                    result[0] = iMin;
                    result[1] = iMax;
                    result[2] = n0.J(arrayList2);
                }
            } catch (Exception e16) {
                m2.e("FPSComputer", "compute fps error: " + e16.getLocalizedMessage(), null);
                g0.INSTANCE.z(986L, 103L);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder("compute fps for file: ");
            sb6.append(str);
            sb6.append(", threshold = ");
            sb6.append(i16);
            sb6.append(" frames = ");
            sb6.append(arrayList.size());
            sb6.append(", execute time = ");
            long j16 = jCurrentTimeMillis2 - jCurrentTimeMillis;
            sb6.append(j16);
            sb6.append("ms, min fps = ");
            sb6.append(result[0]);
            sb6.append(", max fps = ");
            sb6.append(result[1]);
            sb6.append(", avg fps = ");
            sb6.append(result[2]);
            m2.j("FPSComputer", sb6.toString(), null);
            g0.INSTANCE.B(986L, 102L, j16);
            return arrayList;
        } finally {
            cVar.g();
        }
    }
}
