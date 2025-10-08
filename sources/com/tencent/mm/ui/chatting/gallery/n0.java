package com.tencent.mm.ui.chatting.gallery;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.repairer.config.chatting.RepairerConfigC2CLiveImageSend;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryDebug;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import wq4.u26;

/* loaded from: classes3.dex */
public class n0 extends tw4.q8 {
    public static boolean A = false;
    public static long B = -1;
    public static boolean C;
    public static final HashMap D = new HashMap();
    public static final Set E = new HashSet();

    /* renamed from: g */
    public final ImageGalleryUI f189142g;

    /* renamed from: h */
    public final g1 f189143h;

    /* renamed from: i */
    public final String f189144i;

    /* renamed from: n */
    public boolean f189146n;

    /* renamed from: o */
    public final w1 f189147o;

    /* renamed from: p */
    public final m0 f189148p;

    /* renamed from: q */
    public final r3 f189149q;

    /* renamed from: r */
    public j1 f189150r;

    /* renamed from: s */
    public final boolean f189151s;

    /* renamed from: t */
    public final String f189152t;

    /* renamed from: v */
    public final t2 f189154v;

    /* renamed from: w */
    public final a25.q f189155w;

    /* renamed from: x */
    public boolean f189156x;

    /* renamed from: y */
    public C2CImgWaitingTimeStruct f189157y;

    /* renamed from: z */
    public final Map f189158z;

    /* renamed from: m */
    public boolean f189145m = true;

    /* renamed from: u */
    public final boolean f189153u = true;

