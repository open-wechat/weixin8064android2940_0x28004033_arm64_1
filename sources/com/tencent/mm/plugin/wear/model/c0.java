package com.tencent.mm.plugin.wear.model;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.ByteArrayOutputStream;
import nt0.n8;
import nt0.x1;
import p53.u0;

/* loaded from: classes7.dex */
public abstract class c0 {
    public static byte[] a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static String b(String str) {
        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
        if (!d3.E4(str)) {
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            return x1.a(d3VarN, str);
        }
        String string = a3.f181960a.getString(R.string.b5v);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strA = x1.a(d3VarN, str);
        return (d3VarN.h1().equals(strA) || x8.K0(strA)) ? string : strA;
    }

    public static final Bitmap c(String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).getClass();
        Bitmap bitmapLoadBitmap = com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(str);
        if (bitmapLoadBitmap != null) {
            return bitmapLoadBitmap;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        String strF = b1.da().f(str, false, false);
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).getClass();
        return com.tencent.mm.modelavatar.y.e(strF, str, false);
    }

    public static byte[] d(String str) {
        return w6.O(new r6(new r6(vj0.b.Y(), ShareConstants.SO_PATH), ShareConstants.SO_PATH + str + ".so").o(), 0, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.bw6 e(com.tencent.mm.storage.i8 r12) {
        /*
            Method dump skipped, instructions count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wear.model.c0.e(com.tencent.mm.storage.i8):wq4.bw6");
    }
}
