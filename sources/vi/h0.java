package vi;

import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.util.StatusInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.LinkedHashMap;
import java.util.Map;
import ph5.b1;
import ph5.q0;

/* loaded from: classes10.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final StatusInfo a(int i16) {
        Map map = q0.f327432d;
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File("/proc/" + i16 + "/status")), wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                vk5.l lVarL = vk5.d0.l(ai5.v.b(bufferedReader), f0.f381925d);
                Map linkedHashMap = new LinkedHashMap();
                vk5.h hVar = new vk5.h((vk5.i) lVarL);
                while (hVar.hasNext()) {
                    oh5.l lVar = (oh5.l) hVar.next();
                    linkedHashMap.put(lVar.f319907d, lVar.f319908e);
                }
                int size = linkedHashMap.size();
                if (size == 0) {
                    linkedHashMap = map;
                } else if (size == 1) {
                    linkedHashMap = b1.e(linkedHashMap);
                }
                ai5.b.a(bufferedReader, null);
                map = linkedHashMap;
            } finally {
            }
        } catch (Throwable th6) {
            j.d("Matrix.MemoryInfoFactory", th6, "", new Object[0]);
        }
        StatusInfo statusInfo = new StatusInfo("default", -1L, -1L, -1L, -1L, -1L, -1, -1);
        try {
            g0 g0Var = g0.f381930d;
            String str = (String) map.get("State");
            if (str == null) {
                str = Platform.UNKNOWN;
            }
            String strB = wk5.b0.b(str);
            long jA = g0Var.a(map, "FDSize");
            long jA2 = g0Var.a(map, "VmSize");
            long jA3 = g0Var.a(map, "VmRSS");
            long jA4 = g0Var.a(map, "VmSwap");
            long jA5 = g0Var.a(map, "Threads");
            h0 h0Var = StatusInfo.f34539o;
            return new StatusInfo(strB, jA, jA2, jA3, jA4, jA5, h0Var.b(i16), h0Var.c(i16));
        } catch (Throwable th7) {
            j.d("Matrix.MemoryInfoFactory", th7, "", new Object[0]);
            return statusInfo;
        }
    }

    public final int b(int i16) {
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File("/proc/" + i16 + "/oom_adj")), wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                int i17 = Integer.parseInt((String) vk5.d0.j(ai5.v.b(bufferedReader)));
                ai5.b.a(bufferedReader, null);
                return i17;
            } finally {
            }
        } catch (Throwable unused) {
            return Integer.MAX_VALUE;
        }
    }

    public final int c(int i16) {
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File("/proc/" + i16 + "/oom_score_adj")), wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                int i17 = Integer.parseInt((String) vk5.d0.j(ai5.v.b(bufferedReader)));
                ai5.b.a(bufferedReader, null);
                return i17;
            } finally {
            }
        } catch (Throwable unused) {
            return Integer.MAX_VALUE;
        }
    }
}
