package com.tencent.mm.plugin.sns.model;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.QDisFadeImageView;
import com.tencent.mm.ui.widget.QFadeImageView;
import com.tencent.mm.ui.widget.QImageView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.q84;

/* loaded from: classes4.dex */
public class i1 implements cw3.g0 {

    /* renamed from: y */
    public static int f154482y;

    /* renamed from: c */
    public final mn0.h f154485c;

    /* renamed from: d */
    public w5 f154486d;

    /* renamed from: g */
    public final LinkedList f154489g;

    /* renamed from: h */
    public boolean f154490h;

    /* renamed from: i */
    public final CopyOnWriteArraySet f154491i;

    /* renamed from: j */
    public final HashMap f154492j;

    /* renamed from: k */
    public com.tencent.mm.plugin.sns.ui.y4 f154493k;

    /* renamed from: l */
    public h0 f154494l;

    /* renamed from: m */
    public boolean f154495m;

    /* renamed from: n */
    public long f154496n;

    /* renamed from: o */
    public long f154497o;

    /* renamed from: p */
    public int f154498p;

    /* renamed from: q */
    public int f154499q;

    /* renamed from: r */
    public final HashMap f154500r;

    /* renamed from: s */
    public final HashMap f154501s;

    /* renamed from: t */
    public final HashMap f154502t;

    /* renamed from: u */
    public int f154503u;

    /* renamed from: v */
    public int f154504v;

    /* renamed from: w */
    public final HashMap f154505w;

    /* renamed from: x */
    public final Set f154506x;

    /* renamed from: a */
    public long f154483a = 0;

    /* renamed from: b */
    public long f154484b = 0;

    /* renamed from: e */
    public final Map f154487e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Map f154488f = new ConcurrentHashMap();

