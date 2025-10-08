package g00;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import hu0.d1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import ph5.h0;
import wq4.zk0;
import xv.y;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public h00.b f234511a;

    /* renamed from: b, reason: collision with root package name */
    public final String f234512b;

    /* renamed from: c, reason: collision with root package name */
    public final d1 f234513c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f234514d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f234515e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f234516f;

    /* renamed from: g, reason: collision with root package name */
    public String f234517g;

    /* renamed from: h, reason: collision with root package name */
    public String f234518h;

    /* renamed from: i, reason: collision with root package name */
    public i8 f234519i;

    public l(h00.b downloadFromScene, String dataId) {
        o.g(downloadFromScene, "downloadFromScene");
        o.g(dataId, "dataId");
        this.f234511a = downloadFromScene;
        this.f234512b = dataId;
        this.f234513c = new i(this);
        this.f234514d = new ArrayList();
    }

    public final void a(i00.a aVar) {
        if (aVar != null) {
            ArrayList arrayList = this.f234514d;
            boolean z16 = false;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (o.b(((WeakReference) it.next()).get(), aVar)) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                m2.j("MicroMsg.FileRecordMsgDownloadHelper", "callback: isExist", null);
            } else {
                arrayList.add(new WeakReference(aVar));
            }
        }
    }

    public final zk0 b(LinkedList linkedList, String str) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.I == 17) {
                LinkedList dataList = zk0Var.f416102p2.f410838f;
                o.f(dataList, "dataList");
                zk0 zk0VarB = b(dataList, str);
                if (zk0VarB != null) {
                    return zk0VarB;
                }
            }
            if (o.b(zk0Var.T, str)) {
                return zk0Var;
            }
        }
        return null;
    }

    public final void c(int i16, int i17, String errMsg, boolean z16) {
        o.g(errMsg, "errMsg");
        this.f234515e = false;
        ArrayList arrayList = this.f234514d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.b(i16, i17, errMsg, z16);
            }
        }
        h0.A(arrayList, k.f234510d);
        e();
    }

    public final void d(long j16, long j17) {
        ArrayList arrayList = this.f234514d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.a(j16, j17);
            }
        }
        h0.A(arrayList, k.f234510d);
    }

    public final void e() {
        String str;
        l lVar;
        ((wv.j) ((y) n0.c(y.class))).fa(this.f234513c);
        if (((d00.e) n0.c(d00.e.class)) != null && (str = this.f234517g) != null) {
            ConcurrentHashMap concurrentHashMap = f00.h.f224760i.a().f224763h;
            if (concurrentHashMap.containsKey(str) && (lVar = (l) concurrentHashMap.get(str)) != null) {
                lVar.f234514d.clear();
            }
            concurrentHashMap.remove(str);
        }
        this.f234515e = false;
    }
}
