package p63;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import dm.n;
import j63.p;
import j63.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes14.dex */
public abstract class b implements Runnable {

    /* renamed from: n */
    public static final AtomicInteger f325279n = new AtomicInteger(0);

    /* renamed from: d */
    public final p f325280d;

    /* renamed from: e */
    public final o63.d f325281e;

    /* renamed from: f */
    public String f325282f;

    /* renamed from: g */
    public final String f325283g;

    /* renamed from: h */
    public final String f325284h;

    /* renamed from: i */
    public a f325285i;

    /* renamed from: m */
    public final i63.a f325286m;

    static {
        new AtomicInteger(0);
    }

    public b(p onePlayContext, o63.d mediaSource) {
        String str;
        o.g(onePlayContext, "onePlayContext");
        o.g(mediaSource, "mediaSource");
        this.f325280d = onePlayContext;
        this.f325281e = mediaSource;
        this.f325282f = "AbsMMMarsDownloaderTask";
        String str2 = mediaSource.f316882a;
        this.f325283g = str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append('_');
        if (this instanceof q63.d) {
            str = "mmdownload_" + f325279n.getAndIncrement();
        } else {
            str = Platform.UNKNOWN;
        }
        sb6.append(str);
        this.f325284h = sb6.toString();
        this.f325285i = a.f325272d;
        this.f325286m = ((q) onePlayContext).e();
    }

    public final void a(a toState) {
        o.g(toState, "toState");
        m2.j(b(), "changeTaskState from " + this.f325285i + " to " + toState, null);
        this.f325285i = toState;
    }

    public String b() {
        return ((q) this.f325280d).f(this.f325282f);
    }

    public final boolean c() {
        q63.c cVar;
        boolean z16 = false;
        if (this.f325285i == a.f325274f) {
            m2.s(b(), "startDownload return for state:" + this.f325285i, null);
            return false;
        }
        if (this.f325286m.a()) {
            m2.s(b(), "startDownload return for cacheCompete", null);
            return false;
        }
        n nVar = this.f325281e.f316888c;
        if (nVar.field_fileId == null) {
            nVar.field_fileId = "";
        }
        if (nVar.field_aesKey == null) {
            nVar.field_aesKey = "";
        }
        nVar.f214948e = false;
        q63.d dVar = (q63.d) this;
        p pVar = dVar.f325280d;
        if (((h) pVar.c()).e(dVar)) {
            nVar.T1 = dVar;
            dVar.f333482s = pVar.b();
            List listC = ((h) pVar.c()).c(dVar.f325283g);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) listC).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (true ^ o.b(((b) next).f325284h, dVar.f325284h)) {
                    arrayList.add(next);
                }
            }
            boolean z17 = !arrayList.isEmpty();
            o63.d mediaSource = dVar.f325281e;
            j63.f fVar = dVar.f333478o;
            if (z17) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    if (next2 instanceof q63.d) {
                        arrayList2.add(next2);
                    }
                }
                q63.d dVar2 = (q63.d) n0.V(arrayList2);
                m2.j(dVar.b(), "syncDownloadTaskState source:" + dVar + " x[isMoovReady:" + dVar.f333480q + " taskState:" + dVar.f325285i + "] to target:" + dVar2 + " x[isMoovReady:" + dVar2.f333480q + " taskState:" + dVar2.f325285i + ']', null);
                boolean z18 = dVar2.f333480q;
                if (z18 && !dVar.f333480q && (cVar = dVar2.f333481r) != null) {
                    dVar.f333481r = cVar;
                }
                dVar.f333480q = z18;
                a aVar = dVar2.f325285i;
                o.g(aVar, "<set-?>");
                dVar.f325285i = aVar;
                dVar.f333479p = dVar2.f333479p;
                if (dVar.f333481r != null) {
                    String strB = dVar.b();
                    StringBuilder sb6 = new StringBuilder("onMoovReady rePlay offset=");
                    q63.c cVar2 = dVar.f333481r;
                    o.d(cVar2);
                    sb6.append(cVar2.f333476a);
                    sb6.append(" length=");
                    q63.c cVar3 = dVar.f333481r;
                    o.d(cVar3);
                    sb6.append(cVar3.f333477b);
                    sb6.append(' ');
                    sb6.append(dVar);
                    m2.j(strB, sb6.toString(), null);
                    if (fVar != null) {
                        q63.c cVar4 = dVar.f333481r;
                        o.d(cVar4);
                        int i16 = (int) cVar4.f333476a;
                        q63.c cVar5 = dVar.f333481r;
                        o.d(cVar5);
                        int i17 = (int) cVar5.f333477b;
                        o.g(mediaSource, "mediaSource");
                        ((m63.a) fVar).f302887d.g(i16, i17, false);
                    }
                }
                m2.j(dVar.b(), "startDownloadInternal sync task:" + dVar + " list:" + arrayList, null);
            } else {
                q63.b bVar = dVar.f333482s;
                int iC = bVar != null ? bVar.c(nVar, nVar.f214980y1) : -111;
                if (iC == -21006) {
                    m2.s(dVar.b(), "startDownloadInternal duplicate download ret:" + iC + " task:" + nVar, null);
                    dVar.d();
                    q63.b bVar2 = dVar.f333482s;
                    iC = bVar2 != null ? bVar2.c(nVar, nVar.f214980y1) : -1111;
                    ((h) pVar.c()).e(dVar);
                }
                if (iC != 0) {
                    m2.j(dVar.b(), "startDownloadInternal failed ret:" + iC + " task:" + nVar, null);
                }
            }
            if (fVar != null) {
                o.g(mediaSource, "mediaSource");
                ((m63.a) fVar).f302887d.getClass();
            }
            m2.j(dVar.b(), "startDownloadInternal success task:" + nVar, null);
            z16 = true;
        } else {
            m2.s(dVar.b(), "startDownloadInternal failed for submitTask task:" + nVar, null);
        }
        if (z16) {
            a(a.f325274f);
        } else {
            a(a.f325277i);
        }
        return z16;
    }

    public String toString() {
        return ((q) this.f325280d).f(this.f325282f) + '.' + this.f325284h;
    }
}
