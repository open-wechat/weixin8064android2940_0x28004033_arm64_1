package com.tencent.mm.app;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.ArrayMap;
import com.tencent.mm.boot.BuildConfig;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public abstract class r5 {
    public static void a(Context context) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SetupBaseBuildInfo", e16, "", new Object[0]);
            bundle = null;
        }
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SetupBaseBuildInfo", "meta bundle is null!!!!", null);
        } else {
            String str = vj0.a.f383341a;
            vj0.a.f383341a = bundle.getBoolean("com.tencent.mm.BuildInfo.PATCH_ENABLED") ? "true" : "false";
            vj0.a.f383342b = bundle.getString("com.tencent.mm.BuildInfo.BUILD_REV");
            vj0.a.f383343c = "0x" + Integer.toHexString(bundle.getInt("com.tencent.mm.BuildInfo.CLIENT_VERSION"));
            vj0.a.f383345e = bundle.getString("com.tencent.mm.BuildInfo.BUILD_TIME");
            bundle.getString("com.tencent.mm.BuildInfo.BUILD_HOSTNAME");
            vj0.a.f383346f = bundle.getString("com.tencent.mm.BuildInfo.BUILD_TAG");
            bundle.getString("com.tencent.mm.BuildInfo.BUILD_OWNER");
            vj0.a.f383347g = bundle.getString("com.tencent.mm.BuildInfo.BUILD_COMMAND");
            bundle.getString("com.tencent.mm.BuildInfo.BUILD_SVNPATH");
            vj0.a.f383349i = bundle.getBoolean("com.tencent.mm.BuildInfo.BUILD_IS_ARM64", false);
            vj0.a.f383350j = bundle.getString(ShareConstants.TINKER_ID);
        }
        com.tencent.mm.sdk.platformtools.z.f182616a = BuildConfig.BUILD_TAG;
        com.tencent.mm.sdk.platformtools.z.f182617b = "null";
        com.tencent.mm.sdk.platformtools.z.f182618c = BuildConfig.TIME;
        com.tencent.mm.sdk.platformtools.z.f182619d = "null";
        com.tencent.mm.sdk.platformtools.z.f182620e = BuildConfig.REV;
        com.tencent.mm.sdk.platformtools.z.f182621f = BuildConfig.SVNPATH;
        String str2 = vj0.a.f383341a;
        com.tencent.mm.sdk.platformtools.z.f182622g = "0x28004033";
        com.tencent.mm.sdk.platformtools.z.f182623h = Integer.decode("0x28004033").intValue();
        com.tencent.mm.sdk.platformtools.z.f182624i = true;
        com.tencent.mm.sdk.platformtools.z.f182625j = BuildConfig.MATRIX_VERSION;
        com.tencent.mm.sdk.platformtools.z.f182626k = vj0.a.f383349i;
        com.tencent.mm.sdk.platformtools.z.f182627l = "default";
        com.tencent.mm.sdk.platformtools.z.f182628m = BuildConfig.TINKER_VERSION;
        com.tencent.mm.sdk.platformtools.z.f182629n = "";
        com.tencent.mm.sdk.platformtools.z.f182630o = BuildConfig.FLUTTER_SDK_VERSION;
        com.tencent.mm.sdk.platformtools.z.f182631p = qq2.h.b();
        com.tencent.mm.sdk.platformtools.z.f182632q = BuildConfig.BUILD_RAND_ID;
        com.tencent.mm.sdk.platformtools.z.f182633r = BuildConfig.MAAS_VERSION_INT;
        com.tencent.mm.sdk.platformtools.z.f182634s = -1;
        com.tencent.mm.sdk.platformtools.z.f182635t = true;
        ArrayMap arrayMap = new ArrayMap();
        for (Field field : BuildConfig.class.getFields()) {
            try {
                field.getName();
                field.get(null);
                arrayMap.put(field.getName(), field.get(null));
            } catch (IllegalAccessException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SetupBaseBuildInfo", e17, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.z1 z1Var = com.tencent.mm.sdk.platformtools.z.f182636u;
        if (!z1Var.f182640b) {
            z1Var.f182639a.putAll(arrayMap);
        }
        z1Var.f182640b = true;
    }
}
