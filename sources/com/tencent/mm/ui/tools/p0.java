package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.format.DateFormat;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class p0 {
    public static void a(Activity activity, Intent intent, Intent intent2, String str, int i16, o0 o0Var) {
        if (intent == null || intent.getData() == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(intent == null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AsyncObtainImage", "param error, %b", objArr);
            return;
        }
        if (intent.getData().toString().startsWith("content://com.google.android.gallery3d")) {
            new m0(intent, activity, str, o0Var, intent2, i16).execute(0);
            return;
        }
        String strB = b(activity, intent, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncObtainImage", "resolvePhotoFromIntent, filePath:%s", strB);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            return;
        }
        if (o0Var != null) {
            intent2.putExtra("CropImage_OutputPath", o0Var.a(strB));
        }
        intent2.putExtra("CropImage_ImgPath", strB);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/ui/tools/AsyncObtainImage", "asyncResolvePhoto", "(Landroid/app/Activity;Landroid/content/Intent;Landroid/content/Intent;Ljava/lang/String;ILcom/tencent/mm/ui/tools/AsyncObtainImage$IOnGenOutputPath;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r13, android.content.Intent r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.p0.b(android.content.Context, android.content.Intent, java.lang.String):java.lang.String");
    }

    public static String c(String str, Bitmap bitmap) {
        try {
            String str2 = str + (rj.k.g(DateFormat.format("yyyy-MM-dd-HH-mm-ss", System.currentTimeMillis()).toString().getBytes()) + ResourcesUtils.JPG);
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str2);
            if (!r6Var.m()) {
                r6Var.k();
            }
            com.tencent.mm.sdk.platformtools.x.k0(r6Var.o(), new n0(bitmap));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncObtainImage", "photo image from data, path:".concat(str2), null);
            return str2;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncObtainImage", e16, "saveBmp Error.", new Object[0]);
            return null;
        }
    }
}
