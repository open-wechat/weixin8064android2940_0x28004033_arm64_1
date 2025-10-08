package rp;

import android.graphics.Bitmap;
import android.os.Process;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.gif.MMGIFJNI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f347654a;

    /* renamed from: b, reason: collision with root package name */
    public long f347655b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f347656c;

    /* renamed from: d, reason: collision with root package name */
    public int f347657d;

    /* renamed from: e, reason: collision with root package name */
    public int f347658e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f347659f;

    /* renamed from: g, reason: collision with root package name */
    public final c f347660g;

    public f(byte[] bytes) {
        o.g(bytes, "bytes");
        int[] iArr = new int[6];
        this.f347656c = iArr;
        this.f347657d = -1;
        this.f347654a = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDecoder");
        this.f347655b = MMGIFJNI.openByByteArray(bytes, iArr);
        int i16 = iArr[0];
        if (i16 > 1024 || iArr[1] > 1024) {
            m2.s("MicroMsg.GIF.MMGIFDecoder", "emoji width or height over size. Width:%d Height:%d", Integer.valueOf(i16), Integer.valueOf(iArr[1]));
            g0.INSTANCE.idkeyStat(401L, 2L, 1L, false);
        }
        int i17 = iArr[0];
        int i18 = iArr[1];
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/MMGIFDecoder", "<init>", "([B)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/decode/MMGIFDecoder", "<init>", "([B)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f347659f = bitmapCreateBitmap;
        this.f347660g = new c(iArr[2]);
    }

    @Override // rp.d
    public int a() {
        int[] iArr = this.f347656c;
        if (iArr[2] == 1) {
            return Integer.MAX_VALUE;
        }
        return iArr[4];
    }

    @Override // rp.d
    public int b() {
        return this.f347656c[1];
    }

    @Override // rp.d
    public void c() {
        long j16 = this.f347655b;
        Bitmap bitmap = this.f347659f;
        int[] iArr = this.f347656c;
        MMGIFJNI.drawFrameBitmap(j16, bitmap, iArr);
        this.f347657d = iArr[5];
        this.f347658e = iArr[4];
    }

    @Override // rp.d
    public int d() {
        return this.f347656c[2];
    }

    @Override // rp.d
    public void destroy() {
        if (this.f347654a != 0) {
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcGifEnable() || WXHardCoderJNI.getInstance().getHcGifFrameEnable(), this.f347654a);
            this.f347654a = 0;
        }
        long j16 = this.f347655b;
        this.f347655b = 0L;
        MMGIFJNI.recycle(j16);
    }

    @Override // rp.d
    public int e() {
        return this.f347656c[0];
    }

    @Override // rp.d
    public Bitmap getFrame() {
        return this.f347659f;
    }

    @Override // rp.d
    public void seekTo(long j16) {
        if (this.f347658e <= 0) {
            c();
        }
        int i16 = (int) j16;
        c cVar = this.f347660g;
        int iA = cVar.a(i16);
        int[] iArr = this.f347656c;
        int i17 = iArr[2];
        for (int i18 = 0; i18 < i17 && iA < 0; i18++) {
            c();
            cVar.b(this.f347657d, this.f347658e);
            iA = cVar.a(i16);
        }
        int i19 = iA - this.f347657d;
        int i26 = iArr[2];
        int i27 = (i19 + i26) % i26;
        a();
        int i28 = iArr[2];
        boolean z16 = cVar.f347651c;
        for (int i29 = 0; i29 < i27; i29++) {
            c();
        }
    }

    public f(InputStream stream) {
        o.g(stream, "stream");
        int[] iArr = new int[6];
        this.f347656c = iArr;
        this.f347657d = -1;
        this.f347654a = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifEnable(), WXHardCoderJNI.getInstance().getHcGifDelay(), WXHardCoderJNI.getInstance().getHcGifCPU(), WXHardCoderJNI.getInstance().getHcGifIO(), WXHardCoderJNI.getInstance().getHcGifThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifAction(), "MicroMsg.GIF.MMGIFDecoder");
        this.f347655b = MMGIFJNI.openByInputStrem(stream, iArr);
        int i16 = iArr[0];
        if (i16 > 1024 || iArr[1] > 1024) {
            m2.s("MicroMsg.GIF.MMGIFDecoder", "emoji width or height over size. Width:%d Height:%d", Integer.valueOf(i16), Integer.valueOf(iArr[1]));
            g0.INSTANCE.idkeyStat(401L, 2L, 1L, false);
        }
        int i17 = iArr[0];
        int i18 = iArr[1];
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/MMGIFDecoder", "<init>", "(Ljava/io/InputStream;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/decode/MMGIFDecoder", "<init>", "(Ljava/io/InputStream;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f347659f = bitmapCreateBitmap;
        this.f347660g = new c(iArr[2]);
    }
}
