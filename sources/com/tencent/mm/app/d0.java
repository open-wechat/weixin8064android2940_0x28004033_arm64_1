package com.tencent.mm.app;

import android.content.Context;
import android.content.pm.PackageManager;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.io.RandomAccessFile;

/* loaded from: classes9.dex */
public abstract class d0 {

    /* renamed from: a */
    public static final String f50690a = com.tencent.mm.storage.z2.f184811a + "channel_history.cfg";

    public static void a(Context context) {
        int i16;
        yj.b bVarB;
        yj.c cVar;
        com.tencent.mm.sdk.platformtools.a0.e(context);
        RandomAccessFile randomAccessFileC = null;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir;
            if (context.getApplicationInfo().targetSdkVersion <= 29 && (bVarB = yj.b.b(str)) != null && (cVar = bVarB.f437125b) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChannelHistory", "apk external info not null", null);
                int i17 = cVar.f437127e;
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.a0.f181947b = i17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChannelHistory", "read channelId from apk external", null);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChannelHistory", "NameNotFoundException", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChannelHistory", "Exception in initChannel, %s", e16.getMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChannelHistory", "now channel id = %d, proce name = %s", Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b), z.f51272c);
        if (!b()) {
            try {
                try {
                    randomAccessFileC = com.tencent.mm.vfs.w6.C(f50690a, true);
                    randomAccessFileC.write(String.format("%d\n", Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b)).getBytes());
                    try {
                        randomAccessFileC.close();
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChannelHistory", e17, "Close ChannelHistory History file failed.", "");
                    }
                } catch (Throwable th6) {
                    if (randomAccessFileC != null) {
                        try {
                            randomAccessFileC.close();
                        } catch (Exception e18) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChannelHistory", e18, "Close ChannelHistory History file failed.", "");
                        }
                    }
                    throw th6;
                }
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChannelHistory", e19, "Open ChannelHistory History file failed.", "");
                if (randomAccessFileC != null) {
                    try {
                        randomAccessFileC.close();
                    } catch (Exception e26) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChannelHistory", e26, "Close ChannelHistory History file failed.", "");
                    }
                }
            }
        }
        com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(context);
        if (sVarB == null || (i16 = sVarB.f60652a) == -1) {
            return;
        }
        com.tencent.mm.sdk.platformtools.a0.f181947b = i16;
    }

    public static boolean b() {
        z7 z7VarA = z7.a(f50690a);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }
}