    public n0(ImageGalleryUI imageGalleryUI, long j16, String str, boolean z16, long j17, boolean z17, String str2, Boolean bool, int i16, t2 t2Var) {
        this.f189146n = false;
        this.f189151s = false;
        this.f189152t = null;
        b25.e eVar = b25.e.f11383a;
        this.f189155w = new a25.q(eVar.a());
        this.f189156x = true;
        new ArrayList();
        this.f189157y = null;
        this.f189158z = new HashMap();
        this.f189154v = t2Var;
        boolean booleanExtra = imageGalleryUI.getIntent().getBooleanExtra("img_gallery_is_mp_video_without_msg", false);
        this.f189151s = booleanExtra;
        if (!booleanExtra) {
            StringBuilder sb6 = new StringBuilder("MicroMsg.ImageGalleryAdapter, invalid argument, context = ");
            sb6.append(imageGalleryUI);
            sb6.append(", currentMsgId = ");
            sb6.append(j16);
            sb6.append(", talker = ");
            sb6.append(str);
            sb6.append(", stack = ");
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(new com.tencent.mm.sdk.platformtools.c4());
            nh5.a.g(sb6.toString(), j16 > 0 && str != null && str.length() > 0);
        }
        this.f189142g = imageGalleryUI;
        C = z16;
        B = j17;
        this.f189152t = str;
        g1 g1Var = new g1(j16, str, this, bool, i16);
        this.f189143h = g1Var;
        this.f189146n = z17;
        this.f189144i = str2;
        this.f189147o = new w1(this, new int[(g1Var.f188931c - g1Var.f188933e) + g1.f188928o + 1]);
        this.f189148p = new w9(this);
        this.f189149q = new r3(this);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMediaGalleryDebug()) == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - b25.e.f11384b >= 300000) {
                b25.e.f11384b = jCurrentTimeMillis;
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                StringBuilder sb7 = new StringBuilder("live\u5b9e\u9a8c: ");
                sb7.append(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CLiveImageSend()) == 1);
                sb7.append(" \u8bbe\u5907\u652f\u6301\u60c5\u51b5: ");
                ((br.q) ((vj.u7) bv4.n0.c(vj.u7.class))).getClass();
                sb7.append(oo.b.f321165e);
                co.a.makeText(context, sb7.toString(), 1).show();
            }
        }
        A = eVar.a();
    }

    public static i1 C(com.tencent.mm.storage.i8 i8Var) {
        if (L(i8Var)) {
            return i1.liveImage;
        }
        if (H(i8Var)) {
            return i1.appimage;
        }
        if (M(i8Var)) {
            return i1.image;
        }
        if (F(i8Var)) {
            return i1.sight;
        }
        boolean zO = O(i8Var);
        i1 i1Var = i1.video;
        return (zO || N(i8Var)) ? i1Var : i1.unkown;
    }

    public static boolean F(com.tencent.mm.storage.i8 i8Var) {
        u26 u26Var;
        if (i8Var == null || i8Var.P2()) {
            return false;
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        if (t2VarG != null && (u26Var = t2VarG.E) != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411249d)) {
                return true;
            }
            u26 u26Var2 = t2VarG.E;
            if (u26Var2.f411250e > 0 || !com.tencent.mm.sdk.platformtools.x8.K0(u26Var2.f411251f) || !com.tencent.mm.sdk.platformtools.x8.K0(t2VarG.E.f411252g) || !com.tencent.mm.sdk.platformtools.x8.K0(t2VarG.E.f411253h) || !com.tencent.mm.sdk.platformtools.x8.K0(t2VarG.E.f411254i) || !com.tencent.mm.sdk.platformtools.x8.K0(t2VarG.E.f411255m) || !com.tencent.mm.sdk.platformtools.x8.K0(t2VarG.E.f411256n)) {
                return true;
            }
        }
        return false;
    }

    public static boolean G(com.tencent.mm.storage.i8 i8Var) {
        return i8Var != null && i8Var.getType() == 49;
    }

    public static boolean H(com.tencent.mm.storage.i8 i8Var) {
        return i8Var != null && i8Var.getType() == 268435505;
    }

    public static boolean K(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        return i8Var.getType() == 3 || i8Var.getType() == 39 || i8Var.getType() == 13;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean L(com.tencent.mm.storage.i8 r15) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n0.L(com.tencent.mm.storage.i8):boolean");
    }

    public static boolean M(com.tencent.mm.storage.i8 i8Var) {
        if (L(i8Var)) {
            return false;
        }
        return K(i8Var);
    }

    public static boolean N(com.tencent.mm.storage.i8 i8Var) {
        return i8Var != null && i8Var.getType() == 62;
    }

    public static boolean O(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null || F(i8Var)) {
            return false;
        }
        return i8Var.getType() == 43 || i8Var.getType() == 486539313 || i8Var.getType() == 44 || i8Var.getType() == 62;
    }

    public static void R(String str, Uri uri, com.tencent.mm.storage.i8 i8Var) {
        int iIntValue = ((Integer) ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Na(i8Var).f319907d).intValue();
        if (iIntValue != 3 && iIntValue != 2) {
            ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr = v40.a.f378199d;
            ((u40.u) wVar).sa(i8Var, 4, str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryAdapter", "insert DeviceFileExtInfo, %s, %s, %s", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), str);
        v40.w wVar2 = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr2 = v40.a.f378199d;
        ((u40.u) wVar2).sa(i8Var, 1, str);
        if (uri != null) {
            ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Fa(i8Var.V0(), i8Var.getMsgId(), ContentUris.parseId(uri), 1);
        }
    }

    public static void i(Context context, List list) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        v0 v0Var = new v0(list, context);
        w0 w0Var = new w0(context);
        ((m70.g) b0Var).getClass();
        ExportFileUtil.e(context, v0Var, w0Var);
    }

    public static boolean j(Context context, com.tencent.mm.storage.i8 msg, boolean z16) throws Throwable {
        com.tencent.mm.modelimage.e0 e0Var;
        String strX;
        if (L(msg)) {
            com.tencent.mm.modelimage.e0 imgInfo = w1.v(msg);
            kotlin.jvm.internal.o.g(msg, "msg");
            kotlin.jvm.internal.o.g(imgInfo, "imgInfo");
            kotlin.jvm.internal.o.g(context, "context");
            b25.w wVar = (b25.w) b25.i0.f11408a.a(msg, imgInfo);
            long jCurrentTimeMillis = System.currentTimeMillis();
            q43.f fVarE = wVar.e();
            d53.c cVarA = wVar.a();
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            t43.a aVar = (t43.a) zVar.a((AppCompatActivity) context).d(t43.a.class);
            t43.b bVarR3 = aVar != null ? ((b25.h0) aVar).R3(wVar) : null;
            long j16 = bVarR3 != null ? bVarR3.f361411e : 0L;
            String strC = fVarE.c();
            String str = cVarA.f208200c;
            com.tencent.mm.sdk.platformtools.m2.j("C2CLiveExporter", "exportLivePhoto >> msgId: " + wVar.f11436a.getMsgId() + ", mediaLevel: " + wVar.f11438c.name() + "videoPath: " + str + ", videoSize: " + com.tencent.mm.vfs.w6.l(str) + " coverPath: " + strC + ", coverSize: " + com.tencent.mm.vfs.w6.l(strC) + " coverTimeStampMs: " + j16, null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null))), null, null, new b25.d(strC, str, j16, jCurrentTimeMillis, wVar, z16, context, null), 3, null);
            return true;
        }
        if (H(msg)) {
            strX = s(msg);
            e0Var = null;
        } else {
            if (msg == null || msg.getMsgId() == 0 || msg.C2()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "msg is null", null);
                if (z16) {
                    ExportFileUtil.i(context, context.getString(R.string.i87));
                }
                return false;
            }
            com.tencent.mm.modelimage.e0 e0VarV = w1.v(msg);
            if (e0VarV == null || e0VarV.f66876a == 0) {
                StringBuilder sb6 = new StringBuilder("doRestransmitMsg fail, msgLocalId = ");
                sb6.append(Long.valueOf(msg.getMsgId()));
                sb6.append(", imgLocalId = ");
                sb6.append(e0VarV == null ? "null" : Long.valueOf(e0VarV.f66876a));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", sb6.toString(), null);
                if (z16) {
                    ExportFileUtil.i(context, context.getString(R.string.i87));
                }
                return false;
            }
            e0Var = e0VarV;
            strX = w1.x(msg, e0VarV, false);
        }
        if (strX == null || strX.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "doRestransmitMsg fail, bigImgPath is null, msgLocalId = " + msg.getMsgId(), null);
            if (z16) {
                ExportFileUtil.i(context, context.getString(R.string.i87));
            }
            return false;
        }
        if (((HashSet) E).contains(Long.valueOf(msg.getMsgId()))) {
            strX = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(strX).field_resultFile;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        p0 p0Var = new p0(msg);
        ((m70.g) b0Var).getClass();
        Executor executor = ExportFileUtil.f68221a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExportFileUtil", "[+] Called exportImage, src: %s", strX);
        String strC2 = ExportFileUtil.c(context, strX, null, p0Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC2)) {
            if (z16) {
                ExportFileUtil.i(context, context.getString(R.string.i87));
            }
            return false;
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).B(new q0(context));
        }
        ((rd5.t0) rd5.t0.f344539d).h(new r0(strX, msg, e0Var), "MsgImgExportReport");
        yy0.x0.f440511a.b(com.tencent.mm.vfs.w6.q(strC2), nt0.s9.u(msg.G));
        return true;
    }

    public static void k(Context context, com.tencent.mm.storage.i8 i8Var, boolean z16, h1 h1Var) {
        if (context == null || i8Var == null) {
            return;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        c1 c1Var = new c1(context, i8Var, z16, h1Var);
        o0 o0Var = new o0(z16, context);
        ((m70.g) b0Var).getClass();
        ExportFileUtil.e(context, c1Var, o0Var);
    }

    public static boolean l(Context context, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        String str;
        boolean zI;
        String str2;
        if (i8Var == null) {
            if (z16) {
                ExportFileUtil.i(context, context.getString(R.string.k7a));
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryAdapter", "doExportVideo, msg is null or is clean, just return", null);
            return false;
        }
        if (i8Var.C2()) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        }
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.t2 t2VarG = aw0.m2.ya().g(i8Var.I0());
        if (t2VarG != null) {
            int iAa = com.tencent.mm.storage.d3.E4(t2VarG.h()) ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(t2VarG.h()) : 0;
            zI = t2VarG.i();
            str2 = t2VarG.S;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(106L, 216L, 1L, false);
            str = "MicroMsg.ImageGalleryAdapter";
            g0Var.c(12084, Integer.valueOf(t2VarG.f9969f), Integer.valueOf(t2VarG.f9976m * 1000), 0, 2, t2VarG.h(), Integer.valueOf(iAa), aw0.t2.c(t2VarG.g()), Long.valueOf(t2VarG.f9973j));
        } else {
            str = "MicroMsg.ImageGalleryAdapter";
            zI = false;
            str2 = null;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG2 = aw0.b3.g(str2);
        boolean zI2 = t2VarG2 != null ? t2VarG2.i() : false;
        if (!zI && !zI2) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "do export video but video had not download finish.", null);
            if (z16) {
                ExportFileUtil.i(context, context.getString(R.string.k7a));
            }
            return false;
        }
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), false);
        String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378990r, i8Var.I0(), false);
        if (zI2 && com.tencent.mm.vfs.w6.k(strCb2)) {
            strCb = strCb2;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        z0 z0Var = new z0(zI2, i8Var);
        ((m70.g) b0Var).getClass();
        String strD = ExportFileUtil.d(context, strCb, null, z0Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            if (z16) {
                ExportFileUtil.i(context, context.getString(R.string.k7a));
            }
            com.tencent.mm.sdk.platformtools.m2.s(str, "doExportVideo, export video fail, video path = " + strCb, null);
            return false;
        }
        if (z16) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
            ((rd5.t0) rd5.t0.f344539d).D(new a1(context));
        }
        yy0.x0.f440511a.b(com.tencent.mm.vfs.w6.q(strD), nt0.s9.u(i8Var.G));
        mt4.c.g(strD, context);
        ((rd5.t0) rd5.t0.f344539d).h(new b1(i8Var, strCb, t2VarG), "MsgVideoExportReport");
        return true;
    }

    public static void m(Context context, com.tencent.mm.storage.i8 i8Var, boolean z16, h1 h1Var) {
        if (context == null || i8Var == null) {
            return;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        x0 x0Var = new x0(context, i8Var, z16, h1Var);
        y0 y0Var = new y0(z16, context);
        ((m70.g) b0Var).getClass();
        ExportFileUtil.e(context, x0Var, y0Var);
    }

    public static String s(com.tencent.mm.storage.i8 i8Var) {
        String str;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null || (str = qVarU.f347459o) == null || str.length() <= 0 || (dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o)) == null) {
            return null;
        }
        return dVarO0.field_fileFullPath;
    }

    public View A(int i16) {
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "position : %s getTPVideoViewByPosition is null", Integer.valueOf(i16));
            return null;
        }
        View viewFindViewById = viewE.findViewById(R.id.p0_);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            return null;
        }
        return viewFindViewById;
    }

    public Boolean B(com.tencent.mm.storage.i8 i8Var) {
        Map map = this.f189158z;
        if (map.containsKey(i8Var)) {
            return (Boolean) map.get(i8Var);
        }
        return null;
    }

    public View D(int i16) {
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "position : %s getVideoViewByPosition is null", Integer.valueOf(i16));
            return null;
        }
        View viewFindViewById = viewE.findViewById(R.id.oy9);
        if (viewFindViewById == null) {
            viewFindViewById = viewE.findViewById(R.id.oy7);
        }
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            return null;
        }
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0083  */
    @Override // tw4.q8
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View d(int r11, android.view.View r12, android.view.ViewGroup r13) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n0.d(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public boolean J(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        if (i8Var == null || e0Var == null) {
            return false;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return com.tencent.mm.modelimage.c2.ga().h(e0Var.f66876a, p53.k1.a(i8Var), 1);
    }

    public final void P(com.tencent.mm.storage.i8 i8Var, boolean z16, int i16) {
        w1 w1Var = this.f189147o;
        gl.s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(w1Var.y(i8Var, w1Var.w(i8Var, false), false));
        b25.n0 n0Var = new b25.n0(z16, "", s9VarIa != null ? s9VarIa.field_resultFile : null);
        a25.q qVar = this.f189155w;
        qVar.getClass();
        a25.o oVarA = qVar.a(i16);
        if (oVarA != null) {
            oVarA.d(i16, n0Var);
        }
    }

    public void Q(int i16) {
        aw0.t2 t2VarN;
        r3 r3Var = this.f189149q;
        com.tencent.mm.storage.i8 i8VarY = r3Var.f188867d.y(i16);
        ga gaVarJ = r3Var.j(i16);
        if (i8VarY == null || gaVarJ == null || (t2VarN = r3Var.n(i8VarY)) == null) {
            return;
        }
        if (i8VarY.J0() == 0) {
            int i17 = t2VarN.f9972i;
            if (i17 == 113 || i17 == 111 || i17 == 112) {
                r3Var.m(t2VarN, gaVarJ);
                return;
            } else if (i17 == 198) {
                r3Var.m(t2VarN, gaVarJ);
                return;
            }
        }
        r3Var.r(i8VarY, gaVarJ);
    }

    public void S(com.tencent.mm.storage.i8 i8Var, boolean z16, int i16) {
        i1 i1Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryAdapter", "setTranslateStatus() called with: msg = [" + i8Var.getMsgId() + "], translate = [" + z16 + "], position = [" + i16 + "]", null);
        if (H(i8Var) || M(i8Var) || L(i8Var)) {
            ((HashMap) this.f189158z).put(i8Var, Boolean.valueOf(z16));
            if (H(i8Var)) {
                i1Var = i1.appimage;
            } else if (M(i8Var)) {
                i1Var = i1.image;
            } else if (L(i8Var)) {
                i1Var = i1.liveImage;
            }
            v().e(i16, i1Var, i8Var);
            Set set = E;
            if (z16) {
                ((HashSet) set).add(Long.valueOf(i8Var.getMsgId()));
                if (W(i16)) {
                    P(i8Var, z16, i16);
                    return;
                } else {
                    r(v(), i8Var, i16);
                    return;
                }
            }
            ((HashSet) set).remove(Long.valueOf(i8Var.getMsgId()));
            if (W(i16)) {
                P(i8Var, z16, i16);
            } else if (H(i8Var)) {
                q(v(), i8Var, i16);
            } else if (M(i8Var)) {
                this.f189147o.h(v(), i8Var, i16);
            }
        }
    }

    public void T(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        if (i8Var == null) {
            return;
        }
        com.tencent.mm.storage.i8 i8VarW = w();
        if (i8VarW == null || i8VarW.getMsgId() != i8Var.getMsgId()) {
            i8VarW.getClass();
            return;
        }
        long jP0 = i8Var.P0();
        C2CImgWaitingTimeStruct c2CImgWaitingTimeStruct = this.f189157y;
        if (c2CImgWaitingTimeStruct != null && (c2CImgWaitingTimeStruct.f52769f != jP0 || c2CImgWaitingTimeStruct.f52771h != z16)) {
            c2CImgWaitingTimeStruct.f52776m = c2CImgWaitingTimeStruct.i();
            c2CImgWaitingTimeStruct.f52777n = fl.b.cancel;
            c2CImgWaitingTimeStruct.k();
        }
        C2CImgWaitingTimeStruct c2CImgWaitingTimeStruct2 = new C2CImgWaitingTimeStruct();
        this.f189157y = c2CImgWaitingTimeStruct2;
        c2CImgWaitingTimeStruct2.f52775l = c2CImgWaitingTimeStruct2.i();
        C2CImgWaitingTimeStruct c2CImgWaitingTimeStruct3 = this.f189157y;
        c2CImgWaitingTimeStruct3.f52769f = jP0;
        c2CImgWaitingTimeStruct3.f52770g = i8Var.getCreateTime();
        c2CImgWaitingTimeStruct3.f52771h = z16;
        String str = this.f189152t;
        int iAa = com.tencent.mm.storage.d3.E4(str) ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str) : 2;
        C2CImgWaitingTimeStruct c2CImgWaitingTimeStruct4 = this.f189157y;
        c2CImgWaitingTimeStruct4.f52767d = c2CImgWaitingTimeStruct4.b("ChatName", str, true);
        c2CImgWaitingTimeStruct4.f52768e = iAa;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U(com.tencent.mm.storage.i8 r10, com.tencent.mm.modelimage.e0 r11, int r12, fl.b r13) {
        /*
            r9 = this;
            if (r10 != 0) goto L3
            return
        L3:
            com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct r0 = r9.f189157y
            if (r0 != 0) goto L8
            return
        L8:
            long r1 = r0.i()
            r0.f52776m = r1
            r0.f52777n = r13
            long r0 = r10.P0()
            r2 = 1
            r3 = 0
            if (r12 != r2) goto L1a
            r12 = r2
            goto L1b
        L1a:
            r12 = r3
        L1b:
            com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct r4 = r9.f189157y
            long r5 = r4.f52769f
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            java.lang.String r8 = "MicroMsg.ImageGalleryAdapter"
            if (r7 == 0) goto L44
            boolean r4 = r4.f52771h
            if (r4 == r12) goto L44
            java.lang.Long r10 = java.lang.Long.valueOf(r5)
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}
            java.lang.String r11 = "waiting img[%d] download finish but other img[%d] download finish callback don't report"
            com.tencent.mm.sdk.platformtools.m2.s(r8, r11, r10)
            com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct r10 = r9.f189157y
            fl.b r11 = fl.b.cancel
            r10.f52777n = r11
            r10.k()
            return
        L44:
            boolean r12 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            fl.b r12 = fl.b.ok
            if (r13 != r12) goto L78
            java.lang.String r10 = com.tencent.mm.ui.chatting.gallery.w1.x(r10, r11, r3)
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r11 != 0) goto L78
            long r11 = com.tencent.mm.vfs.w6.l(r10)
            com.tencent.mm.ui.chatting.gallery.w1 r13 = r9.f189147o
            r13.getClass()
            android.graphics.BitmapFactory$Options r13 = new android.graphics.BitmapFactory$Options
            r13.<init>()
            r13.inJustDecodeBounds = r2
            android.graphics.Bitmap r10 = com.tencent.mm.graphics.e.d(r10, r13)
            if (r10 == 0) goto L71
            r10.recycle()
        L71:
            int r10 = r13.outWidth
            long r2 = (long) r10
            int r10 = r13.outHeight
            long r4 = (long) r10
            goto L7c
        L78:
            r11 = 0
            r2 = r11
            r4 = r2
        L7c:
            com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct r10 = r9.f189157y
            r10.f52772i = r11
            r10.f52774k = r4
            r10.f52773j = r2
            r10.k()
            long r10 = android.os.SystemClock.elapsedRealtime()
            long r10 = r10 - r0
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct r11 = r9.f189157y
            java.lang.String r11 = r11.m()
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}
            java.lang.String r11 = "stopWaitingImg [%d] [%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r11, r10)
            r10 = 0
            r9.f189157y = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n0.U(com.tencent.mm.storage.i8, com.tencent.mm.modelimage.e0, int, fl.b):void");
    }

    public void V(int i16, boolean z16) {
        m0 m0Var = this.f189148p;
        com.tencent.mm.storage.i8 i8VarY = y(i16);
        w9 w9Var = (w9) m0Var;
        w9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "toggleVideoMenu: position=" + i16 + ",needToggle = " + z16, null);
        if (i8VarY == null) {
            return;
        }
        int iD7 = w9Var.f188867d.f189142g.D7(i8VarY.getMsgId());
        ga gaVarJ = w9Var.j(i16);
        int i17 = iD7 == 2 ? 8 : 5;
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        if (w9Var.f189498u) {
            if (w9Var.P() && z16) {
                ImageGalleryUI imageGalleryUI = w9Var.f188867d.f189142g;
                kotlin.jvm.internal.o.d(gaVarJ);
                imageGalleryUI.H8(gaVarJ.f188953c);
                w9Var.m(i8VarY);
                return;
            }
            return;
        }
        if (!kotlinx.coroutines.y0.h(w9Var.f189490m)) {
            w9Var.f189490m = kotlinx.coroutines.y0.b();
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8VarY.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        if (t2VarG == null || aw0.b3.w(i8VarY)) {
            return;
        }
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarJ != null ? gaVarJ.f188966p : null;
        d74.d dVar = w3Var instanceof d74.d ? (d74.d) w3Var : null;
        if (dVar == null) {
            return;
        }
        if (!w9Var.P()) {
            dVar.pause();
            w9Var.L(gaVarJ, true);
            gaVarJ.d();
            gaVarJ.f(gaVarJ.f188965o, 8);
            w9Var.f188867d.f189142g.V8(true);
        }
        kotlinx.coroutines.x0 x0Var = w9Var.f189490m;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new q9(w9Var, gaVarJ, i8VarY, iD7, dVar, t2VarG, i17, null), 2, null);
    }

    public boolean W(int i16) {
        return L(y(i16));
    }

    public void X(int i16, boolean z16) {
        w1 w1Var = this.f189147o;
        w1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "viewHdImg, pos = " + i16, null);
        com.tencent.mm.storage.i8 i8VarY = w1Var.f188867d.y(i16);
        if (i8VarY == null || i8VarY.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "msg is null", null);
            return;
        }
        if (!M(i8VarY)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "not img can't download hd", null);
            return;
        }
        com.tencent.mm.modelimage.e0 e0VarW = w1Var.w(i8VarY, true);
        if (e0VarW == null || e0VarW.f66876a == 0) {
            StringBuilder sb6 = new StringBuilder("viewHdImg fail, msgLocalId = ");
            sb6.append(Long.valueOf(i8VarY.getMsgId()));
            sb6.append(", imgLocalId = ");
            sb6.append(e0VarW == null ? "null" : Long.valueOf(e0VarW.f66876a));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", sb6.toString(), null);
            return;
        }
        if (z16) {
            ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        } else {
            w1Var.E(i8VarY, 3);
            if (w1Var.j(i16) != null) {
                w1Var.m(w1Var.j(i16), i8VarY, e0VarW, true, false, i16);
            }
        }
        n0 n0Var = w1Var.f188867d;
        if (n0Var != null) {
            n0Var.T(i8VarY, true);
        }
        if (!z16) {
            ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ca(i8VarY.getMsgId(), i8VarY.V0(), 2);
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.c2.ga().b(e0VarW.f66876a, p53.k1.a(i8VarY), 1, Integer.valueOf(i16), R.drawable.bzt, w1Var, 0, false);
        } else {
            ha haVarA = ha.a();
            haVarA.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageHDDownloadAndSaveMgr", "[oreh download_and_save] startScene, msgLoacalID:%d", Long.valueOf(i8VarY.getMsgId()));
            haVarA.f189009d.add(p53.k1.a(i8VarY));
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.c2.ga().b(e0VarW.f66876a, p53.k1.a(i8VarY), 1, Integer.valueOf(i16), R.drawable.bzt, haVarA, 0, false);
        }
    }

    @Override // tw4.q8
    public boolean a() {
        return this.f189153u;
    }

    @Override // tw4.q8
    public int b() {
        return g1.f188928o - this.f189143h.f188933e;
    }

    @Override // tw4.q8
    public MultiTouchImageView c(int i16, boolean z16) {
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "position : %s getMultiTouchImageViewByPosition is null", Integer.valueOf(i16));
            return null;
        }
        if (W(i16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryAdapter", "position : %s getMultiTouchImageViewByPosition null , useMultiLayer", Integer.valueOf(i16));
            return null;
        }
        View viewFindViewById = viewE.findViewById(R.id.h88);
        if (viewFindViewById == null || (z16 && viewFindViewById.getVisibility() == 8)) {
            return null;
        }
        return (MultiTouchImageView) viewFindViewById;
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        viewGroup.removeView((View) obj);
        t2 t2Var = this.f189154v;
        if (t2Var != null) {
            t2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "destroyItem: " + i16, null);
            t2Var.f189351b.remove(i16);
        }
        super.destroyItem(viewGroup, i16, obj);
    }

    @Override // tw4.q8
    public WxImageView f(int i16, boolean z16) {
        View viewE = e(i16);
        if (viewE == null) {
            return null;
        }
        if (W(i16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryAdapter", "position : %s getWxImageViewByPosition null , useMultiLayer", Integer.valueOf(i16));
            return null;
        }
        View viewFindViewById = viewE.findViewById(R.id.pr8);
        if (viewFindViewById == null || (z16 && viewFindViewById.getVisibility() == 8)) {
            return null;
        }
        return (WxImageView) viewFindViewById;
    }

    @Override // tw4.q8
    public int g() {
        int i16 = g1.f188928o;
        g1 g1Var = this.f189143h;
        return ((i16 - g1Var.f188933e) + g1Var.f188931c) - 1;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        g1 g1Var = this.f189143h;
        return (g1Var.f188931c - g1Var.f188933e) + g1.f188928o + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(com.tencent.mm.storage.i8 r25) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n0.n(com.tencent.mm.storage.i8):void");
    }

    @Override // androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    public void o(int i16) {
        com.tencent.mm.storage.i8 i8VarY = y(i16);
        int iOrdinal = C(i8VarY).ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            p(i8VarY);
            return;
        }
        if (iOrdinal != 4) {
            n(i8VarY);
            return;
        }
        String strS = s(i8VarY);
        Intent intent = new Intent(this.f189142g, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_File_Name", strS);
        intent.putExtra("Retr_Msg_Id", i8VarY.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8VarY.V0());
        intent.putExtra("Retr_Msg_Type", 16);
        intent.putExtra("Retr_Msg_content", i8VarY.j());
        intent.putExtra("Retr_Compress_Type", 0);
        intent.putExtra("ForwardParams_ReportFromScene", 9);
        ImageGalleryUI imageGalleryUI = this.f189142g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(imageGalleryUI, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryAdapter", "doRestransmitAppImg", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        imageGalleryUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(imageGalleryUI, "com/tencent/mm/ui/chatting/gallery/ImageGalleryAdapter", "doRestransmitAppImg", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
    }

    public void p(com.tencent.mm.storage.i8 i8Var) {
        boolean zF = nt0.n8.b().F();
        ImageGalleryUI imageGalleryUI = this.f189142g;
        if (!zF) {
            tw4.u7.k(imageGalleryUI, null);
            return;
        }
        if (i8Var.P2()) {
            rn0.g1 g1VarR = m0.r(i8Var);
            if (g1VarR == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "doRestransmitVideo mpShareVideoInfo should not be null", null);
                return;
            }
            if (imageGalleryUI.f188659m == null) {
                imageGalleryUI.f188659m = new com.tencent.mm.plugin.webview.ui.tools.media.n0();
            }
            imageGalleryUI.f188659m.f175745a = g1VarR;
            boolean z16 = this.f189151s;
            g1VarR.f347282y = imageGalleryUI.f188711z.f189211m;
            com.tencent.mm.plugin.webview.ui.tools.media.j0.f175731a.b(imageGalleryUI, g1VarR.f399818h, "", g1VarR.f399817g, g1VarR.f399822o, z16 ? 1 : 0);
            return;
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "videoInfo should not be null", null);
            return;
        }
        Intent intent = new Intent(imageGalleryUI, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_length", t2VarG.f9976m);
        intent.putExtra("Retr_File_Name", i8Var.I0());
        intent.putExtra("Retr_video_isexport", t2VarG.f9983t);
        intent.putExtra("Retr_Msg_Type", N(i8Var) ? 11 : 1);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_From", "gallery");
        intent.putExtra("ForwardParams_ReportFromScene", 9);
        ImageGalleryUI imageGalleryUI2 = this.f189142g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(imageGalleryUI2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryAdapter", "doRestransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        imageGalleryUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(imageGalleryUI2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryAdapter", "doRestransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
    }

    public final void q(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        Bitmap bitmapDa;
        gaVar.f(gaVar.C, 0);
        gaVar.f(gaVar.f188971u, 8);
        ProgressBar progressBar = gaVar.f188975y;
        gaVar.f(progressBar, 8);
        gaVar.f(gaVar.f188976z, 8);
        gaVar.f(gaVar.f188967q, 8);
        String strS = s(i8Var);
        try {
            bitmapDa = yy0.w0.c(strS);
        } catch (OutOfMemoryError unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryAdapter", "[tomys] Oops, app img [%s] is too large, use resample version.", strS);
            Runtime.getRuntime().gc();
            Runtime.getRuntime().runFinalization();
            bitmapDa = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da(strS);
        }
        if (bitmapDa == null) {
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            r20.e eVar = (r20.e) fVar;
            bitmapDa = eVar.da(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true));
            gaVar.f(progressBar, 0);
            new com.tencent.mm.sdk.platformtools.q3().post(new t0(this, i8Var, gaVar, strS));
        }
        MultiTouchImageView multiTouchImageView = gaVar.C;
        if (bitmapDa != null) {
            multiTouchImageView.setEnableHorLongBmpMode(false);
            int width = bitmapDa.getWidth();
            int height = bitmapDa.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
            multiTouchImageView.setImageBitmap(bitmapDa);
            multiTouchImageView.invalidate();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryAdapter", "get image fail", null);
        multiTouchImageView.setVisibility(8);
        gaVar.b();
        gaVar.f188976z.setVisibility(0);
        gaVar.b();
        gaVar.B.setImageResource(R.raw.image_download_fail_icon);
        gaVar.b();
        gaVar.A.setText(this.f189142g.getString(R.string.g0_));
    }

    public void r(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        String strY;
        if (H(i8Var)) {
            strY = s(i8Var);
        } else {
            if (!M(i8Var)) {
                return;
            }
            w1 w1Var = this.f189147o;
            strY = w1Var.y(i8Var, w1Var.w(i8Var, false), false);
        }
        gl.s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(strY);
        String str = s9VarIa != null ? s9VarIa.field_resultFile : null;
        gaVar.f(gaVar.C, 0);
        gaVar.f(gaVar.f188971u, 8);
        gaVar.f(gaVar.f188975y, 8);
        gaVar.f(gaVar.f188976z, 8);
        gaVar.f(gaVar.f188967q, 8);
        Bitmap bitmapDa = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da(str);
        MultiTouchImageView multiTouchImageView = gaVar.C;
        if (bitmapDa == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryAdapter", "get image fail", null);
            multiTouchImageView.setImageResource(R.raw.download_image_icon);
            return;
        }
        multiTouchImageView.setEnableHorLongBmpMode(false);
        int width = bitmapDa.getWidth();
        int height = bitmapDa.getHeight();
        multiTouchImageView.f186055o = width;
        multiTouchImageView.f186056p = height;
        multiTouchImageView.setImageBitmap(bitmapDa);
        multiTouchImageView.invalidate();
    }

    public int t(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        if (i8Var.J0() == 1) {
            if (e0Var.j()) {
                ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
                com.tencent.mm.modelimage.e0 e0VarD = com.tencent.mm.modelimage.f0.d(e0Var);
                if (e0VarD != null && e0VarD.f66876a > 0 && e0VarD.k()) {
                    if (com.tencent.mm.vfs.w6.k(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378982g, e0VarD.f66880e, "", ""))) {
                        return 1;
                    }
                }
            }
            return 0;
        }
        if (e0Var.k() && e0Var.j()) {
            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarD2 = com.tencent.mm.modelimage.f0.d(e0Var);
            String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378982g, e0VarD2.f66880e, "", "");
            if (e0VarD2.f66876a > 0 && e0VarD2.k() && com.tencent.mm.vfs.w6.k(strBa)) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.ui.chatting.gallery.ta u() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n0.u():com.tencent.mm.ui.chatting.gallery.ta");
    }

    public ga v() {
        ImageGalleryUI imageGalleryUI = this.f189142g;
        ga gaVarJ = this.f189147o.j(imageGalleryUI.A7());
        if (gaVarJ == null) {
            gaVarJ = this.f189148p.j(imageGalleryUI.A7());
        }
        return gaVarJ == null ? this.f189149q.j(imageGalleryUI.A7()) : gaVarJ;
    }

    public com.tencent.mm.storage.i8 w() {
        return y(this.f189142g.A7());
    }

    public com.tencent.mm.modelimage.e0 x(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        return this.f189147o.w(i8Var, z16);
    }

    public com.tencent.mm.storage.i8 y(int i16) {
        return this.f189143h.b(i16);
    }
}
