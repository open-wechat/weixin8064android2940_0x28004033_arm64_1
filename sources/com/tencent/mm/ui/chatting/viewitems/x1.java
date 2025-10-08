package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class x1 {
    public static boolean a(nx4.c cVar, Intent intent, com.tencent.mm.storage.i8 i8Var, String str, int i16, oq4.g gVar) {
        if (!i8Var.C2() && !com.tencent.mm.ui.chatting.component.w3.b(i8Var, str)) {
            cVar.X(intent, i16, gVar);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageUtil", "appmsg is expired or clean!!!", null);
        tw4.e1.s(cVar.g(), cVar.g().getString(R.string.cex), cVar.g().getString(R.string.yv), new v1());
        return true;
    }

    public static boolean b(com.tencent.mm.storage.i8 i8Var, String str) {
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        boolean z16 = true;
        String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8Var, str, true);
        if (!com.tencent.mm.vfs.w6.k(strP3)) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(strP3, options);
        int i16 = options.outWidth;
        if (options.outHeight * i16 > 1048576) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageUtil", "Bitmap to big:%d/%d", Integer.valueOf(i16), Integer.valueOf(options.outHeight));
        } else {
            z16 = false;
        }
        if (bitmapF != null) {
            bitmapF.recycle();
        }
        return z16;
    }

    public static void c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        d(cVar, i8Var, str, -1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(nx4.c r24, com.tencent.mm.storage.i8 r25, java.lang.String r26, int r27, oq4.g r28) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.x1.d(nx4.c, com.tencent.mm.storage.i8, java.lang.String, int, oq4.g):void");
    }
}
