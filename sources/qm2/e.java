package qm2;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelvideo.APIVideoTransPara;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import e80.y0;
import f12.o2;
import gb0.v0;
import iw1.c0;
import iw1.e0;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import jb0.v;
import js0.m0;
import js0.m7;
import kotlin.Result;
import kotlin.ResultKt;
import oe2.p4;
import org.json.JSONObject;
import wk5.i0;
import wq4.c40;
import wq4.q04;
import wq4.vt2;
import wq4.za6;
import zj0.h0;
import zj0.l0;

/* loaded from: classes13.dex */
public final class e implements n {

    /* renamed from: a */
    public static final e f338087a = new e();

    /* renamed from: b */
    public static final long f338088b;

    /* renamed from: c */
    public static final long f338089c;

    /* renamed from: d */
    public static final s f338090d;

    /* renamed from: e */
    public static final ConcurrentHashMap f338091e;

    /* renamed from: f */
    public static final ConcurrentHashMap f338092f;

    /* renamed from: g */
    public static final ConcurrentHashMap f338093g;

    /* renamed from: h */
    public static final oh5.g f338094h;

    /* renamed from: i */
    public static final oh5.g f338095i;

    static {
        long jBa;
        bv4.m mVarC = n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (((rj2.p) ((w00.e) mVarC)).Sa()) {
            a20 a20Var = a20.f118939a;
            long jBa2 = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_post_video_max_size_buffer, 130023424L);
            jBa = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_post_to_dynamic_bitrate_video_max_size, 943718400L) + jBa2;
            m2.j("FinderConfig", "finder post expect video max size:" + jBa + ", buffer:" + jBa2, null);
        } else {
            a20 a20Var2 = a20.f118939a;
            long jBa3 = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_post_video_max_size_buffer_low, 130023424L);
            jBa = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_post_to_dynamic_bitrate_video_max_size_low, 943718400L) + jBa3;
            m2.j("FinderConfig", "finder post expect video max size low:" + jBa + ", buffer:" + jBa3, null);
        }
        m2.j("FinderPublishFeatureService", "[getPostExpectVideoMaxSize] maxSize:" + jBa, null);
        f338088b = jBa;
        bv4.m mVarC2 = n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        f338089c = ((rj2.p) ((w00.e) mVarC2)).Ma();
        f338090d = new s("FinderPostMediaProcessManager", 1);
        f338091e = new ConcurrentHashMap();
        f338092f = new ConcurrentHashMap();
        f338093g = new ConcurrentHashMap();
        f338094h = oh5.h.a(d.f338086d);
        f338095i = oh5.h.a(a.f338077d);
    }

    @Override // qm2.n
    public void a(String mediaId, o result) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(result, "result");
        ConcurrentHashMap concurrentHashMap = f338092f;
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(mediaId);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((n) it.next()).a(mediaId, result);
            }
        }
        concurrentHashMap.remove(mediaId);
        f338093g.put(mediaId, result);
    }

    @Override // qm2.n
    public void b(String mediaId, float f16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ArrayList arrayList = (ArrayList) f338092f.get(mediaId);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((n) it.next()).b(mediaId, f16);
            }
        }
    }

    public final void c(FinderItem finderObj, String filePath) {
        vt2 video_tmpl_info;
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        FinderObjectDesc objectDesc = finderObj.getFeedObject().getObjectDesc();
        if (objectDesc == null || (video_tmpl_info = objectDesc.getVideo_tmpl_info()) == null) {
            return;
        }
        za6 za6Var = video_tmpl_info.f412835w;
        String str = za6Var != null ? za6Var.f415905i : null;
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strDa = ((m0) ((h0) mVarC)).da(filePath);
        za6 za6Var2 = video_tmpl_info.f412835w;
        if (za6Var2 != null) {
            za6Var2.f415905i = strDa;
        }
        m2.j("LogPost.FinderMediaProcessManager", "[calcCheckSum] originalCheckSum:" + str + " newCheckSum:" + strDa + " filePath:" + filePath, null);
    }

    public final void d(List mediaList) {
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        Iterator it = mediaList.iterator();
        while (it.hasNext()) {
            String strJ = f338087a.j((q04) it.next());
            m2.j("LogPost.FinderMediaProcessManager", "[cancelProcess] originMediaId:" + strJ, null);
            f0 f0Var = (f0) f338091e.remove(strJ);
            if (f0Var != null) {
                f0.b(f0Var, null, 1, null);
            }
            f338093g.remove(strJ);
        }
    }

    public final boolean e(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        oh5.g gVar = c70.f119444a;
        if (!((Boolean) ((o32.g) ((oh5.n) c70.C).getValue()).p()).booleanValue()) {
            return false;
        }
        bv4.m mVarC = n0.c(e0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (((oy1.e) ((e0) mVarC)).sa(c0.clicfg_sns_finder_post_p3_to_bt709_lut, 1) != 1) {
            return false;
        }
        String strR = i0.r(((o2) n()).Fa(path), ";", ",", false);
        try {
            Result.Companion companion = Result.INSTANCE;
            int iOptInt = new JSONObject(strR).optInt("ffmpegColorPrimaries");
            z = iOptInt == 11 || iOptInt == 12;
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        m2.j("LogPost.FinderMediaProcessManager", "[isDisplayP3Video] result:" + z + " colorSpaceJsonStr:" + strR + " path:" + path, null);
        return true;
    }

    public final boolean f(FinderItem finderObj, String str) {
        vt2 video_tmpl_info;
        za6 za6Var;
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        FinderObjectDesc objectDesc = finderObj.getFeedObject().getObjectDesc();
        if (objectDesc != null && (video_tmpl_info = objectDesc.getVideo_tmpl_info()) != null) {
            za6 za6Var2 = video_tmpl_info.f412835w;
            String str2 = za6Var2 != null ? za6Var2.f415905i : null;
            if (!(str2 == null || str2.length() == 0)) {
                bv4.m mVarC = n0.c(h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String strDa = ((m0) ((h0) mVarC)).da(str == null ? "" : str);
                boolean zB = kotlin.jvm.internal.o.b(str2, strDa);
                if (!zB && (za6Var = video_tmpl_info.f412835w) != null) {
                    za6Var.f415903g = 100;
                }
                m2.j("LogPost.FinderMediaProcessManager", "[checkVideoChecksumValid] same:" + zB + " originalCheckSum:" + str2 + " checkSum:" + strDa + " filePath:" + str, null);
                return zB;
            }
        }
        return true;
    }

    public final int g(String str, int i16, int i17, VideoTransPara videoParams, boolean z16) {
        int iAa;
        kotlin.jvm.internal.o.g(videoParams, "videoParams");
        long jL = w6.l(str);
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 3L, jL);
        if (z16) {
            g0Var.B(1523L, 3L, jL);
        }
        long j16 = f338088b;
        if (jL <= j16) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.X2).getValue()).p()).intValue() != 1) {
                m2.j("LogPost.FinderMediaProcessManager", "[checkVideoNeedZip] no need zip", null);
                return 0;
            }
        }
        m2.j("LogPost.FinderMediaProcessManager", "[checkVideoNeedZip] need zip", null);
        g0Var.B(1253L, 4L, 1L);
        if (z16) {
            g0Var.B(1523L, 4L, 1L);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = str + ".remux";
        if (str != null) {
            APIVideoTransPara aPIVideoTransPara = new APIVideoTransPara();
            aPIVideoTransPara.f67501d = i16;
            aPIVideoTransPara.f67502e = i17;
            aPIVideoTransPara.f67503f = videoParams.f66755f;
            aPIVideoTransPara.f67504g = videoParams.f66756g;
            aPIVideoTransPara.f67505h = videoParams.f66757h;
            aPIVideoTransPara.f67507m = videoParams.f66759m;
            aPIVideoTransPara.f67508n = videoParams.f66760n;
            aPIVideoTransPara.f67509o = videoParams.f66761o;
            aPIVideoTransPara.f67511q = videoParams.f66763q;
            aPIVideoTransPara.f67512r = videoParams.f66764r;
            aPIVideoTransPara.f67513s = videoParams.f66765s;
            aPIVideoTransPara.f67514t = videoParams.f66766t;
            aPIVideoTransPara.f67515u = videoParams.f66767u;
            aPIVideoTransPara.f67516v = videoParams.f66768v;
            aPIVideoTransPara.f67517w = videoParams.f66769w;
            aPIVideoTransPara.f67518x = videoParams.f66770x;
            aPIVideoTransPara.f67519y = videoParams.f66771y;
            aPIVideoTransPara.f67520z = videoParams.f66772z;
            aPIVideoTransPara.A = videoParams.A;
            aPIVideoTransPara.B = videoParams.B;
            aPIVideoTransPara.C = videoParams.C;
            aPIVideoTransPara.D = videoParams.D;
            aPIVideoTransPara.E = videoParams.E;
            aPIVideoTransPara.F = videoParams.F;
            aPIVideoTransPara.G = videoParams.G;
            aPIVideoTransPara.H = videoParams.H;
            aPIVideoTransPara.I = videoParams.I;
            aPIVideoTransPara.f67510p = videoParams.f66762p;
            aPIVideoTransPara.f67500J = videoParams.f66752J;
            aPIVideoTransPara.K = videoParams.K;
            aPIVideoTransPara.f67506i = videoParams.f66758i;
            bv4.m mVarC = n0.c(dp4.n.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            v0 v0Var = (v0) ((dp4.n) mVarC);
            iAa = v0Var.aa(str, str2, aPIVideoTransPara, false);
            if (iAa < 0) {
                iAa = v0Var.aa(str, str2, aPIVideoTransPara, true);
            }
        } else {
            iAa = -1;
        }
        int i18 = iAa;
        m2.j("LogPost.FinderMediaProcessManager", "[checkVideoNeedZip] zip cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, ret:" + i18, null);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        g0Var.B(1253L, 5L, jElapsedRealtime2);
        if (z16) {
            g0Var.B(1523L, 5L, jElapsedRealtime2);
        }
        if (i18 < 0) {
            g0Var.B(1253L, 6L, 1L);
            if (z16) {
                g0Var.B(1523L, 6L, 1L);
            }
            return -2;
        }
        w6.x(str2, str);
        long jL2 = w6.l(str2);
        g0Var.B(1253L, 7L, jL2);
        if (z16) {
            g0Var.B(1523L, 7L, jL2);
        }
        return jL2 > j16 ? -3 : 0;
    }

    public final float h(String input, float f16, float f17, int i16, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(input, "input");
        if (a20.f118939a.X0()) {
            return AdaptiveAdjustBitrate.a(input, f16, f17, i16, z16, z17);
        }
        return 0.0f;
    }

    public final y0 i() {
        return (y0) ((oh5.n) f338095i).getValue();
    }

    public final String j(q04 media) {
        kotlin.jvm.internal.o.g(media, "media");
        StringBuilder sb6 = new StringBuilder();
        String string = media.getString(48);
        if (string == null) {
            string = "";
        }
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(string.getBytes()));
        sb6.append('_');
        sb6.append(media.getLong(59));
        return sb6.toString();
    }

    public final String k(q04 media, String suffix) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        return j9.f96800a.i(new p4(media, f40.R, "xV99", 0, 0, null, false, null, 248, null), suffix);
    }

    public final List l(List mediaList) {
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        ArrayList arrayList = new ArrayList();
        Iterator it = mediaList.iterator();
        while (it.hasNext()) {
            q04 q04Var = (q04) it.next();
            if (q04Var.getBoolean(13)) {
                arrayList.add(q04Var);
            } else if (!j42.e0.b(q04Var)) {
                arrayList.add(q04Var);
            }
        }
        return arrayList;
    }

    public final VideoTransPara m(boolean z16) {
        return z16 ? ql2.s.f338021a.a() : a20.f118939a.f1();
    }

    public final v n() {
        return (v) ((oh5.n) f338094h).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028c  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l o(wq4.q04 r28, boolean r29, java.lang.String r30, fk2.b5 r31) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qm2.e.o(wq4.q04, boolean, java.lang.String, fk2.b5):oh5.l");
    }

    public final boolean p(String path) {
        long jCurrentTimeMillis;
        kotlin.jvm.internal.o.g(path, "path");
        boolean z16 = false;
        if (!w6.k(path)) {
            return false;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
            } catch (Exception unused) {
            }
            try {
                RandomAccessFile randomAccessFileB = w6.B(z7.a(path), false);
                try {
                    ez0.a aVarC = ez0.c.c(randomAccessFileB, new byte[8], ez0.a.f224612f, 4194304L);
                    long j16 = 8;
                    long j17 = aVarC.f224632d + j16;
                    long jA = aVarC.a() - j16;
                    m2.j("LogPost.FinderMediaProcessManager", "[isMoovOptimize] cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms beginPos=" + j17 + " remains=" + jA, null);
                    if (1 <= j17 && j17 < 129) {
                        z16 = true;
                    }
                    x8.v1(randomAccessFileB);
                } catch (Exception unused2) {
                    randomAccessFile = randomAccessFileB;
                    x8.v1(randomAccessFile);
                    return z16;
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFile = randomAccessFileB;
                    x8.v1(randomAccessFile);
                    throw th;
                }
                return z16;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q(wq4.q04 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "media"
            kotlin.jvm.internal.o.g(r9, r0)
            r0 = 21
            com.tencent.mm.protobuf.f r1 = r9.getCustom(r0)
            wq4.c40 r1 = (wq4.c40) r1
            r2 = 0
            if (r1 == 0) goto L1b
            java.util.LinkedList r1 = r1.f396126d
            if (r1 == 0) goto L1b
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.wa6 r1 = (wq4.wa6) r1
            goto L1c
        L1b:
            r1 = r2
        L1c:
            com.tencent.mm.protobuf.f r3 = r9.getCustom(r0)
            wq4.c40 r3 = (wq4.c40) r3
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L32
            java.util.LinkedList r3 = r3.f396126d
            if (r3 == 0) goto L32
            int r3 = r3.size()
            if (r3 != r4) goto L32
            r3 = r4
            goto L33
        L32:
            r3 = r5
        L33:
            if (r3 == 0) goto L93
            com.tencent.mm.protobuf.f r3 = r9.getCustom(r0)
            wq4.c40 r3 = (wq4.c40) r3
            if (r3 == 0) goto L4a
            wq4.b40 r3 = r3.f396133n
            if (r3 == 0) goto L4a
            java.util.LinkedList r3 = r3.f395297e
            if (r3 == 0) goto L4a
            int r3 = r3.size()
            goto L4b
        L4a:
            r3 = r5
        L4b:
            if (r3 != 0) goto L93
            com.tencent.mm.protobuf.f r3 = r9.getCustom(r0)
            wq4.c40 r3 = (wq4.c40) r3
            if (r3 == 0) goto L5b
            boolean r3 = r3.f396136q
            if (r3 != 0) goto L5b
            r3 = r4
            goto L5c
        L5b:
            r3 = r5
        L5c:
            if (r3 == 0) goto L93
            com.tencent.mm.protobuf.f r9 = r9.getCustom(r0)
            wq4.c40 r9 = (wq4.c40) r9
            if (r9 == 0) goto L69
            wq4.im6 r9 = r9.f396135p
            goto L6a
        L69:
            r9 = r2
        L6a:
            if (r9 != 0) goto L93
            if (r1 == 0) goto L93
            wq4.lc6 r9 = r1.f413257t
            if (r9 == 0) goto L84
            if (r9 == 0) goto L76
            java.lang.String r2 = r9.f403966d
        L76:
            if (r2 == 0) goto L81
            int r9 = r2.length()
            if (r9 != 0) goto L7f
            goto L81
        L7f:
            r9 = r5
            goto L82
        L81:
            r9 = r4
        L82:
            if (r9 == 0) goto L93
        L84:
            long r2 = r1.f413247g
            long r6 = r1.f413246f
            long r2 = r2 - r6
            long r6 = r1.f413249i
            long r0 = r1.f413248h
            long r6 = r6 - r0
            int r9 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r9 != 0) goto L93
            goto L94
        L93:
            r4 = r5
        L94:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: qm2.e.q(wq4.q04):boolean");
    }

    public final o r(q04 media, boolean z16, String outputPath, String from, boolean z17, di5.l progressCallback) {
        o oVar;
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        kotlin.jvm.internal.o.g(from, "from");
        kotlin.jvm.internal.o.g(progressCallback, "progressCallback");
        String strJ = j(media);
        m2.j("LogPost.FinderMediaProcessManager", "[processMediaSync] originMediaId:" + strJ + " isLongVideo:" + z16 + " from:" + from + " originMediaUrl:" + media.getString(48) + " url:" + media.getString(0), null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Object objRemove = f338093g.remove(strJ);
        h0Var.f292782d = objRemove;
        if (objRemove == null) {
            Object obj = new Object();
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            c cVar = new c(progressCallback, h0Var, obj, c0Var);
            String strJ2 = j(media);
            m2.j("LogPost.FinderMediaProcessManager", "[processMediaAsync] originMediaId:" + strJ2, null);
            ConcurrentHashMap concurrentHashMap = f338092f;
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(strJ2);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(cVar);
            concurrentHashMap.put(strJ2, arrayList);
            q qVar = new q(media, z16, outputPath, this);
            s sVar = f338090d;
            sVar.getClass();
            pj0.o oVar2 = sVar.f338124a;
            if (oVar2.e(qVar)) {
                m2.j("Finder.TaskExecutor", "[addTask] isInRunningTask", null);
            } else {
                oVar2.a(qVar);
            }
            synchronized (obj) {
                if (!c0Var.f292771d) {
                    m2.j("LogPost.FinderMediaProcessManager", "[processMediaSync] wait originMediaId:" + strJ, null);
                    try {
                        obj.wait();
                    } catch (InterruptedException unused) {
                        m2.e("LogPost.FinderMediaProcessManager", "[processMediaSync] wait interrupted originMediaId:" + strJ, null);
                    }
                    m2.j("LogPost.FinderMediaProcessManager", "[processMediaSync] notify originMediaId:" + strJ, null);
                }
            }
        }
        if (!z17 && (oVar = (o) h0Var.f292782d) != null && oVar.f338116d == 0 && oVar.f338114b.f165721a && !kotlin.jvm.internal.o.b(oVar.f338113a.f396131i.f397054d, outputPath)) {
            m2.j("LogPost.FinderMediaProcessManager", "[processMediaSync] moveFile src:" + oVar.f338113a.f396131i.f397054d + " dest:" + outputPath, null);
            w6.c(oVar.f338113a.f396131i.f397054d, outputPath);
            oVar.f338113a.f396131i.f397054d = outputPath;
        }
        o oVar3 = (o) h0Var.f292782d;
        return oVar3 == null ? new o(new c40(), new z(false, false, false, 0, false, false, false, 126, null), 0.0f, 0, 0, 0, 60, null) : oVar3;
    }

    public final void s(String endReason, boolean z16, boolean z17, long j16, String outputPath) {
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        bv4.m mVarC = n0.c(l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((m7) ((l0) mVarC)).Sa(endReason, z16, z17, j16, outputPath);
    }

    public final int t(int i16) {
        return i16 % 2 != 0 ? i16 - 1 : i16;
    }

    public final void u(FinderItem finderObj, String filePath) {
        vt2 video_tmpl_info;
        za6 za6Var;
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        FinderObjectDesc objectDesc = finderObj.getFeedObject().getObjectDesc();
        if (objectDesc == null || (video_tmpl_info = objectDesc.getVideo_tmpl_info()) == null) {
            return;
        }
        za6 za6Var2 = video_tmpl_info.f412835w;
        String str = za6Var2 != null ? za6Var2.f415905i : null;
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strDa = ((m0) ((h0) mVarC)).da(filePath);
        if (!(str == null || str.length() == 0) && !kotlin.jvm.internal.o.b(str, strDa) && (za6Var = video_tmpl_info.f412835w) != null) {
            za6Var.f415905i = strDa;
        }
        m2.j("LogPost.FinderMediaProcessManager", "[updateCheckSumAfterOptimize] originalCheckSum:" + str + " newCheckSum:" + strDa + " filePath:" + filePath, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(wq4.q04 r23, java.lang.String r24, wq4.q04 r25, float r26, boolean r27) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qm2.e.v(wq4.q04, java.lang.String, wq4.q04, float, boolean):void");
    }
}
