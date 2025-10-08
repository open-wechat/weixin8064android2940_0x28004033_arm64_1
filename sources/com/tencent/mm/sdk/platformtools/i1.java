package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public abstract class i1 {

    /* renamed from: a */
    public static o0.a f182132a = new i1$$a();

    public static Uri a(Context context, com.tencent.mm.vfs.r6 r6Var) {
        if (((Boolean) f182132a.apply(r6Var.o())).booleanValue()) {
            return b(context, r6Var);
        }
        throw new IllegalArgumentException("Path cannot be exported: " + r6Var);
    }

    public static Uri b(Context context, com.tencent.mm.vfs.r6 r6Var) {
        if (v9.f182561c && !c(r6Var.o())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("WorkProfiles", g7.c(context));
            linkedHashMap.put("DATA_ROOT", vj0.b.e());
            zn.a.a(CodecError.CONFIG_SURFACE_NULL, "UriFile", new Throwable(), linkedHashMap, "shareUnExportablePath", r6Var.o());
        }
        return com.tencent.mm.vfs.w6.j(r6Var, context.getPackageName() + ".external.fileprovider");
    }

    public static boolean c(String str) {
        if (((Boolean) f182132a.apply(str)).booleanValue()) {
            return true;
        }
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        String str2 = "/data/data/" + a3.f181961b + "/";
        if (!str.startsWith(str2)) {
            return false;
        }
        return ((Boolean) f182132a.apply(str.replace(str2, vj0.b.Y()))).booleanValue();
    }

    public static void d(Context context, Intent intent, Uri uri, String str, boolean z16) {
        String scheme = uri.getScheme();
        if (scheme == null || scheme.isEmpty() || scheme.equals("file") || scheme.equals("wcf")) {
            e(context, intent, new com.tencent.mm.vfs.r6(uri.getPath()), str, z16);
            return;
        }
        intent.setDataAndType(uri, str);
        intent.addFlags(1);
        if (z16) {
            intent.addFlags(2);
        }
    }

    public static void e(Context context, Intent intent, com.tencent.mm.vfs.r6 r6Var, String str, boolean z16) {
        Uri uriB = b(context, r6Var);
        String str2 = z.f182616a;
        intent.setDataAndType(uriB, str).addFlags(z16 ? 3 : 1);
    }
}
