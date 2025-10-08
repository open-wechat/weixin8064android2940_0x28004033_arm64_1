package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f164462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(Bitmap bitmap, TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164462d = bitmap;
        this.f164463e = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmapCopy;
        Bitmap bitmap = this.f164462d;
        if (bitmap != null) {
            h7 h7Var = TextStatusEditActivity.f163629p2;
            TextStatusEditActivity textStatusEditActivity = this.f164463e;
            textStatusEditActivity.h7().setImageBitmap(bitmap);
            textStatusEditActivity.h7().setVisibility(0);
            FrameLayout frameLayout = textStatusEditActivity.D;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            try {
                yw4.k kVar = new yw4.k(textStatusEditActivity);
                Bitmap.Config config = bitmap.getConfig();
                kotlin.jvm.internal.o.d(config);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Boolean.TRUE);
                arrayList.add(config);
                Collections.reverse(arrayList);
                ie0.a.d(bitmap, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/util/UIHelper", "blurBitmap", "(Landroid/graphics/Bitmap;Landroid/content/Context;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
                ie0.a.e(bitmap, bitmapCopy, "com/tencent/mm/plugin/textstatus/util/UIHelper", "blurBitmap", "(Landroid/graphics/Bitmap;Landroid/content/Context;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                if (bitmapCopy == null) {
                    bitmapCopy = null;
                } else {
                    kVar.b(bitmapCopy, 10.0f);
                    kVar.destroy();
                }
            } catch (Throwable unused) {
                bitmapCopy = bitmap;
            }
            TextStatusEditActivity.f163632s2 = bitmapCopy;
            textStatusEditActivity.f163677x1 = bitmap;
            textStatusEditActivity.H7();
        }
        return oh5.f0.f319900a;
    }
}
