package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f175074a = new j();

    public final void a(y0 msgHandler, int i16, boolean z16, boolean z17, int i17, boolean z18) {
        int i18 = i17;
        kotlin.jvm.internal.o.g(msgHandler, "msgHandler");
        Intent type = z16 ? new Intent().setType("video/*") : new Intent().setType("image/*");
        kotlin.jvm.internal.o.d(type);
        if (Build.VERSION.SDK_INT >= 33) {
            type.setAction("android.provider.action.PICK_IMAGES");
            if (i18 > 1) {
                int pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                ConcurrentLinkedQueue concurrentLinkedQueue = wd5.f.f391265a;
                if (i18 < 1) {
                    i18 = 1;
                } else if (i18 > pickImagesMaxLimit) {
                    i18 = pickImagesMaxLimit;
                }
                type.putExtra("android.provider.extra.PICK_IMAGES_MAX", i18);
            }
            type.putExtra("android.intent.extra.LOCAL_ONLY", true);
        } else {
            type.setAction("android.intent.action.GET_CONTENT");
            type.addCategory("android.intent.category.OPENABLE");
            type.putExtra("android.intent.extra.ALLOW_MULTIPLE", i18 > 1);
        }
        Activity activityA = mt4.a.a(msgHandler.f175432d);
        d dVar = new d(z16, msgHandler, i16, z17);
        if (activityA instanceof MMActivity) {
            ((MMActivity) activityA).mmSetOnActivityResultCallback(dVar);
        } else {
            if (!(activityA instanceof MMFragmentActivity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.ChooseMediaFromSystemHelper", "chooseFromCamera activity(" + activityA + ") invalid", null);
                msgHandler.mmOnActivityResult(i16, 1, new Intent());
                return;
            }
            ((MMFragmentActivity) activityA).setMMOnFragmentActivityResult(new a(dVar));
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(219);
        arrayList.add(type);
        Collections.reverse(arrayList);
        ie0.a.k(activityA, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/ChooseMediaFromSystemHelper", "chooseFromAlbum", "(Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler;IZZIZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void b(y0 msgHandler, int i16, boolean z16, boolean z17, boolean z18) {
        com.tencent.mm.vfs.r6 r6VarC;
        Uri uriB;
        Intent intentAddFlags;
        kotlin.jvm.internal.o.g(msgHandler, "msgHandler");
        if (z16) {
            r6VarC = c("capture_video");
            uriB = com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6VarC);
            kotlin.jvm.internal.o.f(uriB, "getUriForFile(...)");
            intentAddFlags = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uriB).addFlags(2);
            kotlin.jvm.internal.o.d(intentAddFlags);
        } else {
            r6VarC = c("capture_image");
            uriB = com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6VarC);
            kotlin.jvm.internal.o.f(uriB, "getUriForFile(...)");
            intentAddFlags = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uriB).addFlags(2);
            kotlin.jvm.internal.o.d(intentAddFlags);
        }
        Intent intent = intentAddFlags;
        Activity activityA = mt4.a.a(msgHandler.f175432d);
        i iVar = new i(uriB, msgHandler, i16, r6VarC, z16, z18, z17);
        if (activityA instanceof MMActivity) {
            ((MMActivity) activityA).mmSetOnActivityResultCallback(iVar);
        } else {
            if (!(activityA instanceof MMFragmentActivity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.ChooseMediaFromSystemHelper", "chooseFromCamera activity(" + activityA + ") invalid", null);
                msgHandler.mmOnActivityResult(i16, 1, new Intent());
                return;
            }
            ((MMFragmentActivity) activityA).setMMOnFragmentActivityResult(new e(iVar));
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(219);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activityA, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/ChooseMediaFromSystemHelper", "chooseFromCamera", "(Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler;IZZZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final com.tencent.mm.vfs.r6 c(String str) throws IOException {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a("wcf://temp/wv_choose_media"));
        r6Var.H();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('_');
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(r6Var, sb6.toString());
        r6Var2.k();
        return r6Var2;
    }
}
