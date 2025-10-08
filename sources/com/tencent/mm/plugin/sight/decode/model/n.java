package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.memory.t;
import com.tencent.mm.memory.u;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gb0.i1;
import hb0.k0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f152682d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f152683e;

    public n(s sVar, b bVar) {
        this.f152683e = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f152683e.g();
        s sVar = this.f152683e;
        ISightJNIService iSightJNIService = (ISightJNIService) n0.c(ISightJNIService.class);
        s sVar2 = this.f152683e;
        boolean z16 = false;
        sVar.f152697e = iSightJNIService.openFileVFS(sVar2.f152695c, 1 == sVar2.f152694b ? 0 : 1, 1, false);
        s sVar3 = this.f152683e;
        m2.j("MicroMsg.SightPlayController", "SightVideoJNI.openFile mVideoPath:%s mVideoId:%s", sVar3.f152695c, Integer.valueOf(sVar3.f152697e));
        s sVar4 = this.f152683e;
        ((ConcurrentLinkedQueue) sVar4.f152698f).offer(Integer.valueOf(sVar4.f152697e));
        if (this.f152683e.f152697e < 0) {
            m2.s("MicroMsg.SightPlayController", "#0x%x-#0x%x error video id %d, path %s", Integer.valueOf(hashCode()), Integer.valueOf(this.f152683e.hashCode()), Integer.valueOf(this.f152683e.f152697e), this.f152683e.f152695c);
            this.f152683e.d(null);
            if (this.f152683e.F != null) {
                this.f152683e.F.a(this.f152683e, -1);
                return;
            }
            return;
        }
        int iMax = Math.max(1, ((ISightJNIService) n0.c(ISightJNIService.class)).getVideoWidth(this.f152683e.f152697e));
        int iMax2 = Math.max(1, ((ISightJNIService) n0.c(ISightJNIService.class)).getVideoHeight(this.f152683e.f152697e));
        s sVar5 = this.f152683e;
        if (sVar5.f152694b == 0) {
            if (sVar5.f152715w) {
                if (iMax * iMax2 > 2073600 || iMax <= 0 || iMax2 <= 0) {
                    m2.e("MicroMsg.SightPlayController", "get error info for ad,  videoWidth %d height  %d", Integer.valueOf(iMax), Integer.valueOf(iMax2));
                    return;
                }
            } else if (iMax * iMax2 >= 1048576 || iMax <= 0 || iMax2 <= 0) {
                m2.e("MicroMsg.SightPlayController", "get error info videoWidth %d height  %d", Integer.valueOf(iMax), Integer.valueOf(iMax2));
                return;
            }
            sVar5.hashCode();
            Bitmap bitmap = sVar5.f152700h;
            if (bitmap == null) {
                sVar5.f152700h = u.f64973d.m(new t(iMax, iMax2));
                m2.m("MicroMsg.SightPlayController", "checkBmp, create new one, videoPath: %s", sVar5.f152695c);
            } else if (bitmap.getWidth() != iMax || sVar5.f152700h.getHeight() != iMax2) {
                m2.s("MicroMsg.SightPlayController", "reset bmp, old value " + sVar5.f152700h.getWidth() + "*" + sVar5.f152700h.getHeight(), null);
                if (eo.h.c(19) && sVar5.f152700h.getAllocationByteCount() >= iMax2 * iMax * 4) {
                    try {
                        m2.s("MicroMsg.SightPlayController", "reset bmp, try directly reconfigure", null);
                        sVar5.f152700h.reconfigure(iMax, iMax2, Bitmap.Config.ARGB_8888);
                        z16 = true;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.SightPlayController", "reconfigure failed: %s" + e16.getMessage(), null);
                    }
                }
                if (!z16) {
                    u uVar = u.f64973d;
                    uVar.n(sVar5.f152700h);
                    sVar5.f152700h = uVar.m(new t(iMax, iMax2));
                }
                m2.m("MicroMsg.SightPlayController", "checkBmp, the origin bmp size not match, create new one, videoPath: %s", sVar5.f152695c);
            }
        }
        s sVar6 = this.f152683e;
        sVar6.getClass();
        sVar6.f152699g = 1000 / Math.max(1, (int) ((ISightJNIService) n0.c(ISightJNIService.class)).getVideoRate(sVar6.f152697e));
        sVar6.hashCode();
        float f16 = iMax;
        float f17 = iMax2;
        if (Float.compare(f16 / f17, 5.0f) > 0 || Float.compare(f17 / f16, 5.0f) > 0) {
            m2.s("MicroMsg.SightPlayController", "ERROR Video size %d, %d", Integer.valueOf(iMax), Integer.valueOf(iMax2));
            if (!x8.K0(this.f152683e.f152695c)) {
                ((ConcurrentHashMap) s.H).put(this.f152683e.f152695c, 2);
            }
            s sVar7 = this.f152683e;
            sVar7.f152703k = 0L;
            sVar7.e(sVar7.f152698f);
            s sVar8 = this.f152683e;
            sVar8.f152697e = -1;
            sVar8.f152695c = "";
            sVar8.f152696d = "ERROR#PATH";
            sVar8.getClass();
            this.f152682d = true;
            if (this.f152683e.F != null) {
                this.f152683e.F.a(this.f152683e, -1);
                return;
            }
            return;
        }
        oq3.g gVar = (oq3.g) this.f152683e;
        SightPlayImageView sightPlayImageView = (SightPlayImageView) gVar.I.get();
        if (sightPlayImageView == null) {
            m2.e("MicroMsg.SightPlayImageView", "onGetVideoSizeEnd, imageView is null, do clear", null);
            gVar.c();
        } else if (!sightPlayImageView.P) {
            sightPlayImageView.f152737J = iMax;
            sightPlayImageView.K = iMax2;
            r3 r3Var = sightPlayImageView.L;
            if (r3Var != null) {
                r3Var.R4(iMax, iMax2);
            }
            if (sightPlayImageView.H > 0) {
                ViewGroup.LayoutParams layoutParams = sightPlayImageView.getLayoutParams();
                int i16 = layoutParams.width;
                int i17 = sightPlayImageView.H;
                if (i16 != i17 || layoutParams.height != (i17 * iMax2) / iMax) {
                    layoutParams.width = i17;
                    layoutParams.height = (i17 * iMax2) / iMax;
                    x3.h(new oq3.f(gVar, sightPlayImageView, layoutParams));
                    sightPlayImageView.postInvalidate();
                }
                m2.j("MicroMsg.SightPlayImageView", "onGetVideoSize::params width %d height %d", Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height));
            }
            m2.j("MicroMsg.SightPlayImageView", "onGetVideoSize::DrawWidth %d, video size %d*%d", Integer.valueOf(sightPlayImageView.H), Integer.valueOf(iMax), Integer.valueOf(iMax2));
        }
        s sVar9 = this.f152683e;
        if (1 == sVar9.f152694b) {
            sVar9.f152707o = new h(sVar9, null);
            this.f152683e.f152709q = null;
            if (!this.f152682d) {
                k0 k0Var = (k0) n0.c(k0.class);
                h hVar = this.f152683e.f152707o;
                ((i1) k0Var).getClass();
                aw0.m2.Fa(hVar, 0L);
            }
        } else {
            sVar9.f152707o = new h(sVar9, null);
            s sVar10 = this.f152683e;
            sVar10.f152709q = new i(sVar10);
            this.f152683e.f152707o.f152676e = this.f152683e.f152709q;
            this.f152683e.f152709q.f152679e = this.f152683e.f152707o;
            if (!this.f152682d) {
                k0 k0Var2 = (k0) n0.c(k0.class);
                h hVar2 = this.f152683e.f152707o;
                ((i1) k0Var2).getClass();
                aw0.m2.Fa(hVar2, 0L);
            }
        }
        if (this.f152682d) {
            m2.e("MicroMsg.SightPlayController", "#0x%x-#0x%x open file end, match stop %B", Integer.valueOf(this.f152683e.hashCode()), Integer.valueOf(hashCode()), Boolean.valueOf(this.f152682d));
        }
    }
}
