package vk4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f384099a = new z();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f384100b = new HashMap();

    public final Bitmap a(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = f384100b;
        WeakReference weakReference = (WeakReference) map.get(str);
        if ((weakReference != null ? (Bitmap) weakReference.get() : null) != null) {
            Object obj = weakReference.get();
            kotlin.jvm.internal.o.d(obj);
            if (!((Bitmap) obj).isRecycled()) {
                return (Bitmap) weakReference.get();
            }
        }
        Bitmap bitmapF = w6.k(str) ? com.tencent.mm.sdk.platformtools.x.F(str, null) : null;
        if (bitmapF != null) {
            map.put(str, new WeakReference(bitmapF));
            return bitmapF;
        }
        try {
            bitmapF = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
            map.put(str, new WeakReference(bitmapF));
            return bitmapF;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewBitmapUtil", e16, "", new Object[0]);
            return bitmapF;
        }
    }
}
