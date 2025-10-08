package rp;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class h implements d {

    /* renamed from: a */
    public final String f347663a;

    /* renamed from: b */
    public long f347664b;

    /* renamed from: c */
    public final int[] f347665c;

    /* renamed from: d */
    public final int[] f347666d;

    /* renamed from: e */
    public int f347667e;

    /* renamed from: f */
    public int f347668f;

    /* renamed from: g */
    public final c f347669g;

    /* renamed from: h */
    public final Bitmap f347670h;

    public h(byte[] bytes) throws MMGIFException {
        o.g(bytes, "bytes");
        this.f347663a = "MicroMsg.GIF.MMWXGFDecoder";
        int[] iArr = new int[4];
        this.f347665c = iArr;
        this.f347666d = new int[4];
        this.f347667e = -1;
        long jNativeInitWxAMDecoder = MMWXGFJNI.nativeInitWxAMDecoder();
        this.f347664b = jNativeInitWxAMDecoder;
        if (jNativeInitWxAMDecoder == 0 || jNativeInitWxAMDecoder == -901) {
            m2.s("MicroMsg.GIF.MMWXGFDecoder", "Cpan init wxam decoder failed. gifHandle:%d", Long.valueOf(jNativeInitWxAMDecoder));
            if (this.f347664b == -901) {
                g0.INSTANCE.idkeyStat(711L, 5L, 1L, false);
            }
            g0.INSTANCE.idkeyStat(711L, 4L, 1L, false);
            throw new MMGIFException(201);
        }
        int iNativeDecodeBufferHeader = MMWXGFJNI.nativeDecodeBufferHeader(jNativeInitWxAMDecoder, bytes, bytes.length);
        if (iNativeDecodeBufferHeader != 0) {
            m2.s("MicroMsg.GIF.MMWXGFDecoder", "Cpan WXGF decode buffer header failed. result:%d", Integer.valueOf(iNativeDecodeBufferHeader));
            if (iNativeDecodeBufferHeader == -904) {
                g0.INSTANCE.idkeyStat(711L, 8L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(711L, 3L, 1L, false);
            }
            throw new MMGIFException(iNativeDecodeBufferHeader);
        }
        int iNativeGetOption = MMWXGFJNI.nativeGetOption(this.f347664b, bytes, bytes.length, iArr);
        if (iNativeGetOption != 0) {
            m2.s("MicroMsg.GIF.MMWXGFDecoder", "Cpan WXGF get option failed. result:%d", Integer.valueOf(iNativeGetOption));
            if (iNativeGetOption == -903) {
                g0.INSTANCE.idkeyStat(711L, 7L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(711L, 3L, 1L, false);
            }
            throw new MMGIFException(iNativeGetOption);
        }
        int i16 = iArr[1];
        int i17 = iArr[2];
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/MMWXGFDecoder", "<init>", "([B)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/decode/MMWXGFDecoder", "<init>", "([B)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f347670h = bitmapCreateBitmap;
        this.f347669g = new c(iArr[0]);
    }

    @Override // rp.d
    public int a() {
        if (this.f347665c[0] == 1) {
            return Integer.MAX_VALUE;
        }
        return this.f347668f;
    }

    @Override // rp.d
    public int b() {
        return this.f347665c[2];
    }

    @Override // rp.d
    public void c() {
        int iNativeDecodeBufferFrame = MMWXGFJNI.nativeDecodeBufferFrame(this.f347664b, null, 0, this.f347670h, this.f347666d);
        String str = this.f347663a;
        if (iNativeDecodeBufferFrame == -909) {
            m2.j(str, "nativeDecodeBufferFrame failed. frame is null.", null);
            g0.INSTANCE.idkeyStat(401L, 11L, 1L, false);
        } else if (iNativeDecodeBufferFrame == -904) {
            m2.j(str, "nativeDecodeBufferFrame failed. func is null.", null);
            g0.INSTANCE.idkeyStat(401L, 8L, 1L, false);
        } else if (iNativeDecodeBufferFrame == -1) {
            m2.j(str, "nativeDecodeBufferFrame failed.", null);
        }
        int i16 = this.f347667e + 1;
        this.f347667e = i16;
        int[] iArr = this.f347665c;
        if ((i16 >= iArr[0] - 1 || iNativeDecodeBufferFrame == 1) && MMWXGFJNI.nativeRewindBuffer(this.f347664b) == -905) {
            g0.INSTANCE.idkeyStat(711L, 9L, 1L, false);
            m2.s(str, "Cpan Rewind buffer failed.", null);
        }
        this.f347667e %= iArr[0];
        int i17 = this.f347666d[0];
        if (i17 <= 0) {
            i17 = 100;
        }
        this.f347668f = i17;
    }

    @Override // rp.d
    public int d() {
        return this.f347665c[0];
    }

    @Override // rp.d
    public void destroy() {
        long j16 = this.f347664b;
        this.f347664b = 0L;
        if (MMWXGFJNI.nativeUninit(j16) == -906) {
            g0.INSTANCE.idkeyStat(401L, 10L, 1L, false);
        }
    }

    @Override // rp.d
    public int e() {
        return this.f347665c[1];
    }

    @Override // rp.d
    public Bitmap getFrame() {
        return this.f347670h;
    }

    @Override // rp.d
    public void seekTo(long j16) {
        if (this.f347668f <= 0) {
            c();
        }
        int i16 = (int) j16;
        c cVar = this.f347669g;
        int iA = cVar.a(i16);
        int[] iArr = this.f347665c;
        int i17 = iArr[0];
        for (int i18 = 0; i18 < i17 && iA < 0; i18++) {
            c();
            cVar.b(this.f347667e, this.f347668f);
            iA = cVar.a(i16);
        }
        int i19 = iA - this.f347667e;
        int i26 = iArr[0];
        int i27 = (i19 + i26) % i26;
        a();
        int i28 = iArr[0];
        boolean z16 = cVar.f347651c;
        for (int i29 = 0; i29 < i27; i29++) {
            c();
        }
    }
}
