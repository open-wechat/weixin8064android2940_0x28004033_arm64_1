package com.tencent.mm.storage;

import android.os.Build;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class i9 extends ht4.q0 {

    /* renamed from: d */
    public final r2 f183490d;

    public i9(r2 r2Var) {
        this.f183490d = null;
        this.f183490d = r2Var;
    }

    public static boolean G0(String str) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        try {
            if (com.tencent.mm.sdk.platformtools.da.c(str, "deviceinfoconfig", null) == null || !rg0.j1.a()) {
                return false;
            }
            rg0.j1.i();
            rg0.j1.u().j().x0(str);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServerConfigInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return false;
        }
    }

    public static String e0() {
        StringBuffer stringBuffer = new StringBuffer("<deviceinfo><MANUFACTURER name=\"");
        stringBuffer.append(Build.MANUFACTURER);
        stringBuffer.append("\"><MODEL name=\"");
        stringBuffer.append(vn.w0.m());
        stringBuffer.append("\"><VERSION_RELEASE name=\"");
        stringBuffer.append(Build.VERSION.RELEASE);
        stringBuffer.append("\"><VERSION_INCREMENTAL name=\"");
        stringBuffer.append(Build.VERSION.INCREMENTAL);
        stringBuffer.append("\"><DISPLAY name=\"");
        stringBuffer.append(Build.DISPLAY);
        stringBuffer.append("\"></DISPLAY></VERSION_INCREMENTAL></VERSION_RELEASE></MODEL></MANUFACTURER></deviceinfo>");
        return stringBuffer.toString();
    }

    public static String s0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strReplace = Build.FINGERPRINT;
        if (strReplace != null) {
            strReplace = strReplace.replace("/", ":");
        }
        linkedHashMap.put(FingerprintManagerProxy.FINGERPRINT_SERVICE, strReplace);
        linkedHashMap.put("manufacturer", Build.MANUFACTURER);
        linkedHashMap.put(TPReportKeys.Common.COMMON_DEVICE_NAME, Build.DEVICE);
        linkedHashMap.put("model", vn.w0.m());
        linkedHashMap.put("product", Build.PRODUCT);
        linkedHashMap.put("board", Build.BOARD);
        linkedHashMap.put("release", Build.VERSION.RELEASE);
        linkedHashMap.put("codename", Build.VERSION.CODENAME);
        linkedHashMap.put("incremental", Build.VERSION.INCREMENTAL);
        linkedHashMap.put("display", Build.DISPLAY);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        StringBuilder sb6 = new StringBuilder("<key>");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null) {
                key = "unknow";
            }
            if (value == null) {
                value = "unknow";
            }
            sb6.append("<" + key + ">");
            sb6.append(value);
            sb6.append("</" + key + ">");
        }
        sb6.append("</key>");
        return sb6.toString();
    }

    public String q0(int i16) {
        return (String) this.f183490d.l(i16, null);
    }

    public void t0() {
        String str = (String) this.f183490d.l(77825, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServerConfigInfoStorage", "hy: readConfig xml " + str, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            super.doNotify(str);
        }
        int i16 = 0;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServerConfigInfoStorage", "hy: got conf from db", null);
        } else {
            String str2 = z2.f184811a + "deviceconfig.cfg";
            if (com.tencent.mm.vfs.w6.k(str2)) {
                byte[] bArrO = com.tencent.mm.vfs.w6.O(str2, 0, -1);
                if (com.tencent.mm.sdk.platformtools.x8.M0(bArrO)) {
                    i16 = -2;
                } else {
                    String str3 = new String(bArrO, Charset.defaultCharset());
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                        i16 = -3;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServerConfigInfoStorage", "hy: read from file: %s", str3);
                        x0(str3);
                    }
                }
            } else {
                i16 = -1;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServerConfigInfoStorage", "hy: read from local retcode: %d", Integer.valueOf(i16));
    }

    public int x0(String str) throws Throwable {
        com.tencent.mm.vfs.a7 a7Var;
        this.f183490d.w(77825, str);
        String str2 = z2.f184811a;
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.a7 a7Var2 = null;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        try {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServerConfigInfoStorage", "writeConfigToLocalFile, path: %s, info:%s", str2.concat("deviceconfig.cfg"), str);
                a7Var = new com.tencent.mm.vfs.a7(str2.concat("deviceconfig.cfg"));
                try {
                    a7Var.write(str);
                    a7Var.close();
                    try {
                        a7Var.close();
                    } catch (Exception e16) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServerConfigInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                    }
                } catch (Exception e17) {
                    e = e17;
                    a7Var2 = a7Var;
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServerConfigInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e));
                    if (a7Var2 != null) {
                        try {
                            a7Var2.close();
                        } catch (Exception e18) {
                            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServerConfigInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e18));
                        }
                    }
                    super.doNotify(str);
                    return 0;
                } catch (Throwable th6) {
                    th = th6;
                    if (a7Var != null) {
                        try {
                            a7Var.close();
                        } catch (Exception e19) {
                            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServerConfigInfoStorage", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e19));
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                a7Var = a7Var2;
            }
        } catch (Exception e26) {
            e = e26;
        }
        super.doNotify(str);
        return 0;
    }
}
