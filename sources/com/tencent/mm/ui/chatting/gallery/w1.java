package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SpamMediaToEmojiOPStruct;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.chatting.RevokeMsgListener;
import com.tencent.mm.ui.chatting.jb;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class w1 extends e implements d30.a0, j0 {

    /* renamed from: r */
    public static boolean f189462r = true;

    /* renamed from: s */
    public static final long f189463s = (long) (Runtime.getRuntime().maxMemory() * 0.05d);

    /* renamed from: e */
    public final IListener f189464e;

    /* renamed from: f */
    public sa f189465f;

    /* renamed from: g */
    public final HashMap f189466g;

    /* renamed from: h */
    public final n2 f189467h;

    /* renamed from: i */
    public final HashMap f189468i;

    /* renamed from: m */
    public final HashMap f189469m;

    /* renamed from: n */
    public final HashMap f189470n;

    /* renamed from: o */
    public final ya f189471o;

    /* renamed from: p */
    public long f189472p;

    /* renamed from: q */
    public int f189473q;

    public w1(n0 n0Var, int[] iArr) {
        super(n0Var);
        this.f189466g = new HashMap();
        n2 n2Var = new n2(this);
        this.f189467h = n2Var;
        this.f189468i = new HashMap();
        this.f189469m = new HashMap();
        this.f189470n = new HashMap();
        this.f189471o = new ya();
        this.f189472p = 0L;
        this.f189473q = 0;
        RevokeMsgListener revokeMsgListener = new RevokeMsgListener(jb.IMAGE_GALLERY_UI, n0Var.f189142g);
        this.f189464e = revokeMsgListener;
        revokeMsgListener.alive();
        Map mapL = ((mn0.h) k3.f189066a.f189092a).l();
        for (String str : mapL.keySet()) {
            Bitmap bitmap = (Bitmap) mapL.get(str);
            if (bitmap != null) {
                ((mn0.h) n2Var.f189183q).put(str, bitmap);
                n2Var.f189184r.push(Integer.valueOf(bitmap.hashCode()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "we got one cache from preload : %s %s", str, Integer.valueOf(bitmap.hashCode()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryLazyLoader", "we got one null cache from preload", null);
            }
        }
        ha.a().f189010e = this;
    }

    public static Bitmap J(String str, int i16, int i17) {
        int i18;
        int i19;
        int i26;
        String str2 = str + "_tmp.jpg";
        try {
        } catch (Throwable th6) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "dkprog tryUseImageOpt failed. file:%s e:%s", str, com.tencent.mm.sdk.platformtools.c4.c(th6));
        }
        if (eo.h.a(16)) {
            return null;
        }
        if (!vs4.c.a()) {
            try {
                int iO = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("UseOptImageRecv"), 0);
                rj.v vVar = new rj.v(nt0.n8.b().D());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "fromPathToImgInfo opt:%d uin:(%d,%d) debug:%b sdk:%d", Integer.valueOf(iO), Long.valueOf(vVar.longValue()), Long.valueOf(vVar.longValue() / 100), Boolean.valueOf(vs4.c.a()), Integer.valueOf(Build.VERSION.SDK_INT));
                if ((((int) (vVar.longValue() / 100)) % 100) + 1 > iO) {
                    return null;
                }
            } catch (Exception e16) {
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "get useopt :%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                return null;
            }
        }
        com.tencent.mm.vfs.w6.v(com.tencent.mm.vfs.w6.s(str2));
        com.tencent.mm.vfs.w6.c(str, str2);
        boolean zIsJpegFile = MMNativeJpeg.IsJpegFile(str2);
        boolean zIsProgressive = MMNativeJpeg.isProgressive(str2);
        boolean zA = com.tencent.mm.sdk.platformtools.x1.a(str2);
        int iL = (int) com.tencent.mm.vfs.w6.l(str2);
        if (zIsJpegFile && zIsProgressive) {
            bitmapDecodeAsBitmap = zA ? MMNativeJpeg.decodeAsBitmap(str2) : null;
            if (bitmapDecodeAsBitmap != null) {
                i19 = i16;
                i26 = i17;
                i18 = iL;
            } else {
                i18 = 0 - iL;
                i19 = i16;
                i26 = i17;
            }
            c2.a(str, i26, i19, i18);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "dkprog tryUseImageOpt jpeg:%b isprog:%b inte:%b len:%d [%d,%d] bm:%s path:%s", Boolean.valueOf(zIsJpegFile), Boolean.valueOf(zIsProgressive), Boolean.valueOf(zA), Integer.valueOf(iL), Integer.valueOf(i17), Integer.valueOf(i16), bitmapDecodeAsBitmap, str);
        com.tencent.mm.vfs.w6.h(str2);
        return bitmapDecodeAsBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap r(java.lang.String r18) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w1.r(java.lang.String):android.graphics.Bitmap");
    }

    public static com.tencent.mm.modelimage.e0 v(com.tencent.mm.storage.i8 i8Var) {
        if (!n0.M(i8Var) && !n0.L(i8Var)) {
            return null;
        }
        if (i8Var.J0() != 1) {
            long jP0 = i8Var.P0();
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            return com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), jP0);
        }
        long msgId = i8Var.getMsgId();
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarD2 = com.tencent.mm.modelimage.c2.ya().D2(i8Var.V0(), msgId);
        if (e0VarD2 != null && e0VarD2.f66876a != 0) {
            return e0VarD2;
        }
        long jP02 = i8Var.P0();
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), jP02);
    }

    public static String x(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, boolean z16) {
        String strCa = null;
        if (i8Var.J0() == 1) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            String strF3 = com.tencent.mm.modelimage.c2.ya().F3(i8Var.V0(), e0Var);
            String strCa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.t.f378974a.d(e0Var.j()), strF3, "", "", false, false);
            if (com.tencent.mm.vfs.w6.k(strCa2)) {
                return strCa2;
            }
            String strC = com.tencent.mm.modelimage.f0.c(i8Var, e0Var);
            if (com.tencent.mm.vfs.w6.k(strC)) {
                return strC;
            }
            return null;
        }
        if (!z16 && !e0Var.k()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryHolderImage", "getImagePath is null because of isTryToGetProgress %s img.isGetCompleted() %s", Boolean.valueOf(z16), Boolean.valueOf(e0Var.k()));
            return null;
        }
        String str = e0Var.f66880e;
        if (e0Var.j()) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            String strF32 = com.tencent.mm.modelimage.c2.ya().F3(i8Var.V0(), e0Var);
            if (strF32 != null) {
                String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378982g, strF32, "", "");
                ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ma(strBa, i8Var.getMsgId(), 2);
                if (com.tencent.mm.vfs.w6.k(strBa)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "hasHdImg", null);
                    strCa = strBa;
                }
            }
        }
        if (strCa == null) {
            strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378983h, str, "", "", true, false);
            ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ma(strCa, i8Var.getMsgId(), 1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "the path : %s", strCa);
        return strCa;
    }

    public static String z(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        if (i8Var != null && e0Var != null) {
            if (i8Var.J0() == 1) {
                String str = e0Var.f66882g;
                String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378985m, str, "", "");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strBa) && com.tencent.mm.vfs.w6.k(strBa)) {
                    return strBa;
                }
                String strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378984i, str, "", "");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strBa2) || !com.tencent.mm.vfs.w6.k(strBa2)) {
                    return null;
                }
                return strBa2;
            }
            if (!e0Var.k()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "get previewPath img not completed", null);
                return null;
            }
            String str2 = e0Var.f66882g;
            String strBa3 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378985m, str2, "", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "preview fileName: %s, fullPath: %s", str2, strBa3);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strBa3) && com.tencent.mm.vfs.w6.k(strBa3)) {
                return strBa3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A(boolean r22, com.tencent.mm.ui.base.MultiTouchImageView r23, java.lang.String r24, java.lang.String r25, boolean r26, int r27, com.tencent.mm.storage.i8 r28, com.tencent.mm.ui.chatting.gallery.ga r29, com.tencent.mm.modelimage.e0 r30, int r31, boolean r32) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w1.A(boolean, com.tencent.mm.ui.base.MultiTouchImageView, java.lang.String, java.lang.String, boolean, int, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.gallery.ga, com.tencent.mm.modelimage.e0, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean B(com.tencent.mm.ui.chatting.gallery.ga r23, com.tencent.mm.storage.i8 r24, int r25, int r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w1.B(com.tencent.mm.ui.chatting.gallery.ga, com.tencent.mm.storage.i8, int, int, boolean):boolean");
    }

    public boolean C(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        if (i8Var == null || e0Var == null) {
            return false;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return com.tencent.mm.modelimage.c2.ga().h(e0Var.f66876a, p53.k1.a(i8Var), 1);
    }

    public void D(long j16, String str, View view, String str2, Bitmap bitmap) {
        if (bitmap == null || view == null) {
            return;
        }
        int iHashCode = view.hashCode();
        int iHashCode2 = bitmap.hashCode();
        n2 n2Var = this.f189467h;
        int iIndexOfValue = n2Var.f189185s.indexOfValue(iHashCode);
        if (iIndexOfValue >= 0) {
            n2Var.f189185s.removeAt(iIndexOfValue);
        }
        n2Var.f189185s.put(iHashCode2, iHashCode);
        if (view instanceof MultiTouchImageView) {
            s(j16, str, (MultiTouchImageView) view, str2, bitmap);
        } else if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(bitmap);
        }
    }

    public void E(com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189466g.put(Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i16));
    }

    public int F(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return 0;
        }
        HashMap map = this.f189466g;
        if (map.containsKey(Long.valueOf(i8Var.getMsgId()))) {
            return ((Integer) map.get(Long.valueOf(i8Var.getMsgId()))).intValue();
        }
        return 0;
    }

    public final void G(com.tencent.mm.storage.i8 i8Var, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "[oreh download_and_save] hdImg end, msgLocalId:%d, %s", Long.valueOf(i8Var.getMsgId()), str);
        n0.k(com.tencent.mm.sdk.platformtools.a3.f181960a, i8Var, z16, new b2(this, z16));
    }

    public final void H(ga gaVar, boolean z16, boolean z17) {
        if (gaVar != null) {
            WxImageView wxImageView = gaVar.D;
            if (wxImageView != null) {
                wxImageView.setVisibility(z16 ? 0 : 8);
                wxImageView.setDrawFullSampleSizeBitmap(z16);
            }
            MultiTouchImageView multiTouchImageView = gaVar.C;
            if (multiTouchImageView != null) {
                multiTouchImageView.setVisibility(z17 ? 0 : 8);
            }
        }
    }

    public final boolean I(boolean z16, ga gaVar, String str, String str2, com.tencent.mm.storage.i8 i8Var) {
        gaVar.f(gaVar.C, 0);
        gaVar.f(gaVar.f188971u, 8);
        gaVar.f(gaVar.f188975y, 8);
        gaVar.f(gaVar.f188976z, 8);
        return A(z16, gaVar.C, str, str2, false, gaVar.f188953c, i8Var, gaVar, null, -1, false);
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        n0 n0Var = this.f188867d;
        if (n0Var == null || n0Var.f189142g == null) {
            return;
        }
        boolean zContains = ha.a().f189009d.contains(new g73.a(j17, str));
        Object num = obj;
        if (zContains) {
            int iT = t(j17, num);
            if (iT == -1) {
                G(sn0.g0.ch(str, j17), "background", false);
                return;
            }
            num = new Integer(iT);
        }
        if (!(num instanceof Integer)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "param data not integer instance", null);
            return;
        }
        int iIntValue = ((Integer) num).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "onSceneEnd, pos = " + iIntValue, null);
        if (iIntValue == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "onSceneEnd, pos is -1", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 3L, 1L, true);
            return;
        }
        ga gaVar = this.f188867d.e(iIntValue) != null ? (ga) this.f188867d.e(iIntValue).getTag() : null;
        if (i18 != 0 || i19 != 0) {
            if (zContains) {
                G(this.f188867d.y(iIntValue), "hd_failed:" + iIntValue, iIntValue == this.f188867d.f189142g.A7());
            }
            if (i19 == -5103059) {
                this.f189466g.put(Long.valueOf(j17), 5);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 0L, 1L, true);
            } else {
                this.f189466g.put(Long.valueOf(j17), 6);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 1L, 1L, true);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "onSceneEnd, errType = " + i18 + ", errCode = " + i19, null);
            n0 n0Var2 = this.f188867d;
            if (!n0Var2.W(iIntValue)) {
                n0Var2.f189147o.k(iIntValue);
            }
            n0 n0Var3 = this.f188867d;
            if (n0Var3 != null) {
                n0Var3.U(n0Var3.y(iIntValue), null, i16, fl.b.error);
                return;
            }
            return;
        }
        if (zContains) {
            G(this.f188867d.y(iIntValue), "hd_suc:" + iIntValue, iIntValue == this.f188867d.f189142g.A7());
        }
        ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "pos = " + iIntValue + ", selectedPos = " + this.f188867d.f189142g.A7(), new Object[0]);
        if (!zContains) {
            this.f189466g.put(Long.valueOf(j17), 4);
        }
        com.tencent.mm.storage.i8 i8VarY = this.f188867d.y(iIntValue);
        com.tencent.mm.modelimage.e0 e0VarW = w(i8VarY, true);
        if (i8VarY == null || e0VarW == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new y1(this, i8VarY));
        sa saVar = this.f189465f;
        if (saVar != null) {
            long msgId = i8VarY.getMsgId();
            String strV0 = i8VarY.V0();
            Long lValueOf = Long.valueOf(msgId);
            ImageGalleryUI imageGalleryUI = ((y5) saVar).f189544a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onImageDownloaded msgId: %d, currentMsgId: %d, compressType: %d", lValueOf, Long.valueOf(imageGalleryUI.E), Integer.valueOf(i16));
            if (msgId == imageGalleryUI.E) {
                if (!(i16 == 1)) {
                    ImageGalleryUI.P6(imageGalleryUI, msgId, strV0);
                }
            }
        }
        fl.b bVar = fl.b.ok;
        if (zContains) {
            n0 n0Var4 = this.f188867d;
            if (n0Var4 != null) {
                n0Var4.U(i8VarY, e0VarW, i16, bVar);
                return;
            }
            return;
        }
        if (gaVar != null) {
            if (iIntValue == this.f188867d.f189142g.A7()) {
                if (i16 == 1) {
                    this.f188867d.f189142g.o7();
                } else {
                    gaVar.C.post(new z1(this, iIntValue));
                }
            }
            ga gaVar2 = gaVar;
            if (!A(false, gaVar.C, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8VarY, i8VarY.I0(), true), x(i8VarY, e0VarW, true), true, -1, i8VarY, gaVar, e0VarW, i16, false)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "failed to show downloaded image!", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 2L, 1L, true);
                return;
            }
            gaVar2.f(gaVar2.f188971u, 8);
            gaVar2.f(gaVar2.f188975y, 8);
            gaVar2.f(gaVar2.f188976z, 8);
            if (F(i8VarY) == 4) {
                n0 n0Var5 = this.f188867d;
                if (n0Var5.f189146n) {
                    n0Var5.n(i8VarY);
                    this.f188867d.f189146n = false;
                }
            }
            n0 n0Var6 = this.f188867d;
            if (n0Var6 != null) {
                n0Var6.U(i8VarY, e0VarW, i16, bVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.e
    public boolean i(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16) {
        boolean zB = false;
        if (n0.L(i8Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "useMultiLayer, abort filling position : %s", Integer.valueOf(i16));
            return false;
        }
        if (gaVar != null && i8Var != null && i16 >= 0) {
            int iF = F(i8Var);
            MultiTouchImageView multiTouchImageView = gaVar.C;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "filling image : %s position : %s currentState : %s", Integer.valueOf(multiTouchImageView.hashCode()), Integer.valueOf(i16), Integer.valueOf(iF));
            gaVar.f(gaVar.f188971u, 8);
            try {
                zB = B(gaVar, i8Var, i16, iF, z16);
            } catch (NullPointerException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImageGalleryHolderImage", e16, "", new Object[0]);
            }
            multiTouchImageView.D = !nt0.s9.L(i8Var) ? 1.0f : nt0.s9.f314456d;
            if (multiTouchImageView.D != 0.0f) {
                SpamMediaToEmojiOPStruct spamMediaToEmojiOPStruct = new SpamMediaToEmojiOPStruct();
                spamMediaToEmojiOPStruct.f57932d = i8Var.P0();
                spamMediaToEmojiOPStruct.f57933e = i8Var.getType();
                spamMediaToEmojiOPStruct.f57934f = nt0.s9.l(i8Var);
                spamMediaToEmojiOPStruct.f57935g = 2L;
                spamMediaToEmojiOPStruct.k();
            }
        }
        return zB;
    }

    public final void m(ga gaVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, boolean z16, boolean z17, int i16) {
        String strBa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "edw dealDownloading, isHd = " + z16, null);
        gaVar.f(gaVar.f188976z, 8);
        if (!z16) {
            gaVar.C.setVisibility(0);
        }
        ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarD = com.tencent.mm.modelimage.f0.d(e0Var);
        if (z16 && i16 == this.f188867d.f189142g.A7()) {
            ImageGalleryUI imageGalleryUI = this.f188867d.f189142g;
            imageGalleryUI.c8();
            imageGalleryUI.S8(0);
        }
        String strX = z16 ? x(i8Var, e0Var, true) : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strX)) {
            strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378984i, e0VarD.f66882g, "", "");
        } else {
            strBa = strX;
        }
        String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
        if (z17) {
            I(true, gaVar, strPa, strBa, i8Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "dealDownloading isHd = " + z16, null);
        if (!z16) {
            int i17 = e0Var.f66879d;
            int iMax = Math.max(1, (int) (i17 != 0 ? ((e0Var.f66878c * 100) / i17) - 1 : 0L));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "dealDownloading percent = " + iMax, null);
            ProgressBar progressBar = gaVar.f188975y;
            if (iMax > 50) {
                gaVar.a();
                progressBar.setVisibility(8);
            } else {
                gaVar.a();
                progressBar.setVisibility(0);
            }
        }
        gaVar.a();
        gaVar.f188974x.setVisibility(8);
        gaVar.a();
        gaVar.f188973w.setVisibility(8);
        gaVar.a();
        gaVar.f188972v.setVisibility(8);
    }

    public final void n(com.tencent.mm.storage.i8 i8Var, ga gaVar, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "edw dealFail", new Object[0]);
        String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
        gaVar.f(gaVar.f188975y, 8);
        gaVar.f(gaVar.f188971u, 8);
        gaVar.f(gaVar.C, 8);
        gaVar.f(gaVar.D, 8);
        gaVar.b();
        gaVar.f188976z.setVisibility(0);
        gaVar.b();
        gaVar.B.setImageResource(R.raw.image_download_fail_icon);
        if (!com.tencent.mm.vfs.w6.k(strPa)) {
            gaVar.b();
            gaVar.A.setText(R.string.g0a);
            return;
        }
        if (p53.r1.a(i8Var)) {
            gaVar.b();
            gaVar.A.setText(R.string.nxh);
            return;
        }
        if (i17 == 6) {
            gaVar.b();
            gaVar.A.setText(R.string.g09);
        } else if (i8Var.C2()) {
            gaVar.b();
            gaVar.A.setText(R.string.g07);
        } else {
            ql3.f.INSTANCE.c(31328, 1, 5000);
            gaVar.b();
            gaVar.A.setText(R.string.g08);
        }
    }

    public final boolean o(ga gaVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "edw dealSucc", null);
        String strY = y(i8Var, e0Var, false);
        gaVar.f(gaVar.f188975y, 8);
        HashMap map = this.f189470n;
        String strPa = (String) map.get(i8Var);
        if (strPa == null) {
            strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
            map.put(i8Var, strPa);
        }
        boolean zI = I(false, gaVar, strPa, strY, i8Var);
        if (i16 == this.f188867d.f189142g.A7()) {
            n0 n0Var = this.f188867d;
            if (n0Var.f189146n) {
                n0Var.n(i8Var);
                this.f188867d.f189146n = false;
            }
        }
        return zI;
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        if (!(obj instanceof Integer)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "param data not integer instance", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "image task canceled at pos " + ((Integer) obj).intValue(), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x02a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // d30.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(long r31, long r33, java.lang.String r35, int r36, int r37, java.lang.Object r38, int r39, int r40, com.tencent.mm.modelbase.n1 r41) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w1.q(long, long, java.lang.String, int, int, java.lang.Object, int, int, com.tencent.mm.modelbase.n1):void");
    }

    public void s(long j16, String str, MultiTouchImageView multiTouchImageView, String str2, Bitmap bitmap) {
        n0 n0Var = this.f188867d;
        if (n0Var == null || n0Var.f189142g == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "fillBitmap image : %s bmp %s", Integer.valueOf(multiTouchImageView.hashCode()), Integer.valueOf(bitmap.hashCode()));
        multiTouchImageView.setEnableHorLongBmpMode(false);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        multiTouchImageView.f186055o = width;
        multiTouchImageView.f186056p = height;
        multiTouchImageView.setImageBitmap(null);
        multiTouchImageView.setImageBitmap(bitmap);
        multiTouchImageView.invalidate();
        sa saVar = this.f189465f;
        if (saVar != null) {
            ((y5) saVar).a(j16, str, multiTouchImageView, str2, bitmap);
        }
    }

    public int t(long j16, Object obj) {
        int iIntValue;
        com.tencent.mm.storage.i8 i8VarY;
        if ((obj instanceof Integer) && (i8VarY = this.f188867d.y((iIntValue = ((Integer) obj).intValue()))) != null && i8VarY.getMsgId() == j16) {
            return iIntValue;
        }
        Iterator it = this.f188867d.f367769e.values().iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Integer) it.next()).intValue();
            com.tencent.mm.storage.i8 i8VarY2 = this.f188867d.y(iIntValue2);
            if (i8VarY2 != null && i8VarY2.getMsgId() == j16) {
                return iIntValue2;
            }
        }
        return -1;
    }

    public final boolean u(final com.tencent.mm.storage.i8 i8Var, final com.tencent.mm.modelimage.e0 e0Var, final ga gaVar, final int i16) {
        if (!((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).sa()) {
            return false;
        }
        e0Var.z(0);
        B(gaVar, i8Var, i16, 2, false);
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0Var.l()), e0Var.f66880e, "", "");
        String strBa2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "getImageFileFromBackupPackage fullPath = " + strBa + ", hasHdImg = " + e0Var.j() + ", localId = " + e0Var.f66876a, null);
        boolean zJ = e0Var.j();
        if (zJ) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378982g, com.tencent.mm.modelimage.c2.ya().F3(i8Var.V0(), e0Var), "", "");
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8Var.P0());
        sb6.append(zJ ? "_l" : "_m");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "getImageFileFromBackupPackage fullpath=%s, hdFullPath=%s, mediaId=%s", strBa, strBa2, string);
        long jL = com.tencent.mm.vfs.w6.l(strBa);
        if (jL > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "getImageFileFromBackupPackage fullFileLen=%s", Long.valueOf(jL));
            return false;
        }
        this.f189471o.a(i8Var.V0(), i8Var.P0(), i8Var.getCreateTime(), string, new q(i8Var, strBa, string, 2), new i0() { // from class: com.tencent.mm.ui.chatting.gallery.w1$$a
            @Override // com.tencent.mm.ui.chatting.gallery.i0
            public final void a(Object obj) {
                ga gaVar2 = gaVar;
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                int i17 = i16;
                w1 w1Var = this.f189474a;
                w1Var.getClass();
                if (((Boolean) obj).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "getImageFileFromBackupPackage initViewByState", null);
                    com.tencent.mm.modelimage.e0 e0Var2 = e0Var;
                    e0Var2.z(e0Var2.f66879d);
                    w1Var.B(gaVar2, i8Var2, i17, 4, false);
                }
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelimage.e0 w(com.tencent.mm.storage.i8 r9, boolean r10) {
        /*
            r8 = this;
            boolean r0 = com.tencent.mm.ui.chatting.gallery.n0.M(r9)
            r1 = 0
            if (r0 != 0) goto Le
            boolean r0 = com.tencent.mm.ui.chatting.gallery.n0.L(r9)
            if (r0 != 0) goto Le
            return r1
        Le:
            com.tencent.mm.ui.chatting.gallery.n0 r0 = r8.f188867d
            if (r0 == 0) goto Lda
            com.tencent.mm.ui.chatting.gallery.g1 r0 = r0.f189143h
            if (r0 != 0) goto L18
            goto Lda
        L18:
            r2 = 0
            r0 = 1
            if (r10 != 0) goto L57
            int r10 = r9.J0()
            if (r10 != r0) goto L38
            com.tencent.mm.ui.chatting.gallery.n0 r10 = r8.f188867d
            com.tencent.mm.ui.chatting.gallery.g1 r10 = r10.f189143h
            java.util.HashMap r10 = r10.f188941m
            long r4 = r9.getMsgId()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.Object r10 = r10.get(r1)
            r1 = r10
            com.tencent.mm.modelimage.e0 r1 = (com.tencent.mm.modelimage.e0) r1
        L38:
            if (r1 != 0) goto L57
            long r4 = r9.P0()
            int r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r10 <= 0) goto L57
            com.tencent.mm.ui.chatting.gallery.n0 r10 = r8.f188867d
            com.tencent.mm.ui.chatting.gallery.g1 r10 = r10.f189143h
            java.util.HashMap r10 = r10.f188940l
            long r4 = r9.P0()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.Object r10 = r10.get(r1)
            r1 = r10
            com.tencent.mm.modelimage.e0 r1 = (com.tencent.mm.modelimage.e0) r1
        L57:
            if (r1 != 0) goto Ld9
            int r10 = r9.J0()
            java.lang.Class<d30.c0> r1 = d30.c0.class
            if (r10 != r0) goto La4
            long r4 = r9.getMsgId()
            bv4.m r10 = bv4.n0.c(r1)
            d30.c0 r10 = (d30.c0) r10
            c30.i r10 = (c30.i) r10
            r10.getClass()
            com.tencent.mm.modelimage.o0 r10 = com.tencent.mm.modelimage.c2.ya()
            java.lang.String r6 = r9.V0()
            com.tencent.mm.modelimage.e0 r10 = r10.D2(r6, r4)
            if (r10 == 0) goto L88
            long r6 = r10.f66876a
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 != 0) goto L85
            goto L88
        L85:
            r0 = 0
            r1 = r10
            goto Lc0
        L88:
            long r4 = r9.P0()
            bv4.m r10 = bv4.n0.c(r1)
            d30.c0 r10 = (d30.c0) r10
            c30.i r10 = (c30.i) r10
            r10.getClass()
            com.tencent.mm.modelimage.o0 r10 = com.tencent.mm.modelimage.c2.ya()
            java.lang.String r9 = r9.V0()
            com.tencent.mm.modelimage.e0 r9 = r10.N2(r9, r4)
            goto Lbf
        La4:
            long r4 = r9.P0()
            bv4.m r10 = bv4.n0.c(r1)
            d30.c0 r10 = (d30.c0) r10
            c30.i r10 = (c30.i) r10
            r10.getClass()
            com.tencent.mm.modelimage.o0 r10 = com.tencent.mm.modelimage.c2.ya()
            java.lang.String r9 = r9.V0()
            com.tencent.mm.modelimage.e0 r9 = r10.N2(r9, r4)
        Lbf:
            r1 = r9
        Lc0:
            com.tencent.mm.ui.chatting.gallery.n0 r9 = r8.f188867d
            com.tencent.mm.ui.chatting.gallery.g1 r9 = r9.f189143h
            if (r0 == 0) goto Ld0
            java.util.HashMap r9 = r9.f188940l
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            r9.put(r10, r1)
            goto Ld9
        Ld0:
            java.util.HashMap r9 = r9.f188941m
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            r9.put(r10, r1)
        Ld9:
            return r1
        Lda:
            java.lang.String r9 = "MicroMsg.ImageGalleryHolderImage"
            java.lang.String r10 = "adapter is null!!"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r10, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w1.w(com.tencent.mm.storage.i8, boolean):com.tencent.mm.modelimage.e0");
    }

    public String y(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, boolean z16) {
        HashMap map = this.f189469m;
        String strX = (String) map.get(i8Var);
        if (strX == null) {
            strX = x(i8Var, e0Var, z16);
            if (strX == null || strX.length() == 0) {
                return null;
            }
            map.put(i8Var, strX);
        }
        return strX;
    }
}
