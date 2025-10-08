package qm2;

import ah0.v;
import aw0.s2;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import d05.u;
import gl.d4;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import pp2.f5;
import wk5.i0;
import wq4.q04;
import xv.z;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f338101a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final List f338102b = c0.i(4, 2, 7);

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f338103c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f338104d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final g f338105e = new g();

    public static /* synthetic */ void b(j jVar, List list, String str, dm.j jVar2, String str2, String str3, int i16, int i17, int i18, boolean z16, String str4, Integer num, Integer num2, di5.l lVar, int i19, Object obj) {
        jVar.a(list, str, jVar2, str2, str3, i16, i17, i18, (i19 & 256) != 0 ? false : z16, (i19 & 512) != 0 ? null : str4, (i19 & 1024) != 0 ? null : num, (i19 & 2048) != 0 ? null : num2, (i19 & 4096) != 0 ? null : lVar);
    }

    public static oh5.l m(j jVar, List list, long j16, q04 q04Var, dm.j jVar2, boolean z16, String str, di5.l lVar, int i16, Object obj) {
        int i17;
        oh5.l lVar2;
        int i18;
        int i19 = 0;
        boolean z17 = (i16 & 16) != 0 ? false : z16;
        String str2 = (i16 & 32) != 0 ? null : str;
        di5.l lVar3 = (i16 & 64) != 0 ? null : lVar;
        oh5.l lVarL = jVar.l(list, j16, q04Var, jVar2, z17, str2, lVar3);
        if (((Number) lVarL.f319907d).intValue() > 0) {
            return lVarL;
        }
        oh5.l lVarN = jVar.n(list, j16, q04Var, jVar2, z17, str2, lVar3);
        if (((Number) lVarN.f319907d).intValue() > 0) {
            return lVarN;
        }
        if (x8.K0(q04Var.getString(25))) {
            i17 = 0;
        } else if (!x8.K0(q04Var.getString(27))) {
            m2.j("LogPost.FinderMediaUploadManager", "[needUploadFullThumb] svr_fullThumbUrl exist", null);
            i17 = 0;
        } else if (w6.k(q04Var.getString(25))) {
            i17 = -1;
        } else {
            m2.j("LogPost.FinderMediaUploadManager", "[needUploadFullThumb] fullThumbUrl not exist, " + q04Var.getString(25), null);
            i17 = 6;
        }
        if (i17 == -1) {
            lVar2 = lVarN;
            i18 = i17;
            b(jVar, list, "task_FinderUploadTask_2", jVar2, q04Var.getString(25), q04Var.getString(25), 20304, 120, 300, z17, str2, null, null, lVar3, 3072, null);
            jVar.c(j16, jVar.h(q04Var.getString(25)));
            i19 = 1;
        } else {
            lVar2 = lVarN;
            i18 = i17;
        }
        return new oh5.l(Integer.valueOf(i18), Integer.valueOf(((Number) lVarL.f319908e).intValue() + ((Number) lVar2.f319908e).intValue() + Integer.valueOf(i19).intValue()));
    }

    public final void a(List list, String str, dm.j jVar, String str2, String str3, int i16, int i17, int i18, boolean z16, String str4, Integer num, Integer num2, di5.l lVar) {
        String strH = h(str2);
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = str;
        lVar2.f214949f = jVar;
        lVar2.field_mediaId = strH;
        lVar2.field_fullpath = str2;
        lVar2.field_thumbpath = str3;
        lVar2.field_talker = "";
        lVar2.field_needStorage = true;
        lVar2.field_priority = 2;
        lVar2.field_bzScene = 2;
        lVar2.field_appType = 251;
        lVar2.field_fileType = i16;
        lVar2.A = i17;
        lVar2.B = i18;
        lVar2.f214967t1 = z16;
        lVar2.N = str4;
        if (num != null) {
            lVar2.W = num.intValue();
        }
        if (num2 != null) {
            num2.intValue();
        }
        m2.j("LogPost.FinderMediaUploadManager", "[createCdnTaskInfo] appType:" + lVar2.field_appType + " fileType:" + lVar2.field_fileType + " cdnCustomHeader:" + str4, null);
        if (lVar != null) {
            lVar.invoke(strH);
        }
        m2.j("LogPost.FinderMediaUploadManager", "[addCdnTaskInfo] before cancel " + lVar2.field_mediaId + " appType:" + lVar2.field_appType + " fileType:" + lVar2.field_fileType, null);
        bv4.m mVarC = n0.c(z.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((wv.l) ((z) mVarC)).ma(lVar2.field_mediaId);
        m2.j("LogPost.FinderMediaUploadManager", "[addCdnTaskInfo] after cancel " + lVar2.field_mediaId + " appType:" + lVar2.field_appType + " fileType:" + lVar2.field_fileType, null);
        list.add(lVar2);
    }

    public final void c(long j16, String str) {
        f338103c.put(str, Long.valueOf(j16));
    }

    public final void d(long j16, boolean z16) {
        ConcurrentHashMap concurrentHashMap = f338104d;
        t tVar = (t) concurrentHashMap.get(Long.valueOf(j16));
        if (tVar == null) {
            return;
        }
        m2.j("LogPost.FinderMediaUploadManager", "[cancelUpload] postId:" + j16 + " isPreUpload:" + z16, null);
        for (String str : z16 ? tVar.f338125a : tVar.f338126b) {
            bv4.m mVarC = n0.c(z.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((wv.l) ((z) mVarC)).ma(str);
            m2.j("LogPost.FinderMediaUploadManager", "[cancelUpload] cancelSendTask uploadMediaId:" + str + " isPreUpload:" + z16, null);
        }
        concurrentHashMap.remove(Long.valueOf(j16));
    }

    public final void e(List mediaList, boolean z16) {
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        q04 q04Var = (q04) ph5.n0.X(mediaList);
        if (q04Var != null) {
            v.J(null, new f(q04Var.getLong(59), z16));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c2, code lost:
    
        if (((java.lang.Number) r3.f319907d).intValue() > 0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03d2 A[LOOP:3: B:19:0x0109->B:56:0x03d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x050c  */
    /* JADX WARN: Type inference failed for: r6v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [wq4.ul5] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o f(java.util.List r52, dm.j r53, java.lang.String r54, boolean r55, boolean r56, wq4.vt2 r57, java.lang.String r58, di5.l r59) {
        /*
            Method dump skipped, instructions count: 1841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qm2.j.f(java.util.List, dm.j, java.lang.String, boolean, boolean, wq4.vt2, java.lang.String, di5.l):oh5.o");
    }

    public final String g(FinderObject finderObj) {
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        String strB3 = ((to2.j) ((np2.e) u.f207372a.e(f5.class).c(np2.e.class))).B3(finderObj);
        m2.j("LogPost.FinderMediaUploadManager", "[getCommonCustomHeader] customHeader:" + strB3, null);
        return strB3;
    }

    public final String h(String str) {
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        return "upload_".concat(strB);
    }

    public final String i(String fullPath) {
        String str;
        kotlin.jvm.internal.o.g(fullPath, "fullPath");
        bv4.m mVarC = n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(fullPath, true);
        if (bVarC != null) {
            str = "videobitrate:" + bVarC.f152631b + "\r\nvideoformat:" + (s2.b(fullPath) ? 174 : 28) + APLogFileUtil.SEPARATOR_LINE;
        } else {
            str = null;
        }
        StringBuilder sb6 = new StringBuilder("[getVideoCustomHeader] customHeader:");
        sb6.append(str);
        sb6.append(" mediaInfo is null:");
        sb6.append(bVarC == null);
        sb6.append(" path:");
        sb6.append(fullPath);
        m2.j("LogPost.FinderMediaUploadManager", sb6.toString(), null);
        return str;
    }

    public final String j(String str) {
        boolean z16 = false;
        if (str != null && i0.w(str, "upload_", false)) {
            z16 = true;
        }
        if (!z16) {
            return str == null ? "" : str;
        }
        String strSubstring = str.substring(7);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void k(dm.l info, int i16, int i17, String uniqueId) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(uniqueId, "uniqueId");
        if (info.field_appType == i16 || info.field_fileType == i17) {
            return;
        }
        info.field_appType = i16;
        info.field_fileType = i17;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appType1", i16);
            jSONObject.put("fileType1", i17);
            jSONObject.put("appType2", info.field_appType);
            jSONObject.put("fileType2", info.field_fileType);
            jSONObject.put("mediaId", info.field_mediaId);
            jSONObject.put(d4.COL_ID, uniqueId);
        } catch (JSONException e16) {
            m2.e("LogPost.FinderMediaUploadManager", e16.getMessage(), null);
        }
        ah0.z.a(np2.b.f313277b, "post_upload_type_error", false, null, null, false, false, new h(jSONObject), 60, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l l(java.util.List r31, long r32, wq4.q04 r34, dm.j r35, boolean r36, java.lang.String r37, di5.l r38) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qm2.j.l(java.util.List, long, wq4.q04, dm.j, boolean, java.lang.String, di5.l):oh5.l");
    }

    public final oh5.l n(List list, long j16, q04 q04Var, dm.j jVar, boolean z16, String str, di5.l lVar) {
        int i16;
        int i17;
        int i18 = 0;
        if (q04Var.getInteger(2) != 4 || x8.K0(q04Var.getString(62))) {
            i16 = 0;
        } else if (!x8.K0(q04Var.getString(65))) {
            m2.j("LogPost.FinderMediaUploadManager", "[needUploadShareCoverUrl] svr_shareCoverUrl exist", null);
            i16 = 0;
        } else if (w6.k(q04Var.getString(62))) {
            i16 = -1;
        } else {
            m2.j("LogPost.FinderMediaUploadManager", "[needUploadShareCoverUrl] shareCoverUrl not exist, " + q04Var.getString(62), null);
            i16 = 7;
        }
        if (i16 == -1) {
            i17 = i16;
            b(this, list, "task_FinderUploadTask_2", jVar, q04Var.getString(62), q04Var.getString(62), 20304, 120, 300, z16, str, null, null, lVar, 3072, null);
            c(j16, h(q04Var.getString(62)));
            i18 = 1;
        } else {
            i17 = i16;
        }
        return new oh5.l(Integer.valueOf(i17), Integer.valueOf(i18));
    }
}
