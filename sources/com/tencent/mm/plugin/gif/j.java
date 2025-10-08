package com.tencent.mm.plugin.gif;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.IGIFJNIService;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r3;

/* loaded from: classes14.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f133669d;

    public j(k kVar) {
        this.f133669d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f133669d.f133673f == 0) {
            return;
        }
        if (this.f133669d.f133672e) {
            m2.j("MicroMsg.GIF.MMGIFDrawable", "This gif had been recycle.", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.f133669d;
        if (kVar.f133684t + 1 > kVar.f133683s - 1) {
            kVar.f133684t = -1;
        }
        kVar.f133684t++;
        IGIFJNIService iGIFJNIService = (IGIFJNIService) n0.c(IGIFJNIService.class);
        long j16 = this.f133669d.f133673f;
        k kVar2 = this.f133669d;
        boolean zDrawFramePixels = iGIFJNIService.drawFramePixels(j16, kVar2.f133680p, kVar2.f133674g);
        k kVar3 = this.f133669d;
        boolean z16 = !kVar3.f133682r;
        kVar3.f133682r = true;
        if (zDrawFramePixels) {
            kVar3.E++;
            ((IGIFJNIService) n0.c(IGIFJNIService.class)).reset(this.f133669d.f133673f);
        }
        this.f133669d.f133686v = System.currentTimeMillis() - jCurrentTimeMillis;
        k kVar4 = this.f133669d;
        long j17 = kVar4.f133687w;
        if (j17 != 0) {
            long j18 = (j17 - kVar4.f133686v) - kVar4.f133690z;
            kVar4.f133688x = j18;
            if (j18 < 0) {
                int i16 = kVar4.f133674g[5];
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.idkeyStat(401L, 0L, 1L, false);
                fVar.idkeyStat(401L, 1L, Math.abs(this.f133669d.f133688x), false);
                if (this.f133669d.f133688x < -100) {
                    WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcGifEnable() || WXHardCoderJNI.getInstance().getHcGifFrameEnable(), this.f133669d.G);
                    this.f133669d.G = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcGifFrameEnable(), WXHardCoderJNI.getInstance().getHcGifFrameDelay(), WXHardCoderJNI.getInstance().getHcGifFrameCPU(), WXHardCoderJNI.getInstance().getHcGifFrameIO(), WXHardCoderJNI.getInstance().getHcGifFrameThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcGifFrameTimeout(), 602, WXHardCoderJNI.getInstance().getHcGifFrameAction(), "MicroMsg.GIF.MMGIFDrawable");
                }
            }
        }
        if (z16) {
            k kVar5 = this.f133669d;
            Runnable runnable = kVar5.L;
            kVar5.A = SystemClock.uptimeMillis();
            if (Looper.getMainLooper() == Looper.myLooper()) {
                ((f) runnable).run();
            } else {
                r3 r3Var = kVar5.H;
                if (r3Var != null) {
                    r3Var.d(runnable);
                }
            }
        } else {
            k kVar6 = this.f133669d;
            Runnable runnable2 = kVar6.L;
            long j19 = kVar6.f133688x;
            kVar6.g(runnable2, j19 > 0 ? j19 : 0L);
        }
        k kVar7 = this.f133669d;
        if (kVar7.f133674g[2] == 1) {
            kVar7.f133687w = 5000L;
        } else {
            kVar7.f133687w = r2[4];
        }
    }
}
