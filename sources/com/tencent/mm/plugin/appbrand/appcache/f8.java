package com.tencent.mm.plugin.appbrand.appcache;

import android.content.res.AssetManager;
import com.google.android.gms.dynamite.ProviderConstants;
import java.io.FileNotFoundException;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class f8 {

    /* renamed from: a */
    public static final int f71145a;

    /* renamed from: b */
    public static final e8 f71146b;

    /* renamed from: c */
    public static Boolean f71147c;

    static {
        String strA;
        try {
            strA = a();
        } catch (Exception unused) {
        }
        int iOptInt = (com.tencent.mm.sdk.platformtools.x8.K0(strA) || !com.tencent.mm.vfs.w6.k(strA)) ? -1 : new JSONObject(com.tencent.mm.vfs.w6.N(strA)).optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        e8 e8Var = e8.STABLE;
        if (iOptInt > 0) {
            f71145a = iOptInt;
            f71146b = e8Var;
        } else {
            f71145a = 1289;
            f71146b = e8Var;
        }
        f71147c = null;
    }

    public static String a() {
        return new com.tencent.mm.vfs.r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir().getAbsolutePath() + "/MockLibInfo.json").o();
    }

    public static InputStream b(String str) {
        AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
        try {
            return str.endsWith(".js") ? assets.open(str.concat(".nocompress"), 3) : assets.open(str, 3);
        } catch (Exception e16) {
            if (!(e16 instanceof FileNotFoundException)) {
                return null;
            }
            try {
                return assets.open(str, 3);
            } catch (Exception unused) {
                return null;
            }
        }
    }
}
