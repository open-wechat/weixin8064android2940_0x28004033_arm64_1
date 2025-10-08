package os4;

import com.tencent.mm.app.b5;
import com.tencent.mm.autogen.mmdata.rpt.DeviceIdChangeStatStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.t;
import io.flutter.util.PathUtils;
import java.io.File;
import java.util.Locale;
import v55.u0;
import vn.t0;
import vn.w0;

/* loaded from: classes10.dex */
public class b implements t0 {
    public b(a aVar) {
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (a3.q()) {
            oh5.g gVar = t.f222349a;
            try {
                if (((Boolean) ((oh5.n) t.f222349a).getValue()).booleanValue()) {
                    String cacheDirectory = PathUtils.getCacheDirectory(a3.f181960a);
                    kotlin.jvm.internal.o.f(cacheDirectory, "getCacheDirectory(...)");
                    File file = new File(cacheDirectory, t.f222350b);
                    if (file.exists()) {
                        m2.j("MicroMsg.FlutterCacheUtil", "markInvalid", null);
                        File file2 = new File(cacheDirectory, t.f222351c);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        file.renameTo(new File(file2, String.valueOf(System.nanoTime())));
                    }
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.FlutterCacheUtil", th6, "markInvalid error", new Object[0]);
            }
            b5.f("MicroMsg.BaseStartupRoutine", "[!!] Reset DeviceInfo. InstallTime(%s -> %s), Model(%s -> %s), MMGUID(%s, %s -> %s), AndroidID(%s -> %s)", str, str2, str5, str6, w0.k(), str7, str8, str3, str4);
            DeviceIdChangeStatStruct deviceIdChangeStatStruct = new DeviceIdChangeStatStruct();
            deviceIdChangeStatStruct.f53061d = deviceIdChangeStatStruct.b("PreFirstInstallTime", str, true);
            deviceIdChangeStatStruct.f53062e = deviceIdChangeStatStruct.b("CurFirstInstallTime", str2, true);
            deviceIdChangeStatStruct.f53063f = deviceIdChangeStatStruct.b("PreAndroidId", str3, true);
            deviceIdChangeStatStruct.f53064g = deviceIdChangeStatStruct.b("CurAndroidId", str4, true);
            deviceIdChangeStatStruct.f53065h = deviceIdChangeStatStruct.b("PreDeviceModel", str5, true);
            deviceIdChangeStatStruct.f53066i = deviceIdChangeStatStruct.b("CurDeviceModel", str6, true);
            deviceIdChangeStatStruct.n();
            String strM = deviceIdChangeStatStruct.m();
            if (!x8.K0(strM)) {
                b5.b(28619, strM);
            }
            b5.b(21019, String.format(Locale.ENGLISH, "51001,%s,,%s", u0.a(a3.f181960a), 1));
        }
    }
}
