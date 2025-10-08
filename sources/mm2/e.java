package mm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import fk2.k2;
import fk2.y4;
import j42.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import lm2.g;
import nt0.kc;
import oh5.f0;
import ph5.n0;
import qm2.j;
import wk5.i0;
import wq4.bb2;
import wq4.bd2;
import wq4.nc5;
import wq4.q04;
import wq4.ul5;
import wq4.v04;
import wq4.vt2;

/* loaded from: classes13.dex */
public abstract class e extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final FinderItem f305893h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f305894i;

    /* renamed from: m, reason: collision with root package name */
    public final v04 f305895m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f305896n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentLinkedQueue f305897o;

    /* renamed from: p, reason: collision with root package name */
    public long f305898p;

    /* renamed from: q, reason: collision with root package name */
    public final List f305899q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f305900r;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f305901s;

    /* renamed from: t, reason: collision with root package name */
    public final CountDownLatch f305902t;

    /* renamed from: u, reason: collision with root package name */
    public final c f305903u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderItem finderObj, String taskId) {
        super(taskId);
        o.g(finderObj, "finderObj");
        o.g(taskId, "taskId");
        this.f305893h = finderObj;
        this.f305895m = finderObj.field_postinfo;
        this.f305896n = new LinkedHashMap();
        this.f305897o = new ConcurrentLinkedQueue();
        this.f305899q = new ArrayList();
        this.f305902t = new CountDownLatch(1);
        this.f305903u = new c(this);
    }

    public static final boolean k(e eVar, String str) {
        LinkedList linkedList;
        Object next;
        vt2 video_tmpl_info;
        FinderObjectDesc objectDesc = eVar.f305893h.getFeedObject().getObjectDesc();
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
            if (o.b(z2.a((String) next), eVar.v(str))) {
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return false;
        }
        linkedList.set(linkedList.indexOf(str2), "");
        eVar.f305897o.remove(str);
        m2.j(eVar.r(), "handleTemplateScyThumb upload fail target:" + str2 + " to mediaId:" + str, null);
        return true;
    }

    public final void A(boolean z16, boolean z17) {
        FinderItem finderItem = this.f305893h;
        v04 v04Var = this.f305895m;
        try {
            if (z16) {
                k2 k2Var = k2.f230402a;
                o.g(finderItem, "finderItem");
                k2.u(k2Var, finderItem, "CDNUpload", null, null, 0, 0L, 60, null);
                v04Var.set(2, 1);
            } else {
                v04Var.set(2, 2);
            }
            v04Var.set(9, Long.valueOf(kc.a() - this.f305898p));
            finderItem.setPostInfo(v04Var);
            o().c().b(v04Var.getLong(9), finderItem.isLongVideo());
            w();
            km2.e.i(this, z16 ? "andr_CDN_Upload_Suc" : z17 ? "andr_CDN_Upload_Fail" : "andr_CDN_Upload_Check_Fail", this.f305893h, 0, null, 12, null);
        } catch (Exception e16) {
            m2.n(r(), e16, "", new Object[0]);
        }
    }

    public final void B(int i16, q04 updateMedia) {
        o.g(updateMedia, "updateMedia");
        l(updateMedia);
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) updateMedia.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setCdnUploadRetCode(i16);
        }
        FinderItem finderItem = this.f305893h;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setRetryCount(finderItem.getPostInfo().getInteger(1));
            finderFeedReportObject.setCdnEndTime(kc.c());
            if (i16 == 0) {
                finderFeedReportObject.getMediaList().add((FinderMediaReportObject) updateMedia.getCustom(68));
            }
        }
    }

    @Override // lm2.g
    public int a() {
        return 3;
    }

    @Override // lm2.m
    public void d(g nextStage) {
        o.g(nextStage, "nextStage");
        o().a().c(this.f305893h.isLongVideo());
    }

    @Override // lm2.m
    public void e(g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(g nextStage) {
        o.g(nextStage, "nextStage");
        o().a().c(this.f305893h.isLongVideo());
    }

    @Override // km2.e
    public g j() throws InterruptedException {
        bd2 feedBgmInfo;
        bb2 bb2Var;
        String string;
        Object next;
        String str = "";
        n().alive();
        z();
        String strR = r();
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f305893h;
        sb6.append(finderItem.getLocalId());
        m2.j(strR, sb6.toString(), null);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.t().p()).intValue() > 0) {
            String str2 = z.f182616a;
        }
        if (((Number) a20Var.i0().p()).intValue() == 2) {
            return m();
        }
        u();
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(3);
        }
        this.f305898p = kc.c();
        LinkedList<q04> linkedList = new LinkedList();
        if (finderItem.isLongVideo()) {
            ((ArrayList) this.f305899q).addAll(finderItem.getMediaList());
        }
        linkedList.addAll(finderItem.getMediaList());
        if (!t()) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                q04 q04Var = (q04) next;
                if (q04Var.getInteger(2) == 4 || q04Var.getInteger(2) == 2) {
                    break;
                }
            }
            q04 q04Var2 = (q04) next;
            if (q04Var2 != null) {
                this.f305901s = j0.a(q04Var2, finderItem.field_watermarkFlag);
            }
        }
        String strG = j.f338101a.g(finderItem.getFeedObject());
        v04 v04Var = this.f305895m;
        try {
            v04Var.set(2, 0);
            finderItem.setPostInfo(v04Var);
            w();
        } catch (Exception e16) {
            m2.n(r(), e16, "", new Object[0]);
        }
        boolean zT = t();
        j jVar = j.f338101a;
        FinderObject feedObject = finderItem.getFeedObject();
        o.g(feedObject, "feedObject");
        FinderObjectDesc objectDesc = feedObject.getObjectDesc();
        if (objectDesc != null && (feedBgmInfo = objectDesc.getFeedBgmInfo()) != null && (bb2Var = (bb2) feedBgmInfo.getCustom(0)) != null) {
            m2.j("LogPost.FinderMediaUploadManager", "hasBgm:" + feedBgmInfo.getInteger(2) + " mediaStreamingUrl:" + bb2Var.getString(5), null);
            if (feedBgmInfo.getInteger(2) == 1 && (string = bb2Var.getString(5)) != null) {
                if (!(!i0.w(string, "http", true))) {
                    string = null;
                }
                if (string != null) {
                    str = string;
                }
            }
        }
        String str3 = str;
        FinderObjectDesc objectDesc2 = finderItem.getFeedObject().getObjectDesc();
        vt2 video_tmpl_info = objectDesc2 != null ? objectDesc2.getVideo_tmpl_info() : null;
        d dVar = new d(this);
        c cdnCallback = this.f305903u;
        o.g(cdnCallback, "cdnCallback");
        q04 q04Var3 = (q04) n0.X(linkedList);
        jVar.d(q04Var3 != null ? q04Var3.getLong(59) : kc.c(), true);
        oh5.o oVarF = jVar.f(linkedList, cdnCallback, str3, zT, false, video_tmpl_info, strG, dVar);
        int iIntValue = ((Number) oVarF.f319915d).intValue();
        int iIntValue2 = ((Number) oVarF.f319916e).intValue();
        long jLongValue = ((Number) oVarF.f319917f).longValue();
        if (iIntValue == 1) {
            finderItem.setPostFailedAndNotRetry(0);
        }
        if (iIntValue > 0) {
            FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
            if (finderFeedReportObject2 != null) {
                finderFeedReportObject2.setUploadLogicError(iIntValue);
            }
            A(false, false);
            return m();
        }
        if (!zT) {
            for (q04 q04Var4 : linkedList) {
                if (q04Var4.getInteger(2) == 4) {
                    l(q04Var4);
                    FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var4.getCustom(68);
                    if (finderMediaReportObject != null) {
                        finderMediaReportObject.setIsBigFile(1);
                    }
                    FinderMediaReportObject finderMediaReportObject2 = (FinderMediaReportObject) q04Var4.getCustom(68);
                    if (finderMediaReportObject2 != null) {
                        finderMediaReportObject2.setCdnControl(0);
                    }
                }
            }
        }
        FinderFeedReportObject finderFeedReportObject3 = finderItem.field_reportObject;
        if (finderFeedReportObject3 != null) {
            finderFeedReportObject3.setUploadMediaTotalSize(jLongValue);
        }
        FinderFeedReportObject finderFeedReportObject4 = finderItem.field_reportObject;
        if (finderFeedReportObject4 != null) {
            j0.b(finderFeedReportObject4, "beginUpload");
        }
        if (iIntValue2 == 0) {
            A(true, false);
            return p();
        }
        o().a().b(finderItem.isLongVideo());
        this.f305902t.await();
        return q();
    }

    public final void l(q04 q04Var) {
        f0 f0Var;
        FinderMediaReportObject finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
        if (finderMediaReportObject != null) {
            finderMediaReportObject.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject.setMediaId(q04Var.getString(9));
            finderMediaReportObject.setCdnUploadTime((int) (kc.c() - this.f305898p));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
            finderMediaReportObject2.setMediaType(q04Var.getInteger(2));
            finderMediaReportObject2.setMediaId(q04Var.getString(9));
            finderMediaReportObject2.setCdnUploadTime((int) (kc.c() - this.f305898p));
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

    public abstract g m();

    public abstract IListener n();

    public abstract y4 o();

    public abstract g p();

    public abstract g q();

    public abstract String r();

    public final void s(String str, int i16) {
        bb2 bb2Var;
        Object next;
        bd2 feedBgmInfo;
        FinderItem finderItem = this.f305893h;
        Iterator<T> it = finderItem.getMediaList().iterator();
        while (true) {
            bb2Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((q04) next).getString(9), v(str))) {
                    break;
                }
            }
        }
        q04 q04Var = (q04) next;
        if (q04Var != null) {
            B(i16, q04Var);
        }
        A(false, true);
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc != null && (feedBgmInfo = objectDesc.getFeedBgmInfo()) != null) {
            bb2Var = (bb2) feedBgmInfo.getCustom(0);
        }
        if (bb2Var != null && o.b(z2.a(bb2Var.getString(5)), v(str))) {
            g0.INSTANCE.B(1530L, 3L, 1L);
        }
        x(m());
    }

    public final boolean t() {
        return !x8.K0(((nc5) this.f305893h.getPostInfo().getCustom(12)) != null ? r0.getString(2) : null);
    }

    public void u() {
        km2.e.i(this, "andr_CDN_Upload_Begin", this.f305893h, 0, null, 12, null);
    }

    public final String v(String str) {
        return j.f338101a.j(str);
    }

    public abstract void w();

    public final void x(g stage) {
        o.g(stage, "stage");
        n().dead();
        y(stage);
        this.f305902t.countDown();
    }

    public abstract void y(g gVar);

    public abstract void z();
}
