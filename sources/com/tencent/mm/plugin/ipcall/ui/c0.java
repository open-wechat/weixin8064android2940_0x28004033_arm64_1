package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class c0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f134294d;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.u2 f134292b = new com.tencent.mm.sdk.platformtools.u2(50);

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f134293c = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public final m6 f134291a = new m6(5, "IPCallAddressAvatarLoader", 1, Looper.getMainLooper());

    public c0(Context context) {
        this.f134294d = context;
    }

    public static void a(c0 c0Var, ImageView imageView, String str, Bitmap bitmap) {
        if (bitmap == null) {
            c0Var.getClass();
        } else {
            c0Var.f134292b.put(str, new WeakReference(bitmap));
            c0Var.f134293c.post(new b0(c0Var, imageView, str, bitmap));
        }
    }

    public static String b(String str, String str2) {
        return str + "@" + str2 + "@contactId@username";
    }

    public void c(String str, ImageView imageView) {
        if (x8.K0(str) || imageView == null) {
            return;
        }
        String str2 = str + "@contactId";
        imageView.setTag(str2);
        if (e(str + "@contactId", imageView)) {
            return;
        }
        this.f134291a.a(new z(this, str, imageView, str2));
    }

    public void d(String str, String str2, ImageView imageView) {
        if (x8.K0(str) || x8.K0(str2) || imageView == null) {
            return;
        }
        String strB = b(str, str2);
        imageView.setTag(strB);
        if (e(b(str, str2), imageView)) {
            return;
        }
        this.f134291a.a(new x(this, str, strB, imageView, str2));
    }

    public final boolean e(String str, ImageView imageView) {
        Bitmap bitmap;
        WeakReference weakReference = (WeakReference) this.f134292b.get(str);
        if (weakReference == null || (bitmap = (Bitmap) weakReference.get()) == null || imageView.getTag() == null || !imageView.getTag().toString().equals(str)) {
            return false;
        }
        if (bitmap.isRecycled()) {
            return true;
        }
        imageView.setImageBitmap(bitmap);
        return true;
    }

    public void f(String str, ImageView imageView) {
        if (x8.K0(str) || imageView == null) {
            return;
        }
        String str2 = str + "@username";
        imageView.setTag(str2);
        if (e(str + "@username", imageView)) {
            return;
        }
        this.f134291a.a(new a0(this, str, imageView, str2));
    }
}
