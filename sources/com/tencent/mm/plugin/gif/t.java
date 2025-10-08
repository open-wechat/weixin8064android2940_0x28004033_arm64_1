package com.tencent.mm.plugin.gif;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.IWXGFJNIService;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f133722d;

    public t(u uVar) {
        this.f133722d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f133722d.f133727g) {
            u uVar = this.f133722d;
            if (uVar.G) {
                return;
            }
            if (uVar.f133725e) {
                m2.j("MicroMsg.GIF.MMWXGFDrawable", "Cpan This WXGF had been recycle.", null);
                return;
            }
            if (uVar.f133726f == 0) {
                m2.j("MicroMsg.GIF.MMWXGFDrawable", "Cpan This WXGF JNIHandle is null.", null);
                ql3.f.INSTANCE.idkeyStat(401L, 18L, 1L, false);
                return;
            }
            boolean z16 = true;
            this.f133722d.G = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            u uVar2 = this.f133722d;
            int i16 = uVar2.f133737t + 1;
            Bitmap[] bitmapArr = uVar2.f133735r;
            int length = i16 % bitmapArr.length;
            Bitmap bitmapCreateBitmap = bitmapArr[length];
            if (bitmapCreateBitmap == null) {
                int i17 = uVar2.f133739v;
                int i18 = uVar2.f133740w;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                arrayList.add(Integer.valueOf(i17));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/gif/MMWXGFDrawable$4", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/gif/MMWXGFDrawable$4", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                this.f133722d.f133735r[length] = bitmapCreateBitmap;
            }
            int iNativeDecodeBufferFrame = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeDecodeBufferFrame(this.f133722d.f133726f, null, 0, bitmapCreateBitmap, this.f133722d.f133729i);
            if (iNativeDecodeBufferFrame == -904) {
                m2.j("MicroMsg.GIF.MMWXGFDrawable", "nativeDecodeBufferFrame failed. func is null.", null);
                ql3.f.INSTANCE.idkeyStat(401L, 8L, 1L, false);
                return;
            }
            if (iNativeDecodeBufferFrame == -909) {
                m2.j("MicroMsg.GIF.MMWXGFDrawable", "nativeDecodeBufferFrame failed. frame is null.", null);
                ql3.f.INSTANCE.idkeyStat(401L, 11L, 1L, false);
            } else if (iNativeDecodeBufferFrame == -1) {
                m2.j("MicroMsg.GIF.MMWXGFDrawable", "nativeDecodeBufferFrame failed.", null);
                return;
            }
            u uVar3 = this.f133722d;
            int i19 = uVar3.f133742y + 1;
            uVar3.f133742y = i19;
            if (i19 >= uVar3.f133738u - 1 || iNativeDecodeBufferFrame == 1) {
                uVar3.f133742y = -1;
                int iNativeRewindBuffer = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).nativeRewindBuffer(this.f133722d.f133726f);
                if (iNativeRewindBuffer != 0) {
                    if (iNativeRewindBuffer == -905) {
                        ql3.f.INSTANCE.idkeyStat(711L, 9L, 1L, false);
                    }
                    m2.s("MicroMsg.GIF.MMWXGFDrawable", "Cpan Rewind buffer failed.", null);
                    return;
                }
            }
            this.f133722d.A = System.currentTimeMillis() - jCurrentTimeMillis;
            u uVar4 = this.f133722d;
            long j16 = uVar4.B;
            if (j16 != 0) {
                long j17 = (j16 - uVar4.A) - uVar4.E;
                uVar4.C = j17;
                if (j17 < 0) {
                    int i26 = uVar4.f133742y;
                    if (j17 < -100) {
                        ql3.f fVar = ql3.f.INSTANCE;
                        fVar.idkeyStat(401L, 16L, 1L, false);
                        fVar.idkeyStat(401L, 17L, Math.abs(this.f133722d.C), false);
                        WXHardCoderJNI wXHardCoderJNI = WXHardCoderJNI.getInstance();
                        if (!WXHardCoderJNI.getInstance().getHcGifEnable() && !WXHardCoderJNI.getInstance().getHcGifFrameEnable()) {
                            z16 = false;
                        }
                        wXHardCoderJNI.stopPerformance(z16, this.f133722d.f133723J);
                        this.f133722d.f133723J = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifFrameEnable(), WXHardCoderJNI.getInstance().getHcGifFrameDelay(), WXHardCoderJNI.getInstance().getHcGifFrameCPU(), WXHardCoderJNI.getInstance().getHcGifFrameIO(), WXHardCoderJNI.getInstance().getHcGifFrameThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifFrameTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifFrameAction(), "MicroMsg.GIF.MMWXGFDrawable");
                    }
                }
            }
            u uVar5 = this.f133722d;
            if (uVar5.H) {
                uVar5.H = false;
                Runnable runnable = uVar5.L;
                uVar5.F = SystemClock.uptimeMillis();
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    ((q) runnable).run();
                } else {
                    r3 r3Var = uVar5.I;
                    if (r3Var != null) {
                        r3Var.d(runnable);
                    }
                }
            } else {
                Runnable runnable2 = uVar5.L;
                long j18 = uVar5.C;
                uVar5.f(runnable2, j18 > 0 ? j18 : 0L);
            }
            u uVar6 = this.f133722d;
            int i27 = uVar6.f133729i[0];
            if (i27 <= 0) {
                i27 = 100;
            }
            uVar6.B = i27;
            uVar6.G = false;
        }
    }
}
