package pm2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStage$feedDeleteListener$1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import dl.ea;
import dl2.s;
import dl2.t;
import fk2.i4;
import fk2.k2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import pm2.r;
import pm2.u;
import pm2.w;
import wq4.q04;
import wq4.ul5;
import wq4.v04;
import wq4.vt2;
import xv.z;

/* loaded from: classes13.dex */
public final class u extends km2.e {

    /* renamed from: z */
    public static final p f328865z = new p(null);

    /* renamed from: h */
    public final FinderItem f328866h;

    /* renamed from: i */
    public final v04 f328867i;

    /* renamed from: m */
    public final Map f328868m;

    /* renamed from: n */
    public final ConcurrentLinkedQueue f328869n;

    /* renamed from: o */
    public long f328870o;

    /* renamed from: p */
    public boolean f328871p;

    /* renamed from: q */
    public final List f328872q;

    /* renamed from: r */
    public boolean f328873r;

    /* renamed from: s */
    public final List f328874s;

    /* renamed from: t */
    public final List f328875t;

    /* renamed from: u */
    public byte[] f328876u;

    /* renamed from: v */
    public lm2.g f328877v;

    /* renamed from: w */
    public final CountDownLatch f328878w;

    /* renamed from: x */
    public final FinderUploadStage$feedDeleteListener$1 f328879x;

