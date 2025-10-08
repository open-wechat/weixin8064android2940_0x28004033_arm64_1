package vn;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class x0 {
    public static void a(int i16, int i17, int i18, boolean z16) {
        m2.j("MicroMsg.DeviceInfoDiagHelper", "[+] report idkey id: %s, key: %s, val: %s, isImportant: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(z16));
        ql3.f.INSTANCE.idkeyStat(i16, i17, i18, z16);
    }
}
