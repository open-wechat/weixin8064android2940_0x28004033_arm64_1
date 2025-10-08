package om2;

import ah0.v;
import aw0.s2;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.upload.postlogic.draftstage.MvDraftUploadStage$draftModifyListener$1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import dl.bb;
import f12.o2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import om2.a0;
import om2.c;
import om2.d0;
import wk5.i0;
import wq4.q04;
import wq4.v04;

/* loaded from: classes13.dex */
public final class d0 extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final e30 f320917h;

    /* renamed from: i, reason: collision with root package name */
    public final String f320918i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderItem f320919m;

    /* renamed from: n, reason: collision with root package name */
    public final v04 f320920n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f320921o;

    /* renamed from: p, reason: collision with root package name */
    public final ConcurrentLinkedQueue f320922p;

    /* renamed from: q, reason: collision with root package name */
    public long f320923q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f320924r;

    /* renamed from: s, reason: collision with root package name */
    public final List f320925s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f320926t;

    /* renamed from: u, reason: collision with root package name */
    public final List f320927u;

    /* renamed from: v, reason: collision with root package name */
    public final List f320928v;

    /* renamed from: w, reason: collision with root package name */
    public lm2.g f320929w;

    /* renamed from: x, reason: collision with root package name */
    public final CountDownLatch f320930x;

    /* renamed from: y, reason: collision with root package name */
    public final MvDraftUploadStage$draftModifyListener$1 f320931y;

    /* renamed from: z, reason: collision with root package name */
    public final z f320932z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.tencent.mm.plugin.finder.upload.postlogic.draftstage.MvDraftUploadStage$draftModifyListener$1] */
    public d0(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320917h = draftItem;
        this.f320918i = "LogPost.MvDraftUploadStage";
        FinderItem finderItemY0 = draftItem.y0();
        this.f320919m = finderItemY0;
        this.f320920n = finderItemY0.getPostInfo();
        this.f320921o = new LinkedHashMap();
        this.f320922p = new ConcurrentLinkedQueue();
        this.f320925s = new ArrayList();
        this.f320927u = new ArrayList();
        this.f320928v = new ArrayList();
        this.f320929w = new c(draftItem, 2);
        this.f320930x = new CountDownLatch(1);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f320931y = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.MvDraftUploadStage$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                bb bbVar = event.f51617g;
                long j16 = bbVar.f212411a;
                if (j16 == 0) {
                    return false;
                }
                d0 d0Var = this.f122702d;
                if (j16 != d0Var.f320917h.field_localId) {
                    return false;
                }
                m2.j(d0Var.f320918i, "draftModifyListener localId:" + bbVar.f212411a, null);
                d0Var.f320924r = true;
                v.J(null, new a0(d0Var));
                d0.l(d0Var, new c(d0Var.f320917h, 2));
                return false;
            }
        };
        this.f320932z = new z(this);
    }

    public static final String k(d0 d0Var, String str) {
        d0Var.getClass();
        boolean z16 = false;
        if (str != null && i0.w(str, "uploaddraft_", false)) {
            z16 = true;
        }
        if (z16) {
            String strSubstring = str.substring(12);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public static final void l(d0 d0Var, lm2.g gVar) {
        d0Var.f320931y.dead();
        d0Var.f320929w = gVar;
        d0Var.f320930x.countDown();
    }

    public static final void m(d0 d0Var, int i16, q04 q04Var) {
        d0Var.n(q04Var);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = d0Var.f320919m;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setRetryCount(finderItem.getPostInfo().getInteger(1));
            finderFeedReportObject.setCdnEndTime(kc.c());
            if (i16 == 0) {
                finderFeedReportObject.getMediaList().add((FinderMediaReportObject) q04Var.getCustom(68));
            }
        }
    }

    @Override // lm2.g
    public int a() {
        return 3;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f320919m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 22L, 1L);
            }
        }
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f320919m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 22L, 1L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x04d4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r3, "uploadFinderContent media.url invalid, url:" + r11.getString(0) + ", type:" + r11.getInteger(2), null);
        r0 = r2.field_reportObject;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04fb, code lost:
    
        if (r0 != null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x04fe, code lost:
    
        r0.setUploadLogicError(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0501, code lost:
    
        s(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:?, code lost:
    
        return new om2.c(r6, 2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.d0.j():lm2.g");
    }

    public final void n(q04 q04Var) {
        f0 f0Var;
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - this.f320923q));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - this.f320923q));
            FinderMediaReportInfo finderMediaReportInfo = new FinderMediaReportInfo();
            finderMediaReportInfo.setWidth((int) q04Var.getFloat(4));
            finderMediaReportInfo.setHeight((int) q04Var.getFloat(5));
            finderMediaReportInfo.setFileSize((int) w6.l(q04Var.getString(0)));
            finderMediaReportInfo.setVideoDuration(q04Var.getInteger(3));
            finderMediaReportInfo.setVideoBitrate(q04Var.getInteger(8));
            finderMediaReportObject2.setVideoFinalSize(finderMediaReportInfo.getFileSize());
            finderMediaReportObject2.setTarget(finderMediaReportInfo);
            q04Var.set(68, finderMediaReportObject2);
        }
    }

    public final com.tencent.mm.plugin.sight.base.b o(dm.l lVar) {
        lVar.getClass();
        jb0.v vVar = (jb0.v) n0.c(jb0.v.class);
        String str = lVar.field_fullpath;
        ((o2) vVar).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            int i16 = bVarC.f152631b;
            jb0.v vVar2 = (jb0.v) n0.c(jb0.v.class);
            String field_fullpath = lVar.field_fullpath;
            kotlin.jvm.internal.o.f(field_fullpath, "field_fullpath");
            ((o2) vVar2).getClass();
            String str2 = "videobitrate:" + i16 + "\r\nvideoformat:" + (s2.b(field_fullpath) ? 174 : 28) + APLogFileUtil.SEPARATOR_LINE;
            m2.j(this.f320918i, "customHeader " + str2, null);
            lVar.N = str2;
        }
        return bVarC;
    }

    public final boolean p(q04 q04Var) {
        Iterator it = ((ArrayList) this.f320925s).iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(((q04) it.next()).getString(9), q04Var.getString(9))) {
                break;
            }
            i16++;
        }
        return i16 >= 0;
    }

    public final String q(String str) {
        return "uploaddraft_" + str;
    }

    public final String r() {
        return "uploaddraft_" + this.f320917h.field_localId;
    }

    public final void s(boolean z16) {
        FinderItem finderItem = this.f320919m;
        v04 v04Var = this.f320920n;
        try {
            if (z16) {
                v04Var.set(2, 1);
            } else {
                v04Var.set(2, 2);
            }
            v04Var.set(9, Long.valueOf(kc.a() - this.f320923q));
            finderItem.setPostInfo(v04Var);
            long j16 = v04Var.getLong(9);
            boolean zIsLongVideo = finderItem.isLongVideo();
            fk2.c0 c0Var = fk2.c0.f230224a;
            c0Var.d(1718L, 9L, 1L, zIsLongVideo);
            c0Var.d(1718L, 10L, j16, zIsLongVideo);
            dl2.n.f214857a.b(this.f320917h);
        } catch (Exception e16) {
            m2.n(this.f320918i, e16, "", new Object[0]);
        }
    }

    public final void t(boolean z16, int i16, q04 q04Var) {
        n(q04Var);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setIsBigFile(z16 ? 1 : 0);
        }
        FinderMediaReportObject finderMediaReportObject2 = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject2 == null) {
            return;
        }
        finderMediaReportObject2.setCdnControl(i16);
    }

    public final int u(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(16))) {
            boolean zK0 = x8.K0(q04Var.getString(23));
            String str = this.f320918i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_coverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(16))) {
                m2.s(str, "upload failed, coverUrl not exist, " + q04Var.getString(16), null);
                return 5;
            }
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f320932z;
            String strA = z2.a(q04Var.getString(16));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = q(strA);
            lVar.field_fullpath = q04Var.getString(16);
            lVar.field_thumbpath = q04Var.getString(16);
            lVar.field_talker = "";
            lVar.field_needStorage = true;
            m2.j(str, "upload cover file length " + w6.l(q04Var.getString(16)), null);
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 120;
            lVar.B = 300;
            lVar.field_priority = 2;
            this.f320922p.add(lVar.field_mediaId);
            Map map = this.f320921o;
            String field_mediaId = lVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f320928v).add(lVar);
        }
        return 0;
    }

    public final int v(q04 q04Var) {
        if (!x8.K0(q04Var.getString(25))) {
            boolean zK0 = x8.K0(q04Var.getString(27));
            String str = this.f320918i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_fullThumbUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(25))) {
                m2.s(str, "upload failed, fullThumbUrl not exist, " + q04Var.getString(25), null);
                return 6;
            }
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f320932z;
            String strA = z2.a(q04Var.getString(25));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = q(strA);
            lVar.field_fullpath = q04Var.getString(25);
            lVar.field_thumbpath = q04Var.getString(25);
            lVar.field_talker = "";
            lVar.field_needStorage = true;
            m2.j(str, "upload fullthumb file length " + w6.l(q04Var.getString(25)), null);
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 120;
            lVar.B = 300;
            lVar.field_priority = 2;
            this.f320922p.add(lVar.field_mediaId);
            Map map = this.f320921o;
            String field_mediaId = lVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f320928v).add(lVar);
        }
        return 0;
    }
}
