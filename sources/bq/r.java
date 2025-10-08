package bq;

import android.graphics.Bitmap;
import com.tencent.mm.jni.emojihelper.EmojiRgbaCacheManagerJni;
import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;

/* loaded from: classes10.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiRgbaCacheManagerJni f17334a;

    /* renamed from: b, reason: collision with root package name */
    public final rj.j f17335b = new mn0.h(200, r.class);

    /* renamed from: c, reason: collision with root package name */
    public final rj.j f17336c = new mn0.h(150, r.class);

    public r(kotlin.jvm.internal.i iVar) {
        d0.o("voipComm");
        d0.o("voipChannel");
        d0.o("voipCodec");
        d0.o("emojihelper");
        this.f17334a = if0.b.f269739a;
    }

    public final boolean a(boolean z16) {
        EmojiRgbaCacheManagerJni emojiRgbaCacheManagerJni = this.f17334a;
        if (emojiRgbaCacheManagerJni == null) {
            m2.j("MicroMsg.EmojiRgbaCacheManager", "clearCache, cacheManager null", null);
        }
        if (z16) {
            this.f17336c.clear();
        } else {
            this.f17335b.clear();
        }
        if (emojiRgbaCacheManagerJni != null) {
            return emojiRgbaCacheManagerJni.a(z16);
        }
        return false;
    }

    public final int b(boolean z16) {
        EmojiRgbaCacheManagerJni emojiRgbaCacheManagerJni = this.f17334a;
        if (emojiRgbaCacheManagerJni == null) {
            m2.j("MicroMsg.EmojiRgbaCacheManager", "getEmojiRgbaCacheCurrentSize, cacheManager null", null);
            return -1;
        }
        if (emojiRgbaCacheManagerJni != null) {
            return emojiRgbaCacheManagerJni.b(z16);
        }
        return -1;
    }

    public final Bitmap c(String str) {
        if (str != null && !kotlin.jvm.internal.o.b(str, "")) {
            return (Bitmap) this.f17336c.get(str);
        }
        m2.j("MicroMsg.EmojiRgbaCacheManager", "getQQNewEmojiCacheBitmap failed, cacheKey error", null);
        return null;
    }

    public final Bitmap d(String str) {
        if (str != null && !kotlin.jvm.internal.o.b(str, "")) {
            return (Bitmap) this.f17335b.get(str);
        }
        m2.j("MicroMsg.EmojiRgbaCacheManager", "getSystemEmojiCacheBitmap failed, cacheKey error", null);
        return null;
    }

    public final void e(String str, boolean z16, Bitmap bitmap) {
        if (bitmap == null || str == null) {
            m2.j("MicroMsg.EmojiRgbaCacheManager", "putEmojiRgbaCacheFrame failed, bitmap null", null);
        } else if (z16) {
            this.f17336c.put(str, bitmap);
        } else {
            this.f17335b.put(str, bitmap);
        }
    }
}
