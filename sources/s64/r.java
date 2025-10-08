package s64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f352323a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f352324b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f352325c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f352326d;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f352327e;

    public r() {
        new HashMap();
        new HashMap();
        this.f352325c = new HashMap();
        this.f352326d = new HashMap();
        this.f352327e = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ String a(r rVar) {
        rVar.getClass();
        return "MicroMsg.TP.CdnTaskController";
    }

    public static final HashMap b(r rVar) {
        HashMap map = rVar.f352323a;
        if (map.size() <= 0) {
            return null;
        }
        Object objClone = map.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.tencent.mm.cdn.keep_VideoTaskInfo>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.tencent.mm.cdn.keep_VideoTaskInfo> }");
        HashMap map2 = (HashMap) objClone;
        for (Map.Entry entry : map2.entrySet()) {
            dm.b bVar = new dm.b();
            rVar.h((String) entry.getKey(), bVar);
            rVar.f352325c.put(entry.getKey(), entry.getValue());
            rVar.f352326d.put(entry.getKey(), bVar);
        }
        return map2;
    }

    public static final int c(r rVar, String str, dm.c cVar) {
        dm.k kVar;
        rVar.getClass();
        int iBa = ((wv.a) ((xv.w) n0.c(xv.w.class))).Ba(str, cVar);
        dm.n nVar = (dm.n) rVar.f352324b.remove(str);
        if (nVar != null && (kVar = nVar.X) != null) {
            if (iBa == 0) {
                cVar.field_recvedTotalBytes = cVar.field_recvedBytes;
                kVar.y(str, cVar);
            } else {
                kVar.y(str, null);
            }
        }
        s.d(rVar.f352327e, str, iBa, cVar);
        StringBuilder sb6 = new StringBuilder("stopJniPreloadTask ");
        sb6.append(str);
        sb6.append(' ');
        sb6.append(iBa);
        sb6.append(" preloadCallback is null?");
        sb6.append((nVar != null ? nVar.X : null) == null);
        sb6.append(" result:");
        sb6.append(cVar);
        m2.j("MicroMsg.TP.CdnTaskController", sb6.toString(), null);
        return iBa;
    }

    public void d(a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f352327e;
        if (copyOnWriteArrayList.contains(callback)) {
            return;
        }
        copyOnWriteArrayList.add(callback);
    }

    public int e(String mediaId, long j16, long j17, int i16, u uVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        if (this.f352323a.containsKey(mediaId)) {
            ah0.v.N("MicroMsg.Cdn.ThreadName", new l(this, mediaId, j16, j17, i16, uVar));
            return 1;
        }
        m2.j("MicroMsg.TP.CdnTaskController", "requestVideoData not running id mediaId:" + mediaId + " offset:" + j16 + " length:" + j17, null);
        return 0;
    }

    public boolean f(dm.n task, v vVar) {
        kotlin.jvm.internal.o.g(task, "task");
        if (x8.K0(task.field_mediaId)) {
            m2.e("MicroMsg.TP.CdnTaskController", "add download task, but task mediaId is null.", null);
            return false;
        }
        m2.j("MicroMsg.TP.CdnTaskController", "startPreloadDownloadTask: " + task.field_mediaId + " current run tasks " + this.f352324b.size(), null);
        if (task.field_fileId == null) {
            task.field_fileId = "";
        }
        if (task.field_aesKey == null) {
            task.field_aesKey = "";
        }
        task.f214948e = false;
        ah0.v.N("MicroMsg.Cdn.ThreadName", new m(this, task, vVar));
        return true;
    }

    public boolean g(String mediaId, t createCallback, w wVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(createCallback, "createCallback");
        if (mediaId.length() == 0) {
            return false;
        }
        m2.j("MicroMsg.TP.CdnTaskController", "startStreamDownloadTaskAsync mediaId:".concat(mediaId), null);
        ah0.v.N("MicroMsg.Cdn.ThreadName", new n(createCallback, mediaId, this, wVar));
        return true;
    }

    public final int h(String str, dm.b bVar) {
        int iBa = ((wv.a) ((xv.w) n0.c(xv.w.class))).Ba(str, bVar);
        if (iBa == -21008 || iBa == -21007 || iBa == 0) {
            this.f352323a.remove(str);
        }
        s.d(this.f352327e, str, iBa, bVar);
        m2.j("MicroMsg.TP.CdnTaskController", "stopJniStreamTask " + str + ' ' + iBa, null);
        return iBa;
    }

    public boolean i(String mediaId, x xVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("MicroMsg.Cdn.ThreadName", new o(this, mediaId, xVar));
        return true;
    }

    public boolean j(String mediaId, y yVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.TP.CdnTaskController", "stopStreamDownloadTask " + mediaId + ' ' + yVar + " runningStreamTask:" + this.f352323a.size(), null);
        ah0.v.N("MicroMsg.Cdn.ThreadName", new p(this, mediaId, yVar));
        return true;
    }
}
