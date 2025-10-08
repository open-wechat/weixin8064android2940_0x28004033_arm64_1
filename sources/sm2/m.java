package sm2;

import ah0.v;
import aw0.s2;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvUploadStage$feedDeleteListener$1;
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
import dl.ea;
import dl2.s;
import dl2.t;
import f12.o2;
import fk2.i4;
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
import sm2.j;
import sm2.m;
import sm2.n;
import wk5.i0;
import wq4.q04;
import wq4.v04;

/* loaded from: classes13.dex */
public final class m extends km2.e {

    /* renamed from: h */
    public final FinderItem f357468h;

    /* renamed from: i */
    public final v04 f357469i;

    /* renamed from: m */
    public final Map f357470m;

    /* renamed from: n */
    public final ConcurrentLinkedQueue f357471n;

    /* renamed from: o */
    public long f357472o;

    /* renamed from: p */
    public boolean f357473p;

    /* renamed from: q */
    public final List f357474q;

    /* renamed from: r */
    public boolean f357475r;

    /* renamed from: s */
    public final List f357476s;

    /* renamed from: t */
    public final List f357477t;

    /* renamed from: u */
    public lm2.g f357478u;

    /* renamed from: v */
    public final CountDownLatch f357479v;

    /* renamed from: w */
    public final MvUploadStage$feedDeleteListener$1 f357480w;

    /* renamed from: x */
    public final i f357481x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvUploadStage$feedDeleteListener$1] */
    public m(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f357468h = finderObj;
        this.f357469i = finderObj.field_postinfo;
        this.f357470m = new LinkedHashMap();
        this.f357471n = new ConcurrentLinkedQueue();
        this.f357474q = new ArrayList();
        this.f357476s = new ArrayList();
        this.f357477t = new ArrayList();
        this.f357478u = new n(finderObj, 2);
        this.f357479v = new CountDownLatch(1);
        final b0 b0Var = b0.f50648d;
        this.f357480w = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvUploadStage$feedDeleteListener$1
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
                m mVar = this.f122710d;
                if (j16 != mVar.f357468h.getLocalId()) {
                    return false;
                }
                m2.j("LogPost.MvUploadStage", "feedDeleteListener localId:" + eaVar.f212691b, null);
                s sVar = t.f214868a;
                FinderItem finderItem = mVar.f357468h;
                if (sVar.k(finderItem.getLocalId())) {
                    return false;
                }
                mVar.f357473p = true;
                v.J(null, new j(mVar));
                m.l(mVar, new n(finderItem, 2));
                return false;
            }
        };
        this.f357481x = new i(this);
    }

    public static final String k(m mVar, String str) {
        mVar.getClass();
        boolean z16 = false;
        if (str != null && i0.w(str, "upload_", false)) {
            z16 = true;
        }
        if (z16) {
            String strSubstring = str.substring(7);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public static final void l(m mVar, lm2.g gVar) {
        mVar.f357480w.dead();
        mVar.f357478u = gVar;
        mVar.f357479v.countDown();
    }

    public static final void m(m mVar, int i16, q04 q04Var) {
        mVar.n(q04Var);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = mVar.f357468h;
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
        boolean zIsLongVideo = this.f357468h.isLongVideo();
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
        boolean zIsLongVideo = this.f357468h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 22L, 1L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0495 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sm2.m.j():lm2.g");
    }

    public final void n(q04 q04Var) {
        f0 f0Var;
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - this.f357472o));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - this.f357472o));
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
            m2.j("LogPost.MvUploadStage", "customHeader " + str2, null);
            lVar.N = str2;
        }
        return bVarC;
    }

    public final boolean p(q04 q04Var) {
        Iterator it = ((ArrayList) this.f357474q).iterator();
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
        return "upload_" + str;
    }

    public final String r() {
        return "upload_" + this.f357468h.getLocalId();
    }

    public final void s(boolean z16) {
        FinderItem finderItem = this.f357468h;
        v04 v04Var = this.f357469i;
        try {
            if (z16) {
                v04Var.set(2, 1);
            } else {
                v04Var.set(2, 2);
            }
            v04Var.set(9, Long.valueOf(kc.a() - this.f357472o));
            finderItem.setPostInfo(v04Var);
            long j16 = v04Var.getLong(9);
            boolean zIsLongVideo = finderItem.isLongVideo();
            i4 i4Var = i4.f230364a;
            i4Var.d(1253L, 9L, 1L, zIsLongVideo);
            i4Var.d(1253L, 10L, j16, zIsLongVideo);
            t.f214868a.n(finderItem);
        } catch (Exception e16) {
            m2.n("LogPost.MvUploadStage", e16, "", new Object[0]);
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
            if (!x8.K0(q04Var.getString(23))) {
                m2.j("LogPost.MvUploadStage", "mediaObject svr_coverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(16))) {
                m2.s("LogPost.MvUploadStage", "upload failed, coverUrl not exist, " + q04Var.getString(16), null);
                return 5;
            }
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f357481x;
            String strA = z2.a(q04Var.getString(16));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = q(strA);
            lVar.field_fullpath = q04Var.getString(16);
            lVar.field_thumbpath = q04Var.getString(16);
            lVar.field_talker = "";
            lVar.field_needStorage = true;
            m2.j("LogPost.MvUploadStage", "upload cover file length " + w6.l(q04Var.getString(16)), null);
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 120;
            lVar.B = 300;
            lVar.field_priority = 2;
            this.f357471n.add(lVar.field_mediaId);
            Map map = this.f357470m;
            String field_mediaId = lVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f357477t).add(lVar);
        }
        return 0;
    }

    public final int v(q04 q04Var) {
        if (!x8.K0(q04Var.getString(25))) {
            if (!x8.K0(q04Var.getString(27))) {
                m2.j("LogPost.MvUploadStage", "mediaObject svr_fullThumbUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(25))) {
                m2.s("LogPost.MvUploadStage", "upload failed, fullThumbUrl not exist, " + q04Var.getString(25), null);
                return 6;
            }
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f357481x;
            String strA = z2.a(q04Var.getString(25));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = q(strA);
            lVar.field_fullpath = q04Var.getString(25);
            lVar.field_thumbpath = q04Var.getString(25);
            lVar.field_talker = "";
            lVar.field_needStorage = true;
            m2.j("LogPost.MvUploadStage", "upload fullthumb file length " + w6.l(q04Var.getString(25)), null);
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 120;
            lVar.B = 300;
            lVar.field_priority = 2;
            this.f357471n.add(lVar.field_mediaId);
            Map map = this.f357470m;
            String field_mediaId = lVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f357477t).add(lVar);
        }
        return 0;
    }
}
