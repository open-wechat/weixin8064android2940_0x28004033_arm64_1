package tm2;

import ah0.v;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeUploadStage$feedDeleteListener$1;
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
import dm.l;
import fk2.i4;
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
import pm2.w;
import tm2.h;
import tm2.j;
import wk5.i0;
import wq4.q04;
import wq4.ul5;
import wq4.v04;
import wq4.vt2;

/* loaded from: classes13.dex */
public final class j extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final FinderItem f365873h;

    /* renamed from: i, reason: collision with root package name */
    public final String f365874i;

    /* renamed from: m, reason: collision with root package name */
    public final v04 f365875m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f365876n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentLinkedQueue f365877o;

    /* renamed from: p, reason: collision with root package name */
    public long f365878p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f365879q;

    /* renamed from: r, reason: collision with root package name */
    public final List f365880r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f365881s;

    /* renamed from: t, reason: collision with root package name */
    public final List f365882t;

    /* renamed from: u, reason: collision with root package name */
    public final List f365883u;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f365884v;

    /* renamed from: w, reason: collision with root package name */
    public lm2.g f365885w;

    /* renamed from: x, reason: collision with root package name */
    public final CountDownLatch f365886x;

    /* renamed from: y, reason: collision with root package name */
    public final NewLifeUploadStage$feedDeleteListener$1 f365887y;

    /* renamed from: z, reason: collision with root package name */
    public final g f365888z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeUploadStage$feedDeleteListener$1] */
    public j(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        o.g(finderObj, "finderObj");
        this.f365873h = finderObj;
        this.f365874i = "LogPost.FinderUploadStage";
        this.f365875m = finderObj.field_postinfo;
        this.f365876n = new LinkedHashMap();
        this.f365877o = new ConcurrentLinkedQueue();
        this.f365880r = new ArrayList();
        this.f365882t = new ArrayList();
        this.f365883u = new ArrayList();
        this.f365885w = new w(finderObj, 2);
        this.f365886x = new CountDownLatch(1);
        final b0 b0Var = b0.f50648d;
        this.f365887y = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeUploadStage$feedDeleteListener$1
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
                j jVar = this.f122712d;
                if (j16 != jVar.f365873h.getLocalId()) {
                    return false;
                }
                m2.j(jVar.f365874i, "feedDeleteListener localId:" + eaVar.f212691b, null);
                s sVar = t.f214868a;
                FinderItem finderItem = jVar.f365873h;
                if (sVar.k(finderItem.getLocalId())) {
                    return false;
                }
                jVar.f365879q = true;
                FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setUploadLogicError(100);
                }
                v.J(null, new h(jVar));
                j.l(jVar, new w(finderItem, 1));
                return false;
            }
        };
        this.f365888z = new g(this);
    }

    public static final boolean k(j jVar, String str) {
        LinkedList linkedList;
        Object next;
        vt2 video_tmpl_info;
        FinderObjectDesc objectDesc = jVar.f365873h.getFeedObject().getObjectDesc();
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
            if (o.b(z2.a((String) next), jVar.o(str))) {
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return false;
        }
        linkedList.set(linkedList.indexOf(str2), "");
        jVar.f365877o.remove(str);
        m2.j(jVar.f365874i, "handleTemplateScyThumb upload fail target:" + str2 + " to mediaId:" + str, null);
        return true;
    }

    public static final void l(j jVar, lm2.g gVar) {
        jVar.f365887y.dead();
        jVar.f365885w = gVar;
        jVar.f365886x.countDown();
    }

    public static final void m(j jVar, int i16, q04 q04Var) {
        f0 f0Var;
        jVar.getClass();
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - jVar.f365878p));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - jVar.f365878p));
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
        FinderMediaReportObject finderMediaReportObject3 = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject3 != null) {
            finderMediaReportObject3.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = jVar.f365873h;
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
        o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f365873h.isLongVideo();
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
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f365873h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 22L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 22L, 1L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0471 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x049f A[SYNTHETIC] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.j.j():lm2.g");
    }

    public final String n(String str) {
        return "upload_" + str;
    }

    public final String o(String str) {
        boolean z16 = false;
        if (str != null && i0.w(str, "upload_", false)) {
            z16 = true;
        }
        if (!z16) {
            return str == null ? "" : str;
        }
        String strSubstring = str.substring(7);
        o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void p(boolean z16, boolean z17) {
        FinderItem finderItem = this.f365873h;
        v04 v04Var = this.f365875m;
        try {
            if (z16) {
                v04Var.set(2, 1);
            } else {
                v04Var.set(2, 2);
            }
            v04Var.set(9, Long.valueOf(kc.a() - this.f365878p));
            o.d(v04Var);
            finderItem.setPostInfo(v04Var);
            long j16 = v04Var.getLong(9);
            boolean zIsLongVideo = finderItem.isLongVideo();
            i4 i4Var = i4.f230364a;
            i4Var.d(1253L, 9L, 1L, zIsLongVideo);
            i4Var.d(1253L, 10L, j16, zIsLongVideo);
            t.f214868a.l(finderItem);
            km2.e.i(this, z16 ? "andr_CDN_Upload_Suc" : z17 ? "andr_CDN_Upload_Fail" : "andr_CDN_Upload_Check_Fail", this.f365873h, 0, null, 12, null);
        } catch (Exception e16) {
            m2.n(this.f365874i, e16, "", new Object[0]);
        }
    }

    public final int q(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(16))) {
            boolean zK0 = x8.K0(q04Var.getString(23));
            String str = this.f365874i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_coverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(16))) {
                m2.j(str, "upload failed, coverUrl not exist, " + q04Var.getString(16), null);
                return 5;
            }
            l lVar = new l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f365888z;
            String strA = z2.a(q04Var.getString(16));
            o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = n(strA);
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
            this.f365877o.add(lVar.field_mediaId);
            Map map = this.f365876n;
            String field_mediaId = lVar.field_mediaId;
            o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f365883u).add(lVar);
        }
        return 0;
    }

    public final int r(q04 q04Var) {
        if (q04Var.getInteger(2) == 4 && !x8.K0(q04Var.getString(41))) {
            boolean zK0 = x8.K0(q04Var.getString(40));
            String str = this.f365874i;
            if (!zK0) {
                m2.j(str, "mediaObject svr_fullCoverUrl exist", null);
                return 0;
            }
            if (!w6.k(q04Var.getString(41))) {
                m2.j(str, "upload failed, fullCoverUrl not exist, " + q04Var.getString(41), null);
                return 0;
            }
            l lVar = new l();
            lVar.f214947d = "task_FinderUploadTask_2";
            lVar.f214949f = this.f365888z;
            String strA = z2.a(q04Var.getString(41));
            o.f(strA, "getMD5String(...)");
            lVar.field_mediaId = n(strA);
            lVar.field_fullpath = q04Var.getString(41);
            lVar.field_thumbpath = q04Var.getString(41);
            lVar.field_talker = "";
            lVar.field_needStorage = true;
            m2.j(str, "upload fullCover file length " + w6.l(q04Var.getString(41)), null);
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 120;
            lVar.B = 300;
            lVar.field_priority = 2;
            this.f365877o.add(lVar.field_mediaId);
            Map map = this.f365876n;
            String field_mediaId = lVar.field_mediaId;
            o.f(field_mediaId, "field_mediaId");
            map.put(field_mediaId, Float.valueOf(0.0f));
            ((ArrayList) this.f365883u).add(lVar);
        }
        return 0;
    }
}
