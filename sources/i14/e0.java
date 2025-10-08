package i14;

import vn.v1;

/* loaded from: classes10.dex */
public class e0 implements gd5.e {
    public void a(int i16, String str) {
        if (i16 == 104) {
            if (str != null && str.contains("Finger")) {
                if (!((v1.f384940h.f384923b & 1) > 0)) {
                    return;
                }
            } else if (str != null && str.contains("Face")) {
                if (!((v1.f384940h.f384923b & 2) > 0)) {
                    return;
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24610, "8", "1", String.valueOf(i16), str);
    }
}
