package m02;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.network.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import nt0.kc;
import rd5.t0;
import rg0.j1;
import rj1.f0;
import sj1.u;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: c */
    public boolean f301652c;

    /* renamed from: e */
    public final s0 f301654e;

    /* renamed from: f */
    public Future f301655f;

    /* renamed from: g */
    public final Runnable f301656g;

    /* renamed from: a */
    public final ConcurrentLinkedDeque f301650a = new ConcurrentLinkedDeque();

    /* renamed from: b */
    public final ConcurrentHashMap f301651b = new ConcurrentHashMap();

    /* renamed from: d */
    public boolean f301653d = true;

    public i() {
        f fVar = new f(this);
        this.f301654e = fVar;
        this.f301656g = new h(this);
        if (!(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_fav_web_cache_open, 0) == 1)) {
            m2.j("MicroMsg.offline.FavOfflineService", "fav offline switch is close", null);
            return;
        }
        this.f301652c = w4.y(a3.f181960a);
        j1.n().a(fVar);
        e();
    }

    public static String a(String str) throws NoSuchAlgorithmException {
        String strG = rj.k.g(str.getBytes());
        if (x8.K0(strG)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("wcf://favoffline");
        int length = strG.length();
        int i16 = 0;
        while (i16 < length) {
            sb6.append('/');
            int i17 = i16 + 20;
            if (i17 < length) {
                sb6.append(strG.substring(i16, i17));
                i16 = i17;
            } else {
                sb6.append(strG.substring(i16, length));
                i16 = length;
            }
        }
        sb6.append("/");
        if (strG.length() > 20) {
            sb6.append(strG.substring(0, 20));
        } else {
            sb6.append(strG);
        }
        return sb6.toString();
    }

    public static void b(i iVar, String str) {
        iVar.getClass();
        n02.a aVarG0 = ((j02.e) n0.c(j02.e.class)).da().G0(str);
        if (aVarG0 != null) {
            m2.j("MicroMsg.offline.FavOfflineService", "addUnfinishedTask url:%s", str);
            iVar.f301650a.add(str);
            iVar.f301651b.put(str, aVarG0);
            iVar.f();
        }
    }

    public static String d(String str) {
        if (x8.K0(str)) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        int length = str.length();
        int i16 = 0;
        while (i16 < length) {
            sb6.append("/");
            int i17 = i16 + 20;
            if (i17 < length) {
                sb6.append(str.substring(i16, i17));
                i16 = i17;
            } else {
                sb6.append(str.substring(i16, length));
                i16 = length;
            }
        }
        return sb6.length() > 1 ? sb6.substring(1) : "null";
    }

    public void c(String str) {
        if (x8.K0(str)) {
            return;
        }
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_fav_web_cache_open, 0) == 1;
        boolean zO = ((f0) ((u) j1.s(u.class))).o(str);
        boolean z17 = ((j02.e) n0.c(j02.e.class)).da().G0(str) != null;
        m2.j("MicroMsg.offline.FavOfflineService", "add isOpen:%s isMpUrl:%s isOffline:%s", Boolean.valueOf(z16), Boolean.valueOf(zO), Boolean.valueOf(z17));
        if (z16 && zO && !z17) {
            n02.a aVar = new n02.a();
            aVar.field_url = str;
            aVar.field_favTime = kc.c();
            ((j02.e) n0.c(j02.e.class)).da().insert(aVar);
            m2.j("MicroMsg.offline.FavOfflineService", "add url:%s", str);
            n02.a aVarG0 = ((j02.e) n0.c(j02.e.class)).da().G0(str);
            if (aVarG0 != null) {
                this.f301650a.add(str);
                this.f301651b.put(str, aVarG0);
                f();
            }
        }
    }

    public final void e() {
        Cursor cursorL = ((j02.e) n0.c(j02.e.class)).da().f307913d.l("FavOffline", n02.a.G.f264827c, "status!=? and failNum<?", new String[]{"2", "5"}, null, null, "rowid");
        ArrayList<n02.a> arrayList = null;
        if (cursorL != null) {
            ArrayList arrayList2 = new ArrayList();
            while (cursorL.moveToNext()) {
                n02.a aVar = new n02.a();
                aVar.convertFrom(cursorL);
                arrayList2.add(aVar);
            }
            if (arrayList2.size() != 0) {
                arrayList = arrayList2;
            }
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f301650a;
        if (arrayList != null && arrayList.size() > 0) {
            for (n02.a aVar2 : arrayList) {
                if (aVar2 != null && !x8.K0(aVar2.field_url)) {
                    concurrentLinkedDeque.add(aVar2.field_url);
                    this.f301651b.put(aVar2.field_url, aVar2);
                }
            }
        }
        m2.j("MicroMsg.offline.FavOfflineService", "resetDownloadTask downloadUrlList.size:%s", Integer.valueOf(concurrentLinkedDeque.size()));
        f();
    }

    public void f() {
        if (this.f301650a.isEmpty()) {
            m2.j("MicroMsg.offline.FavOfflineService", "run() downloadUrlList is empty!", null);
            return;
        }
        Future future = this.f301655f;
        if (future == null || future.isDone()) {
            this.f301655f = ((t0) t0.f344539d).g(this.f301656g);
        }
    }
}