    public i1() {
        new ConcurrentHashMap();
        this.f154489g = new LinkedList();
        this.f154490h = false;
        this.f154491i = new CopyOnWriteArraySet();
        this.f154492j = new HashMap();
        this.f154495m = true;
        this.f154496n = 0L;
        this.f154497o = 0L;
        this.f154498p = 0;
        this.f154499q = 0;
        this.f154500r = new HashMap();
        this.f154501s = new HashMap();
        this.f154502t = new HashMap();
        this.f154503u = 0;
        this.f154504v = 0;
        this.f154505w = new HashMap();
        this.f154506x = new HashSet();
        mn0.h.f305940j.put(com.tencent.mm.memory.r.class, new p1(this));
        int largeMemoryClass = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "BitmapPool %dMB", Integer.valueOf(largeMemoryClass));
        this.f154485c = new mn0.h(largeMemoryClass > 256 ? 62914560 : 31457280, new q1(this), i1.class);
        SnsMethodCalculate.markStartTimeMs("resetSnsBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f154486d = new w5(4, new r1(this));
        SnsMethodCalculate.markEndTimeMs("resetSnsBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public static /* synthetic */ w5 a(i1 i1Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w5 w5Var = i1Var.f154486d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return w5Var;
    }

    public static /* synthetic */ void b(i1 i1Var, Object obj, String str, boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1Var.v0(obj, str, z16, i16, i17, i18, i19);
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(com.tencent.mm.plugin.sns.model.i1 r23, int r24, wq4.q84 r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.c(com.tencent.mm.plugin.sns.model.i1, int, wq4.q84, boolean):boolean");
    }

    public static /* synthetic */ LinkedList d(i1 i1Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        LinkedList linkedList = i1Var.f154489g;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return linkedList;
    }

    public static String l(q84 q84Var) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("getExistSnsDirectPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String strU = u(q84Var);
        if (com.tencent.mm.vfs.w6.k(strU)) {
            SnsMethodCalculate.markEndTimeMs("getExistSnsDirectPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return strU;
        }
        String strQ = q(q84Var);
        if (com.tencent.mm.vfs.w6.k(strQ)) {
            SnsMethodCalculate.markEndTimeMs("getExistSnsDirectPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return strQ;
        }
        String strR = r(q84Var);
        SnsMethodCalculate.markEndTimeMs("getExistSnsDirectPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return strR;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String q(wq4.q84 r6) {
        /*
            java.lang.String r0 = "getSnsDirectHdPath"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.LazyerImageLoader2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r6 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            r6 = 0
            return r6
        Le:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "pre_temp_sns_pic"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ma()
            r2.append(r3)
            java.lang.String r6 = r6.f408099d
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            goto Lb4
        L30:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "Locall_path"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r4 = r6.f408099d
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.f6.d(r3, r4)
            r2.append(r3)
            java.lang.String r3 = pw3.x0.Y(r6)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            boolean r3 = com.tencent.mm.vfs.w6.k(r2)
            if (r3 != 0) goto L81
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r5 = r6.f408099d
            java.lang.String r4 = com.tencent.mm.plugin.sns.model.f6.d(r4, r5)
            r3.append(r4)
            java.lang.String r6 = pw3.x0.W(r6)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            boolean r3 = com.tencent.mm.vfs.w6.k(r6)
            if (r3 == 0) goto L81
            goto Lb4
        L81:
            r6 = r2
            goto Lb4
        L83:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "pre_temp_extend_pic"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L97
            java.lang.String r6 = r6.f408099d
            r2 = 19
            java.lang.String r6 = r6.substring(r2)
            goto Lb4
        L97:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r4 = r6.f408099d
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.f6.d(r3, r4)
            r2.append(r3)
            java.lang.String r6 = pw3.x0.P(r6)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
        Lb4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.q(wq4.q84):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String r(wq4.q84 r9) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.r(wq4.q84):java.lang.String");
    }

    public static String t(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsDirectThumbPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String str = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
        SnsMethodCalculate.markEndTimeMs("getSnsDirectThumbPath", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String u(wq4.q84 r6) {
        /*
            java.lang.String r0 = "getSnsDirectUhdPath"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.LazyerImageLoader2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r6 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            r6 = 0
            return r6
        Le:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "pre_temp_sns_pic"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ma()
            r2.append(r3)
            java.lang.String r6 = r6.f408099d
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            goto Lb4
        L30:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "Locall_path"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r4 = r6.f408099d
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.f6.d(r3, r4)
            r2.append(r3)
            java.lang.String r3 = pw3.x0.Y(r6)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            boolean r3 = com.tencent.mm.vfs.w6.k(r2)
            if (r3 != 0) goto L81
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r5 = r6.f408099d
            java.lang.String r4 = com.tencent.mm.plugin.sns.model.f6.d(r4, r5)
            r3.append(r4)
            java.lang.String r6 = pw3.x0.W(r6)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            boolean r3 = com.tencent.mm.vfs.w6.k(r6)
            if (r3 == 0) goto L81
            goto Lb4
        L81:
            r6 = r2
            goto Lb4
        L83:
            java.lang.String r2 = r6.f408099d
            java.lang.String r3 = "pre_temp_extend_pic"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L97
            java.lang.String r6 = r6.f408099d
            r2 = 19
            java.lang.String r6 = r6.substring(r2)
            goto Lb4
        L97:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r4 = r6.f408099d
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.f6.d(r3, r4)
            r2.append(r3)
            java.lang.String r6 = pw3.x0.f0(r6)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
        Lb4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.u(wq4.q84):java.lang.String");
    }

    public boolean A(q84 q84Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("isFileExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str = q84Var.f408099d) == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("isFileExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        if (com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.g0(q84Var))) {
            SnsMethodCalculate.markEndTimeMs("isFileExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var))) {
            SnsMethodCalculate.markEndTimeMs("isFileExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        boolean zG = pw3.x0.g((com.tencent.mm.memory.r) this.f154485c.get(pw3.x0.y(1, q84Var.f408099d)));
        SnsMethodCalculate.markEndTimeMs("isFileExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zG;
    }

    public boolean B(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isHidePlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (!map.containsKey(q84Var.f408099d)) {
            SnsMethodCalculate.markEndTimeMs("isHidePlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        if (((Integer) map.get(q84Var.f408099d)).intValue() == 2) {
            SnsMethodCalculate.markEndTimeMs("isHidePlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isHidePlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public boolean C(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isLoadBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (!map.containsKey(q84Var.f408099d)) {
            SnsMethodCalculate.markEndTimeMs("isLoadBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        if (((Integer) map.get(q84Var.f408099d)).intValue() == 3) {
            SnsMethodCalculate.markEndTimeMs("isLoadBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isLoadBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public boolean D(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isMediaSightExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        if (com.tencent.mm.vfs.w6.k(strD + pw3.x0.T(q84Var))) {
            SnsMethodCalculate.markEndTimeMs("isMediaSightExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (com.tencent.mm.vfs.w6.k(strD + pw3.x0.a0(q84Var)) && !x8.K0(q84Var.f408099d) && q84Var.f408099d.startsWith("Locall_path")) {
            SnsMethodCalculate.markEndTimeMs("isMediaSightExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isMediaSightExist", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("isRun", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        boolean z16 = this.f154495m;
        SnsMethodCalculate.markEndTimeMs("isRun", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return z16;
    }

    public boolean F(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (!map.containsKey(q84Var.f408099d)) {
            SnsMethodCalculate.markEndTimeMs("isShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        if (((Integer) map.get(q84Var.f408099d)).intValue() == 1) {
            SnsMethodCalculate.markEndTimeMs("isShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public final boolean G(String str, int i16) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("parseInfoXml", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        Map mapC = da.c(str, "SightDownloadControl", null);
        if (mapC == null || mapC.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("parseInfoXml", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (i16 == 1) {
            z16 = x8.O((String) mapC.get(".SightDownloadControl.G3PlusAutoDownload"), 0) == 1;
            SnsMethodCalculate.markEndTimeMs("parseInfoXml", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return z16;
        }
        z16 = x8.O((String) mapC.get(".SightDownloadControl.WifiAutoDownload"), 0) == 1;
        SnsMethodCalculate.markEndTimeMs("parseInfoXml", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return z16;
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LazyerImageLoader2", "%s download queue set pause", "[image-flow]");
        this.f154495m = false;
        m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0VarZb.f154688i = false;
        m0VarZb.p();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public String I(SnsInfo snsInfo, q84 q84Var, com.tencent.mm.storage.w6 w6Var, boolean z16, String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (F(q84Var)) {
            SnsMethodCalculate.markEndTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return "";
        }
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        String strT = pw3.x0.T(q84Var);
        if (com.tencent.mm.vfs.w6.k(strD + strT)) {
            String str3 = strD + strT;
            SnsMethodCalculate.markEndTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return str3;
        }
        if (com.tencent.mm.vfs.w6.k(strD + pw3.x0.a0(q84Var)) && (str2 = q84Var.f408099d) != null && str2.startsWith("Locall_path")) {
            String str4 = strD + pw3.x0.a0(q84Var);
            SnsMethodCalculate.markEndTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return str4;
        }
        if (!this.f154495m) {
            SnsMethodCalculate.markEndTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "push sight loader " + q84Var.f408099d + " url: " + q84Var.f408102g, null);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "do no auto download sns sight.", null);
        } else if (v(snsInfo) == 5) {
            l4.sd().postDelayed(new y1(this, q84Var, w6Var, str), 0L);
        }
        SnsMethodCalculate.markEndTimeMs("pushSightLoader", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return "";
    }

    public boolean J(int i16, q84 q84Var, com.tencent.mm.storage.w6 w6Var, String str) {
        SnsMethodCalculate.markStartTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        boolean z16 = q84Var.N;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "pushToImageLoaderUi snsid:%s, isRun:%s isAd:%b mediaId:%s", str, Boolean.valueOf(this.f154495m), Boolean.valueOf(z16), q84Var.f408099d);
        if (this.f154495m || z16) {
            l4.rd().execute(new x1(this, q84Var, i16, w6Var, str));
            SnsMethodCalculate.markEndTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (!x8.K0(q84Var.f408099d)) {
            l4.Zb().y(q84Var.f408099d);
        }
        String mediaId = q84Var.f408099d;
        gx3.r0 r0Var = gx3.r0.f256900a;
        SnsMethodCalculate.markStartTimeMs("cancelImageLoadByFling", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("SnsImageLoadReporter", new gx3.w(mediaId));
        SnsMethodCalculate.markEndTimeMs("cancelImageLoadByFling", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        SnsMethodCalculate.markEndTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public boolean K(String str, com.tencent.mm.memory.r rVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("putCacheUI", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        M(i16 + "-" + str, rVar);
        SnsMethodCalculate.markEndTimeMs("putCacheUI", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public boolean L(String str, String str2) {
        Object obj;
        SnsMethodCalculate.markStartTimeMs("putSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs("cleanLoadBarState", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (map.containsKey(str) && 3 == ((Integer) map.get(str)).intValue()) {
            map.remove(str);
        }
        SnsMethodCalculate.markEndTimeMs("cleanLoadBarState", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        String strY = pw3.x0.y(1, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "TimeLineAdPreloadHelper, download video complete, mediaId=" + str + ", path=" + str2, null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.f154488f).get(strY);
        qu3.a0 a0Var = new qu3.a0(str, str2, qu3.y.f340401f);
        qu3.h0 h0Var = qu3.h0.f340312a;
        SnsMethodCalculate.markStartTimeMs("setVideoDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        Set set = qu3.h0.f340316e;
        synchronized (set) {
            try {
                if (set.contains(str)) {
                    ((kotlinx.coroutines.flow.g3) qu3.h0.c(str)).i(a0Var);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setVideoDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setVideoDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        if (copyOnWriteArrayList == null) {
            SnsMethodCalculate.markEndTimeMs("putSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            b2 b2Var = (b2) ((WeakReference) it.next()).get();
            if (b2Var != null && b2Var.f154279d && strY != null) {
                SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                if (strY.equals(b2Var.f154276a)) {
                    WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) this.f154487e).get(Integer.valueOf(b2Var.a()));
                    if (weakReference != null && (obj = weakReference.get()) != null) {
                        if (obj instanceof com.tencent.mm.plugin.sight.decode.model.a) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "download fin set sight %s %s", str, str2);
                            com.tencent.mm.plugin.sight.decode.model.a aVar = (com.tencent.mm.plugin.sight.decode.model.a) obj;
                            if (aVar.getTagObject() instanceof f9) {
                                f9 f9Var = (f9) aVar.getTagObject();
                                if (f9Var == null) {
                                    aVar.c(str2, !this.f154495m, 0);
                                } else if (com.tencent.mm.vfs.w6.k(str2)) {
                                    aVar.c(str2, !this.f154495m, f9Var.f158532c);
                                    aVar.setPosition(f9Var.f158532c);
                                    f9Var.f158539j.setVisibility(8);
                                    f9Var.f158538i.setVisibility(8);
                                    f9Var.f158540k.setVisibility(8);
                                    f(str);
                                } else {
                                    R(str);
                                    f9Var.f158539j.setVisibility(8);
                                    f9Var.f158538i.setImageResource(R.drawable.brn);
                                    f9Var.f158538i.setVisibility(0);
                                }
                            }
                        } else if (obj instanceof SnsAdTimelineVideoView) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "SnsAdTimelineVideoView, download fin set sight %s %s", str, str2);
                            SnsAdTimelineVideoView snsAdTimelineVideoView = (SnsAdTimelineVideoView) obj;
                            if (snsAdTimelineVideoView.getTag() instanceof f9) {
                                f9 f9Var2 = (f9) snsAdTimelineVideoView.getTag();
                                if (f9Var2 == null) {
                                    snsAdTimelineVideoView.setVideoPath(str2);
                                    snsAdTimelineVideoView.setShouldPlayWhenPrepared(true);
                                } else if (com.tencent.mm.vfs.w6.k(str2)) {
                                    snsAdTimelineVideoView.setVideoPath(str2);
                                    snsAdTimelineVideoView.setShouldPlayWhenPrepared(true);
                                    f9Var2.f158539j.setVisibility(8);
                                    f9Var2.f158538i.setVisibility(8);
                                    f9Var2.f158540k.setVisibility(8);
                                    f(str);
                                } else {
                                    R(str);
                                    f9Var2.f158539j.setVisibility(8);
                                    f9Var2.f158538i.setImageResource(R.drawable.brn);
                                    f9Var2.f158538i.setVisibility(0);
                                }
                            }
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("putSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public boolean M(String str, com.tencent.mm.memory.r rVar) {
        SnsMethodCalculate.markStartTimeMs("putThumbCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (rVar != null && str != null) {
            this.f154485c.put(str, rVar);
            qu3.h0.e(str, new qu3.z(str, new WeakReference(rVar), qu3.y.f340401f));
        }
        SnsMethodCalculate.markEndTimeMs("putThumbCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public final void N(String str, q84 q84Var, String str2, com.tencent.mm.storage.w6 w6Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("recordStartLoadImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs("getRequestTypeFromMedia", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int i16 = q84Var.f408100e == 6 ? 5 : 1;
        SnsMethodCalculate.markEndTimeMs("getRequestTypeFromMedia", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (z16) {
            i16 = 9;
        }
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LazyerImageLoader2", "recordStartLoadImage:%s, cacheName:%s, fromScene:%s", q84Var.f408099d, str2, w6Var.f183870a);
        gx3.r0.p(str, q84Var.f408099d, i16, w6Var.f183870a, true, q84Var.N);
        SnsMethodCalculate.markEndTimeMs("recordStartLoadImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void O(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("removeImageFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        Map map = this.f154487e;
        ((ConcurrentHashMap) map).size();
        LinkedList linkedList = new LinkedList();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f154491i;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            b2 b2Var = (b2) it.next();
            if (P(activity.getWindow().getDecorView(), b2Var.a())) {
                linkedList.add(Integer.valueOf(b2Var.a()));
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Integer) it5.next()).intValue();
            ((ConcurrentHashMap) map).remove(Integer.valueOf(iIntValue));
            Iterator it6 = copyOnWriteArraySet.iterator();
            while (true) {
                if (it6.hasNext()) {
                    b2 b2Var2 = (b2) it6.next();
                    if (b2Var2.a() == iIntValue) {
                        copyOnWriteArraySet.remove(b2Var2);
                        break;
                    }
                }
            }
        }
        linkedList.clear();
        Iterator it7 = copyOnWriteArraySet.iterator();
        while (it7.hasNext()) {
            b2 b2Var3 = (b2) it7.next();
            if (b2Var3.f154278c == activity.hashCode()) {
                linkedList.add(Integer.valueOf(b2Var3.a()));
            }
        }
        Iterator it8 = linkedList.iterator();
        while (it8.hasNext()) {
            int iIntValue2 = ((Integer) it8.next()).intValue();
            ((ConcurrentHashMap) map).remove(Integer.valueOf(iIntValue2));
            Iterator it9 = copyOnWriteArraySet.iterator();
            while (true) {
                if (it9.hasNext()) {
                    b2 b2Var4 = (b2) it9.next();
                    if (b2Var4.a() == iIntValue2) {
                        copyOnWriteArraySet.remove(b2Var4);
                        break;
                    }
                }
            }
        }
        this.f154486d.a();
        ((ConcurrentHashMap) map).size();
        SnsMethodCalculate.markEndTimeMs("removeImageFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public final boolean P(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("removeImageIvInParis", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (view.hashCode() == i16) {
            SnsMethodCalculate.markEndTimeMs("removeImageIvInParis", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            do {
                childCount--;
                if (childCount >= 0) {
                }
            } while (!P(viewGroup.getChildAt(childCount), i16));
            SnsMethodCalculate.markEndTimeMs("removeImageIvInParis", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("removeImageIvInParis", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }

    public void Q(View view) {
        SnsMethodCalculate.markStartTimeMs("removeImageViewFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(null);
            SnsMethodCalculate.markEndTimeMs("removeImageViewFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else if (!(view instanceof QImageView)) {
            SnsMethodCalculate.markEndTimeMs("removeImageViewFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else {
            ((QImageView) view).setImageBitmap(null);
            SnsMethodCalculate.markEndTimeMs("removeImageViewFromCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
    }

    public void R(String str) {
        SnsMethodCalculate.markStartTimeMs("setError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f154492j.put(str, 4);
        SnsMethodCalculate.markEndTimeMs("setError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public final void S(Object obj, String str, com.tencent.mm.memory.r rVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setImageDrawable", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("setImageDrawable", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        if (rVar != null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LazyerImageLoader2", "setImageDrawable %s %s %s", obj, str, rVar + " " + rVar.f64962d);
        }
        long jC = 0;
        if (obj instanceof QFadeImageView) {
            final QFadeImageView qFadeImageView = (QFadeImageView) obj;
            Drawable drawable = qFadeImageView.getDrawable();
            if (!x8.K0(qFadeImageView.getImageKey()) && qFadeImageView.getImageKey().equals(str)) {
                jC = qFadeImageView.getStartTimeMillis();
            }
            if (drawable != null && (drawable instanceof p5)) {
                jC = ((p5) drawable).c();
            }
            final p5 p5Var = new p5(str, rVar, jC);
            qFadeImageView.H = p5Var.c();
            qFadeImageView.I = str;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                qFadeImageView.setImageDrawable(p5Var);
                p5Var.invalidateSelf();
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        SnsMethodCalculate.markStartTimeMs("lambda$setImageDrawable$0", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        QFadeImageView qFadeImageView2 = qFadeImageView;
                        p5 p5Var2 = p5Var;
                        qFadeImageView2.setImageDrawable(p5Var2);
                        p5Var2.invalidateSelf();
                        SnsMethodCalculate.markEndTimeMs("lambda$setImageDrawable$0", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                });
            }
        } else if (obj instanceof QDisFadeImageView) {
            final QDisFadeImageView qDisFadeImageView = (QDisFadeImageView) obj;
            final pn0.a aVar = new pn0.a(str, rVar);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                qDisFadeImageView.setImageDrawable(aVar);
                aVar.invalidateSelf();
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        SnsMethodCalculate.markStartTimeMs("lambda$setImageDrawable$1", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        QDisFadeImageView qDisFadeImageView2 = qDisFadeImageView;
                        pn0.a aVar2 = aVar;
                        qDisFadeImageView2.setImageDrawable(aVar2);
                        aVar2.invalidateSelf();
                        SnsMethodCalculate.markEndTimeMs("lambda$setImageDrawable$1", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                });
            }
        } else if (obj instanceof ImageView) {
            final ImageView imageView = (ImageView) obj;
            Drawable drawable2 = imageView.getDrawable();
            final p5 p5Var2 = (drawable2 == null || !(drawable2 instanceof p5)) ? new p5(str, rVar, 0L) : new p5(str, rVar, ((p5) drawable2).c());
            if (Looper.myLooper() == Looper.getMainLooper()) {
                imageView.setImageDrawable(p5Var2);
                p5Var2.invalidateSelf();
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$d
                    @Override // java.lang.Runnable
                    public final void run() {
                        SnsMethodCalculate.markStartTimeMs("lambda$setImageDrawable$2", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        ImageView imageView2 = imageView;
                        p5 p5Var3 = p5Var2;
                        imageView2.setImageDrawable(p5Var3);
                        p5Var3.invalidateSelf();
                        SnsMethodCalculate.markEndTimeMs("lambda$setImageDrawable$2", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                });
            }
        } else if (obj instanceof com.tencent.mm.plugin.sight.decode.model.a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "update sight thumb " + str, null);
            if (obj instanceof SightPlayImageView) {
                final SightPlayImageView sightPlayImageView = (SightPlayImageView) obj;
                Drawable drawable3 = sightPlayImageView.getDrawable();
                final p5 p5Var3 = (drawable3 == null || !(drawable3 instanceof p5)) ? new p5(str, rVar, 0L) : new p5(str, rVar, ((p5) drawable3).c());
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    sightPlayImageView.setImageDrawable(p5Var3);
                    p5Var3.invalidateSelf();
                } else {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$e
                        @Override // java.lang.Runnable
                        public final void run() {
                            SnsMethodCalculate.markStartTimeMs("lambda$setImageDrawable$3", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                            SightPlayImageView sightPlayImageView2 = sightPlayImageView;
                            p5 p5Var4 = p5Var3;
                            sightPlayImageView2.setImageDrawable(p5Var4);
                            p5Var4.invalidateSelf();
                            SnsMethodCalculate.markEndTimeMs("lambda$setImageDrawable$3", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        }
                    });
                }
            }
        } else if (obj instanceof SnsAdTimelineVideoView) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "SnsAdTimelineVideoView, setImageDrawable, key=" + str, null);
            final SnsAdTimelineVideoView snsAdTimelineVideoView = (SnsAdTimelineVideoView) obj;
            Drawable thumbDrawable = snsAdTimelineVideoView.getThumbDrawable();
            final p5 p5Var4 = (thumbDrawable == null || !(thumbDrawable instanceof p5)) ? new p5(str, rVar, 0L) : new p5(str, rVar, ((p5) thumbDrawable).c());
            if (Looper.myLooper() == Looper.getMainLooper()) {
                snsAdTimelineVideoView.setThumbDrawable(p5Var4);
                p5Var4.invalidateSelf();
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$f
                    @Override // java.lang.Runnable
                    public final void run() {
                        SnsMethodCalculate.markStartTimeMs("lambda$setImageDrawable$4", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        SnsAdTimelineVideoView snsAdTimelineVideoView2 = snsAdTimelineVideoView;
                        p5 p5Var5 = p5Var4;
                        snsAdTimelineVideoView2.setThumbDrawable(p5Var5);
                        p5Var5.invalidateSelf();
                        SnsMethodCalculate.markEndTimeMs("lambda$setImageDrawable$4", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                });
            }
        }
        SnsMethodCalculate.markEndTimeMs("setImageDrawable", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void T(View view, int i16, int i17, int i18) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setImageViewBmp", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w0(view, null, true, -1, i18, -1, -1, z1.IMG_SCENE_NONE);
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (i16 != -1) {
            view.setBackgroundResource(i16);
        }
        if (i17 != -1) {
            if (view instanceof QFadeImageView) {
                ((QFadeImageView) view).setImageResource(i17);
            } else if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(is4.a.i(view.getContext(), i17));
            }
        } else if (view instanceof QFadeImageView) {
            ((QFadeImageView) view).setImageDrawable(new ColorDrawable(view.getResources().getColor(R.color.d)));
        } else if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(new ColorDrawable(view.getResources().getColor(R.color.d)));
        }
        SnsMethodCalculate.markEndTimeMs("setImageViewBmp", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean U(SnsInfo snsInfo, q84 q84Var, MaskImageView maskImageView, int i16, int i17, int i18, com.tencent.mm.storage.w6 w6Var, boolean z16, boolean z17, boolean z18) {
        String str;
        SnsMethodCalculate.markStartTimeMs("setImproveSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str = q84Var.f408099d) == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("setImproveSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        String strY = pw3.x0.y(1, q84Var.f408099d);
        N(snsInfo.getSnsId(), q84Var, strY, w6Var, false);
        u0(maskImageView, strY, true, i16, i17);
        maskImageView.setTag(null);
        com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
        if (pw3.x0.g(rVarK)) {
            S(maskImageView, strY, rVarK, false);
            gx3.r0.m(q84Var.f408099d);
            gx3.r0.o(q84Var.f408099d);
            SnsMethodCalculate.markEndTimeMs("setImproveSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (i16 == -1) {
            maskImageView.setImageBitmap(null);
        }
        if (((HashSet) this.f154506x).contains(strY)) {
            SnsMethodCalculate.markEndTimeMs("setImproveSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        boolean zJ = J(1, q84Var, w6Var, pw3.x0.t0(snsInfo.field_snsId));
        SnsMethodCalculate.markEndTimeMs("setImproveSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zJ;
    }

    public void V(com.tencent.mm.plugin.sns.ui.y4 y4Var) {
        SnsMethodCalculate.markStartTimeMs("setIvirtualItem", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        synchronized (this) {
            try {
                this.f154493k = y4Var;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setIvirtualItem", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setIvirtualItem", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void W(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("setLoadingBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f154492j.put(q84Var.f408099d, 3);
        SnsMethodCalculate.markEndTimeMs("setLoadingBar", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void X(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("setShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f154492j.put(q84Var.f408099d, 1);
        SnsMethodCalculate.markEndTimeMs("setShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean Y(q84 q84Var, View view, int i16, int i17, com.tencent.mm.storage.w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("setSnsBigImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        boolean zK0 = k0(q84Var, view, i16, i17, w6Var, 3, null);
        SnsMethodCalculate.markEndTimeMs("setSnsBigImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zK0;
    }

    public void Z(String str, q84 q84Var, View view, int i16, int i17, z1 z1Var, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        d0(q84Var, view, i16, i17, z1Var, w6Var, str);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void a0(String str, q84 q84Var, View view, int i16, z1 z1Var, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        Z(str, q84Var, view, -1, i16, z1Var, w6Var);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void b0(String str, q84 q84Var, View view, int i16, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        d0(q84Var, view, -1, i16, z1.IMG_SCENE_NONE, w6Var, str);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void c0(q84 q84Var, View view, int i16, int i17, z1 z1Var, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        d0(q84Var, view, i16, i17, z1Var, w6Var, null);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void d0(q84 q84Var, View view, int i16, int i17, z1 z1Var, com.tencent.mm.storage.w6 w6Var, String str) throws Resources.NotFoundException {
        String str2;
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str2 = q84Var.f408099d) == null || str2.equals("")) {
            SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        view.setDrawingCacheEnabled(false);
        String strY = pw3.x0.y(0, q84Var.f408099d);
        N(str, q84Var, strY, w6Var, false);
        x0(view, strY, true, i16, i17, z1Var);
        com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
        if (pw3.x0.g(rVarK)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "setSnsGrid cache hit", null);
            l4.Zb().y(q84Var.f408099d);
            S(view, strY, rVarK, false);
            gx3.r0.m(q84Var.f408099d);
            gx3.r0.o(q84Var.f408099d);
            if (!l4.Na().A(q84Var) && fz3.d.f234378a.h()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][id:%s][media:%s] local file not exist,re download", "[image-flow]", str, q84Var.f408099d);
                J(0, q84Var, w6Var, str);
            }
        } else {
            if (i16 == -1) {
                s0(view);
            }
            if (((HashSet) this.f154506x).contains(strY)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "%s in hashSet ignore", strY);
                SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                return;
            }
            J(0, q84Var, w6Var, str);
        }
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean e(pw3.q0 q0Var, String str) {
        SnsMethodCalculate.markStartTimeMs("addDeocodeElment", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        q84 q84Var = (q84) q0Var.b().get(0);
        int i16 = 1;
        while (true) {
            if (i16 >= q0Var.b().size()) {
                break;
            }
            q84 q84Var2 = (q84) q0Var.b().get(i16);
            if (str != null && str.indexOf(q84Var2.f408099d) >= 0) {
                q84Var = q84Var2;
                break;
            }
            i16++;
        }
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        String strO = q0Var.a() == 0 ? pw3.x0.g0(q84Var) : (q0Var.a() == 4 || q0Var.a() == 5) ? pw3.x0.O(q84Var) : q0Var.a() == 3 ? pw3.x0.L(q84Var) : q0Var.a() == 8 ? pw3.x0.f0(q84Var) : q0Var.a() == 9 ? pw3.x0.P(q84Var) : pw3.x0.W(q84Var);
        if (!this.f154485c.k(pw3.x0.y(q0Var.a(), q84Var.f408099d))) {
            a2 a2Var = new a2(this, pw3.x0.y(q0Var.a(), q84Var.f408099d), strD + strO, strD, q84Var, q0Var.a());
            Set set = this.f154506x;
            if (!((HashSet) set).contains(a2.e(a2Var))) {
                ((HashSet) set).add(a2.e(a2Var));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "addDeocodeElment key:%s, media:%s", a2.e(a2Var), q84Var.f408099d);
                a2Var.d(new String[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addDeocodeElment", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public void e0(q84 q84Var, View view, int i16, int i17, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        c0(q84Var, view, i16, i17, z1.IMG_SCENE_NONE, w6Var);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean f(String str) {
        SnsMethodCalculate.markStartTimeMs("cleanErrorState", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (map.containsKey(str) && 4 == ((Integer) map.get(str)).intValue()) {
            map.remove(str);
        }
        SnsMethodCalculate.markEndTimeMs("cleanErrorState", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public void f0(q84 q84Var, View view, int i16, z1 z1Var, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        c0(q84Var, view, -1, i16, z1Var, w6Var);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("cleanSnsCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (this.f154485c != null) {
            ((ConcurrentHashMap) this.f154487e).clear();
            w5 w5Var = this.f154486d;
            w5Var.getClass();
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
            ((HashMap) w5Var.f154985a).clear();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
            StringBuilder sb6 = new StringBuilder("putCount:");
            sb6.append(this.f154485c.f());
            sb6.append(";");
            StringBuilder sb7 = new StringBuilder("missCount:");
            sb7.append(this.f154485c.a());
            sb7.append(";");
            StringBuilder sb8 = new StringBuilder("hitCount:");
            sb8.append(this.f154485c.d());
            sb8.append(";");
            StringBuilder sb9 = new StringBuilder("createCount:");
            sb9.append(this.f154485c.b());
            sb9.append(";");
            StringBuilder sb10 = new StringBuilder("evictionCount:");
            sb10.append(this.f154485c.h());
            sb10.append(";");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "report lurcache ", null);
            this.f154485c.c(-1);
        }
        qu3.h0 h0Var = qu3.h0.f340312a;
        SnsMethodCalculate.markStartTimeMs("removeAllThumbDownloadChannel", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        Map map = qu3.h0.f340313b;
        synchronized (map) {
            try {
                ((LinkedHashMap) map).clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("removeAllThumbDownloadChannel", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeAllThumbDownloadChannel", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        this.f154486d.a();
        System.gc();
        SnsMethodCalculate.markEndTimeMs("cleanSnsCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void g0(q84 q84Var, View view, int i16, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        e0(q84Var, view, -1, i16, w6Var);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean h(SnsAdTimelineVideoView snsAdTimelineVideoView, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("cleanSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        u0(snsAdTimelineVideoView, "", true, i16, i17);
        snsAdTimelineVideoView.setThumbBmp(null);
        snsAdTimelineVideoView.u();
        SnsMethodCalculate.markEndTimeMs("cleanSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public void h0(q84 q84Var, View view, int i16, com.tencent.mm.storage.w6 w6Var, String str) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        d0(q84Var, view, -1, i16, z1.IMG_SCENE_NONE, w6Var, str);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public boolean i(VideoSightView videoSightView, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("cleanSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        u0(videoSightView, "", true, i16, i17);
        videoSightView.setThumbBmp(null);
        videoSightView.c(null, false, i18);
        SnsMethodCalculate.markEndTimeMs("cleanSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public void i0(String str, List list, View view, int i16, z1 z1Var, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        j0(str, list, view, i16, z1Var, w6Var, false);
        SnsMethodCalculate.markEndTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public com.tencent.mm.memory.r j(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("getCacheBm", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        mn0.h hVar = this.f154485c;
        if (hVar == null) {
            SnsMethodCalculate.markEndTimeMs("getCacheBm", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        com.tencent.mm.memory.r rVar = (com.tencent.mm.memory.r) hVar.get(i16 + "-" + str);
        SnsMethodCalculate.markEndTimeMs("getCacheBm", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return rVar;
    }

    public void j0(String str, List list, View view, int i16, z1 z1Var, com.tencent.mm.storage.w6 w6Var, boolean z16) throws Resources.NotFoundException {
        String str2;
        SnsMethodCalculate.markStartTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (list == null || list.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        int size = list.size();
        Set set = this.f154506x;
        if (size == 1) {
            if (z16) {
                q84 q84Var = (q84) list.get(0);
                z1 z1Var2 = z1.IMG_SCENE_SNSUSER;
                SnsMethodCalculate.markStartTimeMs("setSnsBlurGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                if (q84Var == null || (str2 = q84Var.f408099d) == null || str2.equals("")) {
                    SnsMethodCalculate.markEndTimeMs("setSnsBlurGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                } else {
                    view.setDrawingCacheEnabled(false);
                    String strY = pw3.x0.y(5, q84Var.f408099d);
                    N(str, q84Var, strY, w6Var, false);
                    x0(view, strY, true, -1, i16, z1Var2);
                    com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
                    if (pw3.x0.g(rVarK)) {
                        S(view, strY, rVarK, false);
                        gx3.r0.m(q84Var.f408099d);
                        gx3.r0.o(q84Var.f408099d);
                    } else {
                        s0(view);
                        if (((HashSet) set).contains(strY)) {
                            SnsMethodCalculate.markEndTimeMs("setSnsBlurGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        } else {
                            J(5, q84Var, w6Var, str);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("setSnsBlurGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                }
            } else {
                b0(str, (q84) list.get(0), view, i16, w6Var);
            }
            SnsMethodCalculate.markEndTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        String strQ = pw3.x0.Q(list);
        String strY2 = pw3.x0.y(0, strQ);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q84 q84Var2 = (q84) it.next();
            if (strQ.contains(q84Var2.f408099d)) {
                N(str, q84Var2, strY2, w6Var, false);
            }
        }
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w0(view, strY2, true, -1, i16, -1, -1, z1Var);
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.memory.r rVarK2 = k(strY2, strQ);
        if (pw3.x0.g(rVarK2)) {
            S(view, strY2, rVarK2, false);
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                q84 q84Var3 = (q84) it5.next();
                gx3.r0.m(q84Var3.f408099d);
                gx3.r0.o(q84Var3.f408099d);
            }
        } else {
            s0(view);
            if (((HashSet) set).contains(strY2)) {
                SnsMethodCalculate.markEndTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                return;
            }
            new WeakReference(view);
            SnsMethodCalculate.markStartTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            l4.rd().execute(new u1(this, list, 0, w6Var, str));
            SnsMethodCalculate.markEndTimeMs("pushToImageLoaderUi", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
        SnsMethodCalculate.markEndTimeMs("setSnsGridList", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public com.tencent.mm.memory.r k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        mn0.h hVar = this.f154485c;
        com.tencent.mm.memory.r rVar = (com.tencent.mm.memory.r) hVar.get(str);
        if (rVar != null && !rVar.e()) {
            SnsMethodCalculate.markEndTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return rVar;
        }
        hVar.remove(str);
        qu3.h0.d(str);
        SnsMethodCalculate.markEndTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return null;
    }

    public boolean k0(q84 q84Var, View view, int i16, int i17, com.tencent.mm.storage.w6 w6Var, int i18, String str) {
        String str2;
        String str3;
        SnsMethodCalculate.markStartTimeMs("setSnsImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str2 = q84Var.f408099d) == null || str2.equals("")) {
            SnsMethodCalculate.markEndTimeMs("setSnsImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        String strY = pw3.x0.y(i18, q84Var.f408099d);
        N(str, q84Var, strY, w6Var, false);
        u0(view, strY, true, i16, i17);
        com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
        boolean zG = pw3.x0.g(rVarK);
        boolean z16 = q84Var.N;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][id:%s][media:%s] setSnsImage ad:%b bmAvailable:%b cacheName:%s isRun:%b", "[image-flow]", str, q84Var.f408099d, Boolean.valueOf(z16), Boolean.valueOf(zG), strY, Boolean.valueOf(this.f154495m));
        if (zG) {
            S(view, strY, rVarK, false);
            gx3.r0.m(q84Var.f408099d);
            gx3.r0.o(q84Var.f408099d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][id:%s][media:%s] loadHitCache", "[image-flow]", str, q84Var.f408099d, Boolean.valueOf(z16), Boolean.valueOf(zG), strY, Boolean.valueOf(this.f154495m));
            if (!l4.Na().A(q84Var) && fz3.d.f234378a.h()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][id:%s][media:%s] local file not exist,re download", "[image-flow]", str, q84Var.f408099d);
                J(i18, q84Var, w6Var, str);
            }
            SnsMethodCalculate.markEndTimeMs("setSnsImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        if (i16 == -1) {
            s0(view);
            str3 = "MicroMsg.LazyerImageLoader2";
            com.tencent.mm.sdk.platformtools.m2.j(str3, "[%s][id:%s][media:%s] updateDefaultImg", "[image-flow]", str, q84Var.f408099d, Boolean.valueOf(z16), Boolean.valueOf(zG), strY, Boolean.valueOf(this.f154495m));
        } else {
            str3 = "MicroMsg.LazyerImageLoader2";
        }
        if (((HashSet) this.f154506x).contains(strY)) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "[%s][id:%s][media:%s] already in hashSet,ignore this", "[image-flow]", str, q84Var.f408099d, Boolean.valueOf(z16), Boolean.valueOf(zG), strY, Boolean.valueOf(this.f154495m));
            SnsMethodCalculate.markEndTimeMs("setSnsImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        boolean zJ = J(i18, q84Var, w6Var, str);
        SnsMethodCalculate.markEndTimeMs("setSnsImage", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zJ;
    }

    public boolean l0(SnsInfo snsInfo, q84 q84Var, VideoSightView videoSightView, int i16, int i17, int i18, com.tencent.mm.storage.w6 w6Var, boolean z16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        boolean zM0 = m0(snsInfo, q84Var, videoSightView, i16, i17, i18, w6Var, z16, false);
        SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zM0;
    }

    public final Bitmap m(w5 w5Var, String str) {
        Object obj;
        SnsMethodCalculate.markStartTimeMs("getFromWeakReferenceB", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
        HashMap map = (HashMap) w5Var.f154985a;
        v5 v5Var = (v5) map.get(str);
        if (v5Var == null) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
            obj = null;
        } else {
            ((v5) map.get(str)).a();
            obj = v5Var.f154960a;
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
        }
        WeakReference weakReference = (WeakReference) obj;
        StringBuilder sb6 = new StringBuilder("getFromWeakReference ");
        sb6.append(str);
        sb6.append("  ");
        sb6.append(weakReference == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", sb6.toString(), null);
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("getFromWeakReferenceB", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        Bitmap bitmap = (Bitmap) weakReference.get();
        SnsMethodCalculate.markEndTimeMs("getFromWeakReferenceB", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return bitmap;
    }

    public boolean m0(SnsInfo snsInfo, q84 q84Var, VideoSightView videoSightView, int i16, int i17, int i18, com.tencent.mm.storage.w6 w6Var, boolean z16, boolean z17) throws Throwable {
        boolean z18;
        String str;
        String str2;
        String str3;
        String str4;
        int i19;
        SnsMethodCalculate.markStartTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str = q84Var.f408099d) == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            z18 = false;
        } else {
            String strY = pw3.x0.y(1, q84Var.f408099d);
            N(snsInfo.getSnsId(), q84Var, strY, w6Var, false);
            u0(videoSightView, strY, true, i16, i17);
            String strD = f6.d(l4.ga(), q84Var.f408099d);
            String strW = pw3.x0.W(q84Var);
            if (com.tencent.mm.vfs.w6.k(strD + strW)) {
                str2 = strD;
                str3 = "";
                str4 = strW;
            } else {
                pw3.q0 q0Var = new pw3.q0(q84Var);
                q0Var.d(1);
                q0Var.e(q84Var.f408099d);
                m0 m0VarZb = l4.Zb();
                if (q84Var.f408100e == 6) {
                    i19 = 5;
                    str3 = "";
                } else {
                    str3 = "";
                    i19 = 1;
                }
                str4 = strW;
                str2 = strD;
                m0VarZb.e(q84Var, i19, q0Var, w6Var, pw3.x0.t0(snsInfo.field_snsId));
            }
            String strI = z16 ? I(snsInfo, q84Var, w6Var, z16, pw3.x0.t0(snsInfo.field_snsId)) : str3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "setsight %s sightPath %s isAd %b", strY, strI, Boolean.valueOf(z16));
            Bitmap bitmapF = null;
            if (x8.K0(strI) || F(q84Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "sightPath %s", strI);
                videoSightView.setVideoPath(null);
                videoSightView.o();
                com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
                if (pw3.x0.g(rVarK)) {
                    S(videoSightView, strY, rVarK, false);
                    gx3.r0.m(q84Var.f408099d);
                    gx3.r0.o(q84Var.f408099d);
                    SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    z18 = true;
                } else {
                    if (i16 == -1) {
                        videoSightView.setPosition(0);
                        videoSightView.setThumbBmp(null);
                    }
                    if (((HashSet) this.f154506x).contains(strY)) {
                        SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    } else {
                        J(1, q84Var, w6Var, pw3.x0.t0(snsInfo.field_snsId));
                        SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                    z18 = false;
                }
            } else {
                if (!strI.equals(videoSightView.getVideoPath())) {
                    if (z17) {
                        bitmapF = com.tencent.mm.sdk.platformtools.x.F(str2 + str4, null);
                    }
                    videoSightView.setThumbBmp(bitmapF);
                }
                videoSightView.setVideoPath(strI);
                videoSightView.setPosition(i18);
                gx3.r0.m(q84Var.f408099d);
                gx3.r0.o(q84Var.f408099d);
                SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                z18 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setSnsSight", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return z18;
    }

    public Bitmap n(String str, String str2, String str3, boolean z16, com.tencent.mm.storage.w6 w6Var, String str4, String str5) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (!z16 && x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        q84 q84VarG = tv0.y.g(str3, 2, str2, str2, 1, 1, "");
        pw3.x0.y(2, str3);
        if (str3.equals("")) {
            Bitmap bitmapO = pw3.x0.o(str);
            Bitmap bitmap = pw3.x0.f(bitmapO) ? bitmapO : null;
            SnsMethodCalculate.markEndTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return bitmap;
        }
        if (pw3.x0.f(null)) {
            SnsMethodCalculate.markEndTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        Bitmap bitmapO2 = pw3.x0.o(f6.d(l4.ga(), str3) + pw3.x0.L(q84VarG));
        if (!pw3.x0.f(bitmapO2)) {
            bitmapO2 = pw3.x0.o(str);
        }
        if (bitmapO2 == null && z16 && !x8.K0(str2)) {
            m0 m0VarZb = l4.Zb();
            m0VarZb.getClass();
            SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
            m0VarZb.f(q84VarG, 3, null, w6Var, null, str4, str5, 0);
            SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        }
        if (pw3.x0.f(bitmapO2)) {
            SnsMethodCalculate.markEndTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return bitmapO2;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsBg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return null;
    }

    public boolean n0(q84 q84Var, View view, int i16, int i17, com.tencent.mm.storage.w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("setSnsThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        boolean zK0 = k0(q84Var, view, i16, i17, w6Var, 1, null);
        SnsMethodCalculate.markEndTimeMs("setSnsThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return zK0;
    }

    public void o(q84 q84Var, View view, int i16, boolean z16, com.tencent.mm.storage.w6 w6Var, boolean z17, String str, c2 c2Var) throws Resources.NotFoundException, NumberFormatException {
        String str2;
        SnsMethodCalculate.markStartTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str2 = q84Var.f408099d) == null || str2.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        String strY = pw3.x0.y(3, q84Var.f408099d);
        String strR = r(q84Var);
        if (l4.Zb().l(q84Var.f408099d)) {
            v0(view, strY, false, -1, i16, -1, -1);
            if (c2Var != null) {
                c2Var.a(null);
            }
            SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        Bitmap bitmapM = m(this.f154486d, strY);
        if (pw3.x0.f(bitmapM)) {
            v0(view, strY, false, -1, i16, bitmapM.getWidth(), bitmapM.getHeight());
            if (c2Var != null) {
                c2Var.a(bitmapM);
            }
        } else {
            l4.Ia().execute(new m1(this, strR, view, strY, i16, z16, q84Var, z17, w6Var, str, c2Var));
        }
        SnsMethodCalculate.markEndTimeMs("getSnsDirect", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public void o0() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LazyerImageLoader2", "%s download queue set start", "[image-flow]");
        this.f154495m = true;
        q0();
        m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0VarZb.f154688i = true;
        m0VarZb.B();
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public Bitmap p(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getSnsDirectBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.memory.r rVarK = k(str, str2);
        if (pw3.x0.g(rVarK)) {
            rVarK.f64966h = false;
            SnsMethodCalculate.markEndTimeMs("getSnsDirectBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return rVarK.f64962d;
        }
        if (!com.tencent.mm.vfs.w6.k(str)) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirectBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        com.tencent.mm.memory.r rVarC = str2.startsWith("pre_temp_extend_pic") ? com.tencent.mm.memory.r.c(com.tencent.mm.plugin.sns.storage.h2.G1(str)) : com.tencent.mm.memory.r.c(com.tencent.mm.plugin.sns.storage.h2.G1(str));
        if (!pw3.x0.g(rVarC)) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirectBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        M(str, rVarC);
        rVarC.f64966h = false;
        SnsMethodCalculate.markEndTimeMs("getSnsDirectBig", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return rVarC.f64962d;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p0(wq4.q84 r9, int r10, com.tencent.mm.storage.w6 r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "tryGetSnsBm"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.LazyerImageLoader2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r9 == 0) goto Le4
            java.lang.String r3 = r9.f408099d
            if (r3 == 0) goto Le4
            java.lang.String r4 = ""
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L19
            goto Le4
        L19:
            r3 = 3
            r4 = 1
            if (r10 != r3) goto L1f
        L1d:
            r10 = r2
            goto L2c
        L1f:
            r3 = 4
            if (r10 != r3) goto L2c
            java.lang.String r10 = r9.f408119t1
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L2b
            goto L1d
        L2b:
            r10 = r4
        L2c:
            java.lang.String r3 = r9.f408099d
            java.lang.String r5 = "Locall_path"
            boolean r3 = r3.startsWith(r5)
            r5 = 2
            if (r3 == 0) goto L55
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r7 = r9.f408099d
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.f6.d(r6, r7)
            r3.append(r6)
            java.lang.String r6 = pw3.x0.Y(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            goto Lb2
        L55:
            if (r10 != r5) goto L75
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r7 = r9.f408099d
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.f6.d(r6, r7)
            r3.append(r6)
            java.lang.String r6 = pw3.x0.f0(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            goto Lb2
        L75:
            if (r10 != r4) goto L95
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r7 = r9.f408099d
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.f6.d(r6, r7)
            r3.append(r6)
            java.lang.String r6 = pw3.x0.P(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            goto Lb2
        L95:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r7 = r9.f408099d
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.f6.d(r6, r7)
            r3.append(r6)
            java.lang.String r6 = pw3.x0.L(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
        Lb2:
            boolean r3 = com.tencent.mm.vfs.w6.k(r3)
            if (r3 != 0) goto Le0
            r3 = 0
            if (r10 != r5) goto Lc5
            com.tencent.mm.plugin.sns.model.m0 r10 = com.tencent.mm.plugin.sns.model.l4.Zb()
            r12 = 10
            r10.d(r9, r12, r3, r11)
            goto Ldc
        Lc5:
            if (r10 != r4) goto Ld1
            com.tencent.mm.plugin.sns.model.m0 r10 = com.tencent.mm.plugin.sns.model.l4.Zb()
            r12 = 11
            r10.d(r9, r12, r3, r11)
            goto Ldc
        Ld1:
            com.tencent.mm.plugin.sns.model.m0 r10 = com.tencent.mm.plugin.sns.model.l4.Zb()
            if (r12 == 0) goto Ld9
            r5 = 8
        Ld9:
            r10.d(r9, r5, r3, r11)
        Ldc:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        Le0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        Le4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.p0(wq4.q84, int, com.tencent.mm.storage.w6, boolean):boolean");
    }

    public final boolean q0() {
        SnsMethodCalculate.markStartTimeMs("tryStart", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (this.f154490h) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s]already start,ignore start event1", "[image-flow]");
            SnsMethodCalculate.markEndTimeMs("tryStart", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        l4.sd().postDelayed(new v1(this), 0L);
        SnsMethodCalculate.markEndTimeMs("tryStart", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return true;
    }

    public void r0(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("unSetShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f154492j.put(q84Var.f408099d, 2);
        SnsMethodCalculate.markEndTimeMs("unSetShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public Bitmap s(q84 q84Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (q84Var == null || (str = q84Var.f408099d) == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        String strY = pw3.x0.y(1, q84Var.f408099d);
        com.tencent.mm.memory.r rVarK = k(strY, q84Var.f408099d);
        if (pw3.x0.g(rVarK)) {
            rVarK.f64966h = false;
            SnsMethodCalculate.markEndTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return rVarK.f64962d;
        }
        String str2 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
        if (!com.tencent.mm.vfs.w6.k(str2)) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        com.tencent.mm.memory.r rVarC = q84Var.f408099d.startsWith("pre_temp_extend_pic") ? com.tencent.mm.memory.r.c(com.tencent.mm.plugin.sns.storage.h2.G1(str2)) : pw3.x0.n(str2);
        if (!pw3.x0.g(rVarC)) {
            SnsMethodCalculate.markEndTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return null;
        }
        M(strY, rVarC);
        rVarC.f64966h = false;
        SnsMethodCalculate.markEndTimeMs("getSnsDirectThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return rVarC.f64962d;
    }

    public final void s0(View view) {
        SnsMethodCalculate.markStartTimeMs("updateDefaultImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (view instanceof QImageView) {
            ((QImageView) view).setImageDrawable(new ColorDrawable(view.getResources().getColor(R.color.d)));
            SnsMethodCalculate.markEndTimeMs("updateDefaultImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else if (!(view instanceof ImageView)) {
            SnsMethodCalculate.markEndTimeMs("updateDefaultImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else {
            ((ImageView) view).setImageDrawable(new ColorDrawable(view.getResources().getColor(R.color.d)));
            SnsMethodCalculate.markEndTimeMs("updateDefaultImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
    }

    public void t0(final String mediaId, String str, com.tencent.mm.memory.r rVar) {
        Object obj;
        int position;
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        System.currentTimeMillis();
        if (!pw3.x0.g(rVar)) {
            SnsMethodCalculate.markStartTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            mn0.h hVar = this.f154485c;
            com.tencent.mm.memory.r rVar2 = (com.tencent.mm.memory.r) hVar.get(str);
            if (rVar2 == null || rVar2.e()) {
                hVar.remove(str);
                qu3.h0.d(str);
                SnsMethodCalculate.markEndTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                rVar = null;
            } else {
                SnsMethodCalculate.markEndTimeMs("getCacheSns", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                rVar = rVar2;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] ImageLoader updateImageView2 key:%s bm valid:%b", "[image-flow]", mediaId, str, Boolean.valueOf(pw3.x0.g(rVar)));
        if (pw3.x0.g(rVar)) {
            mn0.h hVar2 = this.f154485c;
            if (hVar2 != null && rVar != null && str != null) {
                hVar2.put(str, rVar);
                qu3.h0.e(str, new qu3.z(str, new WeakReference(rVar), qu3.y.f340401f));
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.f154488f).get(str);
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                boolean z16 = false;
                while (it.hasNext()) {
                    b2 b2Var = (b2) ((WeakReference) it.next()).get();
                    if (b2Var != null && b2Var.f154279d && str != null) {
                        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                        if (str.equals(b2Var.f154276a)) {
                            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) this.f154487e).get(Integer.valueOf(b2Var.a()));
                            if (weakReference != null && (obj = weakReference.get()) != null) {
                                if (obj instanceof QFadeImageView) {
                                    QFadeImageView qFadeImageView = (QFadeImageView) obj;
                                    synchronized (this) {
                                        try {
                                            if (this.f154493k == null || !(qFadeImageView instanceof TagImageView) || (position = ((TagImageView) qFadeImageView).getPosition()) == -1 || ((pp) this.f154493k).s(position)) {
                                            }
                                        } finally {
                                            SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                        }
                                    }
                                }
                                if (pw3.x0.g(rVar)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] ImageLoader load bitmap Success!!!", "[image-flow]", mediaId);
                                    String[] mediaIds = mediaId.split("-");
                                    gx3.r0 r0Var = gx3.r0.f256900a;
                                    SnsMethodCalculate.markStartTimeMs("showBitmapSuccess", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                                    kotlin.jvm.internal.o.g(mediaIds, "mediaIds");
                                    for (String str2 : mediaIds) {
                                        gx3.r0.o(str2);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("showBitmapSuccess", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                                    z16 = true;
                                    S(obj, str, rVar, true);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s][media:%s] ImageLoader load bitmap Fail!!! for bitmap recycle", "[image-flow]", mediaId);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (!z16) {
                    gx3.r0 r0Var2 = gx3.r0.f256900a;
                    SnsMethodCalculate.markStartTimeMs("showBitmapFail", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    ah0.v.N("SnsImageLoadReporter", new gx3.k0(mediaId));
                    SnsMethodCalculate.markEndTimeMs("showBitmapFail", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s][media:%s] ImageLoader updateImageView fail for View null", "[image-flow]", mediaId);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s][media:%s] ImageLoader load bitmap Fail!!! for not found ref", "[image-flow]", mediaId);
                gx3.r0 r0Var3 = gx3.r0.f256900a;
                SnsMethodCalculate.markStartTimeMs("showBitmapFail", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                kotlin.jvm.internal.o.g(mediaId, "mediaId");
                ah0.v.N("SnsImageLoadReporter", new gx3.k0(mediaId));
                SnsMethodCalculate.markEndTimeMs("showBitmapFail", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            }
            if (this.f154494l != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.model.i1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        i1 i1Var = this.f154507d;
                        i1Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$updateImageView$5", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                        ((com.tencent.mm.plugin.sns.ui.widget.n2) i1Var.f154494l).onThumbFinish(mediaId);
                        SnsMethodCalculate.markEndTimeMs("lambda$updateImageView$5", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                });
            }
        }
    }

    public final void u0(Object obj, String str, boolean z16, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w0(obj, str, z16, i16, i17, -1, -1, z1.IMG_SCENE_NONE);
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public int v(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int iW = w(snsInfo, null);
        SnsMethodCalculate.markEndTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return iW;
    }

    public final void v0(Object obj, String str, boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w0(obj, str, z16, i16, i17, i18, i19, z1.IMG_SCENE_NONE);
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int w(com.tencent.mm.plugin.sns.storage.SnsInfo r12, int[] r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.w(com.tencent.mm.plugin.sns.storage.SnsInfo, int[]):int");
    }

    public final void w0(Object obj, String str, boolean z16, int i16, int i17, int i18, int i19, z1 z1Var) throws Resources.NotFoundException {
        CopyOnWriteArrayList copyOnWriteArrayList;
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "default";
        }
        int iHashCode = obj.hashCode();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f154491i;
        copyOnWriteArraySet.remove(new b2(null, iHashCode, 0, false));
        b2 b2Var = new b2(str, iHashCode, i17, z16);
        copyOnWriteArraySet.add(b2Var);
        Map map = this.f154488f;
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((ConcurrentHashMap) map).get(str);
        if (copyOnWriteArrayList2 == null) {
            copyOnWriteArrayList2 = new CopyOnWriteArrayList();
            ((ConcurrentHashMap) map).put(str, copyOnWriteArrayList2);
        }
        copyOnWriteArrayList2.add(new WeakReference(b2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s]updateImageViewToKey cache key:%s", "[image-flow]", str);
        View view = (View) obj;
        String str2 = (String) view.getTag(2130706432);
        if (str2 != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) map).get(str2)) != null && !copyOnWriteArrayList.isEmpty()) {
            int i26 = 0;
            while (true) {
                if (i26 >= copyOnWriteArrayList.size()) {
                    i26 = -1;
                    break;
                }
                b2 b2Var2 = (b2) ((WeakReference) copyOnWriteArrayList.get(i26)).get();
                if (b2Var2 != null && b2Var2.f154277b == iHashCode) {
                    break;
                } else {
                    i26++;
                }
            }
            if (i26 != -1) {
                copyOnWriteArrayList.remove(i26);
            }
        }
        view.setTag(2130706432, str);
        ((ConcurrentHashMap) this.f154487e).put(Integer.valueOf(iHashCode), new WeakReference(obj));
        if (i16 != -1) {
            if (obj instanceof QFadeImageView) {
                ((QFadeImageView) obj).setImageResource(i16);
            } else if (obj instanceof ImageView) {
                ImageView imageView = (ImageView) obj;
                imageView.setImageDrawable(is4.a.i(imageView.getContext(), i16));
            } else {
                ((com.tencent.mm.plugin.sight.decode.model.a) obj).c(null, !this.f154495m, 0);
            }
        }
        if ((z1Var != z1.IMG_SCENE_SNSUSER || (!(obj instanceof ImageView) && !(obj instanceof QFadeImageView))) && str != null && str.startsWith("3") && !(obj instanceof ImageView)) {
            boolean z17 = obj instanceof QFadeImageView;
        }
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    public int x(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAutoDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int iY = y(snsInfo, null);
        SnsMethodCalculate.markEndTimeMs("isAutoDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return iY;
    }

    public final void x0(Object obj, String str, boolean z16, int i16, int i17, z1 z1Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        w0(obj, str, z16, i16, i17, -1, -1, z1Var);
        SnsMethodCalculate.markEndTimeMs("updateImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int y(com.tencent.mm.plugin.sns.storage.SnsInfo r25, int[] r26) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.i1.y(com.tencent.mm.plugin.sns.storage.SnsInfo, int[]):int");
    }

    public boolean z(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("isError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        HashMap map = this.f154492j;
        if (!map.containsKey(q84Var.f408099d)) {
            SnsMethodCalculate.markEndTimeMs("isError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return false;
        }
        if (((Integer) map.get(q84Var.f408099d)).intValue() == 4) {
            SnsMethodCalculate.markEndTimeMs("isError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isError", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        return false;
    }
}
