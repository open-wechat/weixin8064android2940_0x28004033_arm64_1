package com.tencent.mm.plugin.vlog.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.codec.DefaultMediaFactory;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class h1 implements k0 {

    /* renamed from: a */
    public final l65.w f165524a;

    /* renamed from: b */
    public EffectManager f165525b;

    /* renamed from: c */
    public final ArrayList f165526c;

    /* renamed from: d */
    public final Rect f165527d;

    /* renamed from: e */
    public long f165528e;

    /* renamed from: f */
    public boolean f165529f;

    /* renamed from: g */
    public boolean f165530g;

    /* renamed from: h */
    public String f165531h;

    /* renamed from: i */
    public volatile boolean f165532i;

    /* renamed from: j */
    public int f165533j;

    /* renamed from: k */
    public final int f165534k;

    /* renamed from: l */
    public int f165535l;

    /* renamed from: m */
    public int f165536m;

    /* renamed from: n */
    public Bitmap f165537n;

    public h1(List trackList) {
        kotlin.jvm.internal.o.g(trackList, "trackList");
        l65.w wVar = new l65.w();
        this.f165524a = wVar;
        ArrayList arrayList = new ArrayList();
        this.f165526c = arrayList;
        this.f165527d = new Rect();
        this.f165529f = true;
        this.f165531h = "";
        this.f165533j = 30;
        this.f165534k = -1;
        this.f165535l = 44100;
        this.f165536m = 1;
        arrayList.clear();
        arrayList.addAll(trackList);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((i1) it.next()).f165556l);
        }
        ArrayList arrayList3 = wVar.f296265l;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multivideo_edit_preview_high_fps_enable, 1) == 1) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = this.f165526c.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next = it5.next();
                if ((((i1) next).f165546b == 2 ? 1 : 0) != 0) {
                    arrayList4.add(next);
                }
            }
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList4, 10));
            Iterator it6 = arrayList4.iterator();
            while (it6.hasNext()) {
                e80.x0 x0VarC = MultiMediaVideoChecker.f147146a.c(((i1) it6.next()).f165545a, true);
                arrayList5.add(Integer.valueOf(x0VarC != null ? (int) x0VarC.f219712c : 0));
            }
            Integer num = (Integer) ph5.n0.k0(arrayList5);
            int iIntValue = num != null ? num.intValue() : 0;
            m2.j("MicroMsg.VLogComposition", "selectMaxFpsFromTrackList maxFps:" + iIntValue, null);
            this.f165534k = iIntValue;
        }
        this.f165524a.e(this.f165529f);
    }

    public final void a(String musicPath, boolean z16) throws Throwable {
        kotlin.jvm.internal.o.g(musicPath, "musicPath");
        this.f165530g = !x8.K0(musicPath);
        this.f165531h = musicPath;
        String strI = w6.i(musicPath, false);
        if (strI == null) {
            strI = "";
        }
        e80.x0 x0VarA = MultiMediaVideoChecker.f147146a.a(strI);
        long j16 = x0VarA != null ? x0VarA.f219713d : 0L;
        l65.w wVar = this.f165524a;
        if (!z16 || j16 == 0) {
            l65.j jVar = new l65.j(strI, 3);
            jVar.c(j());
            jVar.b(wVar.k() - 0);
            jVar.e(0L);
            jVar.d(jVar.f296190e);
            wVar.f296265l.add(jVar);
        } else {
            long j17 = j();
            while (j17 <= h()) {
                l65.j jVar2 = new l65.j(strI, 3);
                jVar2.c(j17);
                jVar2.b(jVar2.f296195j + j17);
                wVar.getClass();
                wVar.f296265l.add(jVar2);
                j17 += jVar2.f296195j;
            }
        }
        m2.j("MicroMsg.VLogComposition", "addCompositionMusic musicPath:" + musicPath + ", fillUp:" + z16, null);
    }

    public final void b(int i16, int i17, Integer num) {
        ((ib0.o) ((jb0.w) bv4.n0.c(jb0.w.class))).aa(this.f165524a, i16, i17, num);
    }

    public final void c(l65.r config, Integer num) {
        kotlin.jvm.internal.o.g(config, "config");
        ib0.o oVar = (ib0.o) ((jb0.w) bv4.n0.c(jb0.w.class));
        oVar.getClass();
        int i16 = config.f296237o;
        int i17 = config.f296238p;
        l65.w wVar = this.f165524a;
        oVar.aa(wVar, i16, i17, num);
        if (!eo.h.c(24) || wVar.f296267n == null) {
            return;
        }
        config.f296237o = 1;
        config.f296238p = 3;
    }

    public void d(boolean z16) {
        m2.j("MicroMsg.VLogComposition", "enableVideoSound:" + z16, null);
        this.f165529f = z16;
        this.f165524a.e(z16);
    }

    public final l65.w e() {
        int i16;
        int i17;
        Iterator it = this.f165526c.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            l65.j jVar = i1Var.f165556l;
            i1Var.f165549e.d(jVar.f296203r, jVar.f296204s);
        }
        l65.w wVar = this.f165524a;
        long j16 = wVar.j();
        if (this.f165528e > 0) {
            long jH = wVar.h() - j16;
            long j17 = this.f165528e;
            if (jH > j17) {
                wVar.o(j16, j17 + j16);
            }
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multivideo_edit_preview_high_fps_enable, 1) == 1 && (i16 = this.f165533j) > 0 && (i17 = this.f165534k) > 0) {
            float fMin = Math.min(i16, i17);
            if (fMin > 0.0f) {
                wVar.f296259f = fMin;
            }
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_use_audio_resampler, 1) == 1) {
            wVar.f296264k = new m65.b(new pr4.b(this.f165535l, this.f165536m));
        }
        wVar.f296271r = new DefaultMediaFactory(null, new cb4.e(false, false, 3, null));
        return wVar;
    }

    public final oh5.l f() {
        l65.w wVar = this.f165524a;
        return new oh5.l(Long.valueOf(wVar.f296254a), Long.valueOf(wVar.f296255b));
    }

    public long g() {
        l65.w wVar = this.f165524a;
        return wVar.h() - wVar.j();
    }

    public final long h() {
        return this.f165524a.h();
    }

    public final CMTimeRange i() {
        return this.f165524a.i();
    }

    public final long j() {
        return this.f165524a.j();
    }

    public final long k() {
        return this.f165524a.k() - 0;
    }

    public final void l(int i16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        l65.w wVar = this.f165524a;
        wVar.getClass();
        l65.h hVarB = l65.h.f296176h.b(wVar);
        int iHeight = !wVar.f296260g.isEmpty() ? (int) (((r2.height() * 1.0f) / r2.width()) * i16) : (int) (((wVar.f296258e * 1.0f) / wVar.f296257d) * i16);
        hVarB.setSize(i16, iHeight);
        r65.b.c("VideoComposition", "getThumbBitmap request width:" + i16 + ", height:" + iHeight, new Object[0]);
        hVarB.a(ph5.b0.c(Long.valueOf(wVar.j())), new l65.t(callback));
    }

    public final List m() {
        ArrayList arrayList = this.f165526c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int i16 = ((i1) obj).f165546b;
            boolean z16 = true;
            if (i16 != 1 && i16 != 2) {
                z16 = false;
            }
            if (z16) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final String n() {
        int i16;
        ArrayList arrayList = this.f165526c;
        if (arrayList.isEmpty()) {
            return "";
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Float.valueOf(((i1) it.next()).f165556l.f296193h));
        }
        if (arrayList2.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it5 = arrayList2.iterator();
            i16 = 0;
            while (it5.hasNext()) {
                if ((!(((Number) it5.next()).floatValue() == 1.0f)) && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        String string = new lf0.g(ph5.c1.j(new oh5.l("usePlayRateTrackCount", Integer.valueOf(i16)), new oh5.l("playRateStatus", ph5.n0.e0(arrayList2, "|", null, null, 0, null, null, 62, null)))).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String o() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.f165526c
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            java.lang.String r0 = ""
            return r0
        Lb:
            int r1 = r0.size()
            r2 = 1
            int r1 = r1 - r2
            java.util.List r0 = ph5.n0.J0(r0, r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r1 = 10
            int r1 = ph5.d0.q(r0, r1)
            r3.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r0.next()
            com.tencent.mm.plugin.vlog.model.i1 r1 = (com.tencent.mm.plugin.vlog.model.i1) r1
            l65.j r1 = r1.f165556l
            l65.o r1 = r1.f296202q
            java.lang.String r1 = r1.f296216a
            java.lang.String r1 = com.tencent.mm.plugin.vlog.model.x.b(r1)
            r3.add(r1)
            goto L24
        L3e:
            boolean r0 = r3.isEmpty()
            r1 = 0
            if (r0 == 0) goto L47
            r4 = r1
            goto L6d
        L47:
            java.util.Iterator r0 = r3.iterator()
            r4 = r1
        L4c:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r0.next()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 <= 0) goto L60
            r5 = r2
            goto L61
        L60:
            r5 = r1
        L61:
            if (r5 == 0) goto L4c
            int r4 = r4 + 1
            if (r4 < 0) goto L68
            goto L4c
        L68:
            ph5.c0.o()
            r0 = 0
            throw r0
        L6d:
            java.util.Set r0 = ph5.n0.V0(r3)
            int r5 = r0.size()
            if (r5 != r2) goto L89
            java.lang.Object r0 = ph5.n0.U(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L85
            r0 = r2
            goto L86
        L85:
            r0 = r1
        L86:
            if (r0 == 0) goto L89
            goto L8a
        L89:
            r2 = r1
        L8a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            oh5.l r12 = new oh5.l
            java.lang.String r4 = "transCount"
            r12.<init>(r4, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            oh5.l r2 = new oh5.l
            java.lang.String r4 = "isApplyToAll"
            r2.<init>(r4, r0)
            java.lang.String r4 = "|"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 62
            r11 = 0
            java.lang.String r0 = ph5.n0.e0(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            oh5.l r3 = new oh5.l
            java.lang.String r4 = "transStatus"
            r3.<init>(r4, r0)
            oh5.l[] r0 = new oh5.l[]{r12, r2, r3}
            java.util.Map r0 = ph5.c1.j(r0)
            lf0.g r2 = new lf0.g
            r2.<init>(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            java.lang.String r2 = ","
            java.lang.String r3 = ";"
            java.lang.String r0 = wk5.i0.r(r0, r2, r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.h1.o():java.lang.String");
    }

    public final void p(di5.l blendBitmapProvider) {
        kotlin.jvm.internal.o.g(blendBitmapProvider, "blendBitmapProvider");
        this.f165524a.a(new e(blendBitmapProvider, this.f165525b));
    }

    public final void q(EffectManager effectManager) {
        this.f165525b = effectManager;
        this.f165524a.f296261h = effectManager;
    }

    public final void r(long j16) {
        this.f165528e = j16;
        l65.w wVar = this.f165524a;
        long j17 = wVar.j();
        if (this.f165528e > 0) {
            long jH = wVar.h() - j17;
            long j18 = this.f165528e;
            if (jH > j18) {
                wVar.o(j17, j18 + j17);
            }
        }
    }

    public void s(long j16, long j17) {
        m2.j("MicroMsg.VLogComposition", "setPlayRange:[" + j16 + ", " + j17 + ']', null);
        this.f165524a.o(j16, j17);
    }

    public void t(Rect rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        Rect rect2 = this.f165527d;
        rect2.set(rect);
        this.f165524a.n(rect2);
    }

    public void u(int i16, int i17) {
        m2.j("MicroMsg.VLogComposition", "setRenderSize: " + i16 + ", " + i17, null);
        this.f165524a.m(i16, i17);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h1(h1 origin) {
        this(origin.f165526c);
        kotlin.jvm.internal.o.g(origin, "origin");
        l65.w wVarE = origin.e();
        wVarE.getClass();
        Size size = new Size(wVarE.f296257d, wVarE.f296258e);
        u(size.getWidth(), size.getHeight());
        s(origin.j(), origin.h());
        this.f165527d.set(origin.f165527d);
        this.f165532i = origin.f165532i;
        Bitmap bitmap = origin.f165537n;
        this.f165537n = bitmap;
        this.f165524a.f296267n = bitmap;
    }
}