    /* renamed from: y */
    public final q f328880y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStage$feedDeleteListener$1] */
    public u(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328866h = finderObj;
        this.f328867i = finderObj.field_postinfo;
        this.f328868m = new LinkedHashMap();
        this.f328869n = new ConcurrentLinkedQueue();
        this.f328872q = new ArrayList();
        this.f328874s = new ArrayList();
        this.f328875t = new ArrayList();
        this.f328877v = new w(finderObj, 2);
        this.f328878w = new CountDownLatch(1);
        final b0 b0Var = b0.f50648d;
        this.f328879x = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStage$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                if (j16 == 0) {
                    return false;
                }
                u uVar = this.f122706d;
                if (j16 != uVar.f328866h.getLocalId()) {
                    return false;
                }
                m2.j("LogPost.FinderUploadStage", "feedDeleteListener localId:" + eaVar.f212691b, null);
                s sVar = t.f214868a;
                FinderItem finderItem = uVar.f328866h;
                if (sVar.k(finderItem.getLocalId())) {
                    return false;
                }
                uVar.f328871p = true;
                uVar.t(100);
                v.J(null, new r(uVar));
                u.l(uVar, new w(finderItem, 1));
                return false;
            }
        };
        this.f328880y = new q(this);
    }

    public static final boolean k(u uVar, String str) {
        LinkedList linkedList;
        Object next;
        vt2 video_tmpl_info;
        FinderObjectDesc objectDesc = uVar.f328866h.getFeedObject().getObjectDesc();
        ul5 ul5Var = (objectDesc == null || (video_tmpl_info = objectDesc.getVideo_tmpl_info()) == null) ? null : video_tmpl_info.f412826n;
        if (ul5Var == null || (linkedList = ul5Var.f411751d) == null) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(z2.a((String) next), uVar.q(str))) {
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return false;
        }
        linkedList.set(linkedList.indexOf(str2), "");
        uVar.f328869n.remove(str);
        m2.j("LogPost.FinderUploadStage", "handleTemplateScyThumb upload fail target:" + str2 + " to mediaId:" + str, null);
        return true;
    }

    public static final void l(u uVar, lm2.g gVar) {
        uVar.f328879x.dead();
        uVar.f328877v = gVar;
        uVar.f328878w.countDown();
    }

    public static final void m(u uVar, int i16, q04 q04Var) {
        uVar.p(q04Var);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = uVar.f328866h;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setRetryCount(finderItem.getPostInfo().getInteger(1));
            finderFeedReportObject.setCdnEndTime(kc.c());
            if (i16 == 0) {
                finderFeedReportObject.getMediaList().add((FinderMediaReportObject) q04Var.getCustom(68));
            }
        }
    }

    public static /* synthetic */ void o(u uVar, String str, String str2, String str3, int i16, int i17, int i18, String str4, di5.l lVar, int i19, Object obj) {
        uVar.n(str, str2, str3, i16, i17, i18, (i19 & 64) != 0 ? null : str4, (i19 & 128) != 0 ? null : lVar);
    }

    @Override // lm2.g
    public int a() {
        return 3;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f328866h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 22L, 1L);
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
        boolean zIsLongVideo = this.f328866h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 22L, 1L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0565 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0593 A[SYNTHETIC] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.u.j():lm2.g");
    }

    public final void n(String str, String str2, String str3, int i16, int i17, int i18, String str4, di5.l lVar) {
        p pVar = f328865z;
        FinderItem finderItem = this.f328866h;
        q qVar = this.f328880y;
        char[] cArr = z2.f182641a;
        String strB = z2.b(str2.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        qm2.j jVar = qm2.j.f338101a;
        dm.l lVarA = pVar.a(finderItem, qVar, str, "upload_".concat(strB), str2, str3, i16, i17, i18, str4, lVar);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f328869n;
        concurrentLinkedQueue.add(lVarA.field_mediaId);
        Map map = this.f328868m;
        String field_mediaId = lVarA.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        map.put(field_mediaId, Float.valueOf(0.0f));
        m2.j("LogPost.FinderUploadStage", "[addCdnTaskInfo] before cancel " + lVarA.field_mediaId + " size:" + concurrentLinkedQueue.size() + " appType:" + lVarA.field_appType + " fileType:" + lVarA.field_fileType, null);
        ((wv.l) ((z) n0.c(z.class))).ma(lVarA.field_mediaId);
        m2.j("LogPost.FinderUploadStage", "[addCdnTaskInfo] after cancel " + lVarA.field_mediaId + " size:" + concurrentLinkedQueue.size() + " appType:" + lVarA.field_appType + " fileType:" + lVarA.field_fileType, null);
        ((ArrayList) this.f328875t).add(lVarA);
    }

    public final void p(q04 q04Var) {
        f0 f0Var;
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - this.f328870o));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - this.f328870o));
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

    public final String q(String str) {
        return qm2.j.f338101a.j(str);
    }

    public final String r() {
        return "upload_" + this.f328866h.getLocalId();
    }

    public final void s(boolean z16, boolean z17) {
        FinderItem finderItem = this.f328866h;
        v04 v04Var = this.f328867i;
        try {
            if (z16) {
                k2 k2Var = k2.f230402a;
                kotlin.jvm.internal.o.g(finderItem, "finderItem");
                k2.u(k2Var, finderItem, "CDNUpload", null, null, 0, 0L, 60, null);
                v04Var.set(2, 1);
            } else {
                v04Var.set(2, 2);
            }
            v04Var.set(9, Long.valueOf(kc.a() - this.f328870o));
            finderItem.setPostInfo(v04Var);
            long j16 = v04Var.getLong(9);
            boolean zIsLongVideo = finderItem.isLongVideo();
            i4 i4Var = i4.f230364a;
            i4Var.d(1253L, 9L, 1L, zIsLongVideo);
            i4Var.d(1253L, 10L, j16, zIsLongVideo);
            dl2.t.f214868a.l(finderItem);
            km2.e.i(this, z16 ? "andr_CDN_Upload_Suc" : z17 ? "andr_CDN_Upload_Fail" : "andr_CDN_Upload_Check_Fail", this.f328866h, 0, null, 12, null);
        } catch (Exception e16) {
            m2.n("LogPost.FinderUploadStage", e16, "", new Object[0]);
        }
    }

    public final void t(int i16) {
        FinderFeedReportObject finderFeedReportObject = this.f328866h.field_reportObject;
        if (finderFeedReportObject == null) {
            return;
        }
        finderFeedReportObject.setUploadLogicError(i16);
    }

    public final int u(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(16))) {
            if (!x8.K0(q04Var.getString(23))) {
                m2.j("LogPost.FinderUploadStage", "mediaObject svr_coverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(16))) {
                m2.j("LogPost.FinderUploadStage", "upload failed, coverUrl not exist, " + q04Var.getString(16), null);
                return 5;
            }
            m2.j("LogPost.FinderUploadStage", "upload cover file length " + w6.l(q04Var.getString(16)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(16), q04Var.getString(16), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int v(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(41))) {
            if (!x8.K0(q04Var.getString(40))) {
                m2.j("LogPost.FinderUploadStage", "mediaObject svr_fullCoverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(41))) {
                m2.j("LogPost.FinderUploadStage", "upload failed, fullCoverUrl not exist, " + q04Var.getString(41), null);
                return 0;
            }
            m2.j("LogPost.FinderUploadStage", "upload fullCover file length " + w6.l(q04Var.getString(41)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(41), q04Var.getString(41), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int w(q04 q04Var) {
        if (!x8.K0(q04Var.getString(25))) {
            if (!x8.K0(q04Var.getString(27))) {
                m2.j("LogPost.FinderUploadStage", "mediaObject svr_fullThumbUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(25))) {
                m2.j("LogPost.FinderUploadStage", "upload failed, fullThumbUrl not exist, " + q04Var.getString(25), null);
                return 6;
            }
            m2.j("LogPost.FinderUploadStage", "upload fullthumb file length " + w6.l(q04Var.getString(25)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(25), q04Var.getString(25), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }

    public final int x(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(62))) {
            if (!x8.K0(q04Var.getString(65))) {
                m2.j("LogPost.FinderUploadStage", "mediaObject svr_shareCoverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(62))) {
                m2.j("LogPost.FinderUploadStage", "upload failed, shareCoverUrl not exist, " + q04Var.getString(62), null);
                return 7;
            }
            m2.j("LogPost.FinderUploadStage", "upload shareCover file length " + w6.l(q04Var.getString(62)), null);
            o(this, "task_FinderUploadTask_2", q04Var.getString(62), q04Var.getString(62), 20304, 120, 300, null, null, 192, null);
        }
        return 0;
    }
}
