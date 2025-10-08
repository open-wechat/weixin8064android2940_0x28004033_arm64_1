package com.tencent.mm.pluginsdk.ui.chat;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;

/* loaded from: classes7.dex */
public class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f180329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a8 f180330e;

    public x7(a8 a8Var, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f180330e = a8Var;
        this.f180329d = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        boolean z16;
        Bitmap bitmapO;
        a8 a8Var = this.f180330e;
        synchronized (a8Var) {
            s7 s7VarB = a8Var.b();
            a8Var.f179873c = s7VarB;
            if (s7VarB == null) {
                str = null;
            } else {
                str = s7VarB.f180220b;
            }
        }
        if (str == null) {
            z16 = false;
        } else {
            int iA = (int) a8Var.a(4);
            int iA2 = (int) a8Var.a(70);
            int iA3 = (int) a8Var.a(120);
            z16 = true;
            try {
                ContentResolver contentResolver = a8Var.f179871a.getContentResolver();
                long j16 = a8Var.f179873c.f180219a;
                je0.a aVar = new je0.a();
                aVar.c(null);
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(1);
                aVar.c(Long.valueOf(j16));
                aVar.c(contentResolver);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/pluginsdk/ui/chat/RecentImageBubble", "check", "()Z", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ContentResolver contentResolver2 = (ContentResolver) aVar.a(0);
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(1)).longValue();
                je0.a aVarA = je0.c.a();
                Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver2, jLongValue, ((Integer) aVarA.a(2)).intValue(), (BitmapFactory.Options) aVarA.a(3));
                ie0.a.e(obj, thumbnail, "com/tencent/mm/pluginsdk/ui/chat/RecentImageBubble", "check", "()Z", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                bitmapO = com.tencent.mm.sdk.platformtools.x.N(thumbnail, iA3, iA2, true, true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecentImageBubble", e16, null, new Object[0]);
                bitmapO = null;
            }
            if (bitmapO == null) {
                com.tencent.mm.sdk.platformtools.l.a(str);
                bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, iA3, iA2, true);
            }
            if (bitmapO != null) {
                a8Var.f179877g = com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.x.s0(bitmapO, 0), true, iA);
                a8Var.f179874d.edit().putString("chattingui_recent_shown_image_path", a8Var.f179873c.f180220b).commit();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentImageBubble", "image hits hole.", null);
                z16 = false;
            }
        }
        if (z16) {
            this.f180329d.sendEmptyMessage(0);
        }
    }

    public String toString() {
        return super.toString() + "|checkIfShow";
    }
}
