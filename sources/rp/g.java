package rp;

import android.graphics.Bitmap;
import com.tencent.mm.jni.emojihelper.WxamDecoderJni;
import eo.d0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class g implements d {

    /* renamed from: a, reason: collision with root package name */
    public final WxamDecoderJni f347661a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f347662b;

    public g(byte[] bytes, String cacheKeyString, boolean z16) {
        o.g(bytes, "bytes");
        o.g(cacheKeyString, "cacheKeyString");
        d0.n("voipComm");
        d0.n("voipChannel");
        d0.n("voipCodec");
        d0.n("emojihelper");
        WxamDecoderJni wxamDecoderJni = new WxamDecoderJni();
        this.f347661a = wxamDecoderJni;
        if (o.b(cacheKeyString, "")) {
            wxamDecoderJni.a(bytes, bytes.length);
        } else {
            wxamDecoderJni.b(bytes, bytes.length, cacheKeyString, z16);
        }
        int iE = e();
        int iB = b();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iB));
        arrayList.add(Integer.valueOf(iE));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/MMWXAMDecoder", "<init>", "([BLjava/lang/String;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/decode/MMWXAMDecoder", "<init>", "([BLjava/lang/String;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f347662b = bitmapCreateBitmap;
    }

    @Override // rp.d
    public int a() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            return wxamDecoderJni.f();
        }
        return 0;
    }

    @Override // rp.d
    public int b() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            return wxamDecoderJni.g();
        }
        return 0;
    }

    @Override // rp.d
    public void c() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            wxamDecoderJni.c();
        }
        Integer numValueOf = wxamDecoderJni != null ? Integer.valueOf(wxamDecoderJni.d(this.f347662b)) : null;
        if (numValueOf != null) {
            numValueOf.intValue();
        }
    }

    @Override // rp.d
    public int d() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            return wxamDecoderJni.e();
        }
        return 0;
    }

    @Override // rp.d
    public void destroy() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            wxamDecoderJni.i();
        }
    }

    @Override // rp.d
    public int e() {
        WxamDecoderJni wxamDecoderJni = this.f347661a;
        if (wxamDecoderJni != null) {
            return wxamDecoderJni.h();
        }
        return 0;
    }

    @Override // rp.d
    public Bitmap getFrame() {
        return this.f347662b;
    }

    @Override // rp.d
    public void seekTo(long j16) {
    }
}
