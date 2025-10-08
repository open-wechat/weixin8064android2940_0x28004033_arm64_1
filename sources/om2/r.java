package om2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStage$draftModifyListener$1;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import om2.c;
import om2.r;
import wk5.i0;
import wq4.q04;
import wq4.v04;

/* loaded from: classes13.dex */
public final class r extends km2.e {
    public final n A;

    /* renamed from: h, reason: collision with root package name */
    public final e30 f320983h;

    /* renamed from: i, reason: collision with root package name */
    public final String f320984i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderItem f320985m;

    /* renamed from: n, reason: collision with root package name */
    public final v04 f320986n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f320987o;

    /* renamed from: p, reason: collision with root package name */
    public final ConcurrentLinkedQueue f320988p;

    /* renamed from: q, reason: collision with root package name */
    public long f320989q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f320990r;

    /* renamed from: s, reason: collision with root package name */
    public final List f320991s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f320992t;

    /* renamed from: u, reason: collision with root package name */
    public final List f320993u;

    /* renamed from: v, reason: collision with root package name */
    public final List f320994v;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f320995w;

    /* renamed from: x, reason: collision with root package name */
    public lm2.g f320996x;

    /* renamed from: y, reason: collision with root package name */
    public final CountDownLatch f320997y;

    /* renamed from: z, reason: collision with root package name */
    public final FinderDraftUploadStage$draftModifyListener$1 f320998z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStage$draftModifyListener$1] */
    public r(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320983h = draftItem;
        this.f320984i = "LogPost.FinderDraftUploadStage";
        FinderItem finderItemY0 = draftItem.y0();
        this.f320985m = finderItemY0;
        this.f320986n = finderItemY0.getPostInfo();
        this.f320987o = new LinkedHashMap();
        this.f320988p = new ConcurrentLinkedQueue();
        this.f320991s = new ArrayList();
        this.f320993u = new ArrayList();
        this.f320994v = new ArrayList();
        this.f320996x = new c(draftItem, 2);
        this.f320997y = new CountDownLatch(1);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f320998z = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStage$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                bb bbVar = event.f51617g;
                if (!(bbVar != null && bbVar.f212411a == 0)) {
                    r rVar = this.f122699d;
                    if (bbVar != null && bbVar.f212411a == rVar.f320983h.field_localId) {
                        String str = rVar.f320984i;
                        StringBuilder sb6 = new StringBuilder("draftModifyListener cancel localId:");
                        e30 e30Var = rVar.f320983h;
                        sb6.append(e30Var.field_localId);
                        sb6.append(", ");
                        sb6.append(e30Var.field_objectId);
                        sb6.append(" modifyType:");
                        sb6.append(bbVar != null ? Integer.valueOf(bbVar.f212412b) : null);
                        m2.j(str, sb6.toString(), null);
                        rVar.f320990r = true;
                        v.J(null, new om2.o(rVar));
                        r.l(rVar, new c(e30Var, 3));
                    }
                }
                return false;
            }
        };
        this.A = new n(this);
    }

    public static final String k(r rVar, String str) {
        rVar.getClass();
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

    public static final void l(r rVar, lm2.g gVar) {
        m2.j(rVar.f320984i, "", null);
        rVar.f320998z.dead();
        rVar.f320996x = gVar;
        rVar.f320997y.countDown();
    }

    public static final void m(r rVar, int i16, q04 q04Var) {
        rVar.p(q04Var);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = rVar.f320985m;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setRetryCount(finderItem.getPostInfo().getInteger(1));
            finderFeedReportObject.setCdnEndTime(kc.c());
            if (i16 == 0) {
                finderFeedReportObject.getMediaList().add((FinderMediaReportObject) q04Var.getCustom(68));
            }
        }
    }

    public static /* synthetic */ void o(r rVar, String str, String str2, String str3, int i16, int i17, int i18, String str4, di5.l lVar, int i19, Object obj) {
        rVar.n(str, str2, str3, i16, i17, i18, (i19 & 64) != 0 ? null : str4, (i19 & 128) != 0 ? null : lVar);
    }

    public static void q(r rVar, boolean z16, boolean z17, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? false : z17;
        FinderItem finderItem = rVar.f320985m;
        v04 v04Var = rVar.f320986n;
        if (!z16) {
            try {
                v04Var.set(2, 2);
            } catch (Exception e16) {
                m2.n(rVar.f320984i, e16, "", new Object[0]);
                return;
            }
        }
        v04Var.set(9, Long.valueOf(kc.a() - rVar.f320989q));
        finderItem.setPostInfo(v04Var);
        long j16 = v04Var.getLong(9);
        boolean zIsLongVideo = finderItem.isLongVideo();
        fk2.c0 c0Var = fk2.c0.f230224a;
        c0Var.d(1718L, 9L, 1L, zIsLongVideo);
        c0Var.d(1718L, 10L, j16, zIsLongVideo);
        dl2.n.f214857a.b(rVar.f320983h);
        km2.e.i(rVar, z16 ? "andr_CDN_Upload_Suc" : z18 ? "andr_CDN_Upload_Fail" : "andr_CDN_Upload_Check_Fail", rVar.f320985m, 0, null, 12, null);
    }

    @Override // lm2.g
    public int a() {
        return 3;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f320985m.isLongVideo();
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
        boolean zIsLongVideo = this.f320985m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 22L, 1L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0440 A[SYNTHETIC] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.r.j():lm2.g");
    }

    public final void n(String str, String str2, String str3, int i16, int i17, int i18, String str4, di5.l lVar) {
        pm2.p pVar = pm2.u.f328865z;
        FinderItem finderItem = this.f320985m;
        n nVar = this.A;
        char[] cArr = z2.f182641a;
        String strB = z2.b(str2.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        dm.l lVarA = pVar.a(finderItem, nVar, str, "uploaddraft_".concat(strB), str2, str3, i16, i17, i18, str4, lVar);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f320988p;
        concurrentLinkedQueue.add(lVarA.field_mediaId);
        Map map = this.f320987o;
        String field_mediaId = lVarA.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        map.put(field_mediaId, Float.valueOf(0.0f));
        String str5 = "[addCdnTaskInfo] before cancel " + lVarA.field_mediaId + " size:" + concurrentLinkedQueue.size() + " appType:" + lVarA.field_appType + " fileType:" + lVarA.field_fileType;
        String str6 = this.f320984i;
        m2.j(str6, str5, null);
        ((wv.l) ((xv.z) n0.c(xv.z.class))).ma(lVarA.field_mediaId);
        m2.j(str6, "[addCdnTaskInfo] after cancel " + lVarA.field_mediaId + " size:" + concurrentLinkedQueue.size() + " appType:" + lVarA.field_appType + " fileType:" + lVarA.field_fileType, null);
        ((ArrayList) this.f320994v).add(lVarA);
    }

    public final void p(q04 q04Var) {
        f0 f0Var;
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - this.f320989q));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - this.f320989q));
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

    public final int r(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(16))) {
            boolean zK0 = x8.K0(q04Var.getString(23));
            String str = this.f320984i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_coverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(16))) {
                m2.j(str, "upload failed, coverUrl not exist, " + q04Var.getString(16), null);
                return 5;
            }
            m2.j(str, "upload cover file length " + w6.l(q04Var.getString(16)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(16), q04Var.getString(16), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int s(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(41))) {
            boolean zK0 = x8.K0(q04Var.getString(40));
            String str = this.f320984i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_fullCoverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(41))) {
                m2.j(str, "upload failed, fullCoverUrl not exist, " + q04Var.getString(41), null);
                return 0;
            }
            m2.j(str, "upload fullCover file length " + w6.l(q04Var.getString(41)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(41), q04Var.getString(41), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int t(q04 q04Var) {
        if (!x8.K0(q04Var.getString(25))) {
            boolean zK0 = x8.K0(q04Var.getString(27));
            String str = this.f320984i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_fullThumbUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(25))) {
                m2.j(str, "upload failed, fullThumbUrl not exist, " + q04Var.getString(25), null);
                return 6;
            }
            m2.j(str, "upload fullthumb file length " + w6.l(q04Var.getString(25)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(25), q04Var.getString(25), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int u(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(62))) {
            boolean zK0 = x8.K0(q04Var.getString(65));
            String str = this.f320984i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_shareCoverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(62))) {
                m2.j(str, "upload failed, shareCoverUrl not exist, " + q04Var.getString(62), null);
                return 7;
            }
            m2.j(str, "upload shareCoverUrl file length " + w6.l(q04Var.getString(62)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(62), q04Var.getString(62), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }
}
