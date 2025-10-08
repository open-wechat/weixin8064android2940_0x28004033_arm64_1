package t33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import j23.r;
import j23.s;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import l23.a0;
import l23.h0;
import rd5.t0;

/* loaded from: classes8.dex */
public class m implements r {

    /* renamed from: a */
    public final int f360601a;

    /* renamed from: c */
    public final ArrayList f360603c = new ArrayList();

    /* renamed from: e */
    public final ArrayList f360605e = new ArrayList();

    /* renamed from: d */
    public final Map f360604d = new Hashtable(10);

    /* renamed from: b */
    public final String f360602b = w6.i(u33.l.b(), true);

    public m(String str) {
        this.f360601a = ((i5) ((v3) n0.c(v3.class))).aa(str).f276211c;
    }

    @Override // j23.r
    public s a(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.f360605e) {
            Iterator it = this.f360605e.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (str.equals(dVar.f360565s)) {
                    return dVar;
                }
            }
            return null;
        }
    }

    @Override // j23.r
    public void b(s sVar) {
        if (sVar == null) {
            return;
        }
        this.f360603c.add(sVar.getTaskId());
        e(sVar.getTaskId());
        sVar.a();
    }

    @Override // j23.r
    public void c(h0 h0Var, String str, a0 a0Var, int i16, String str2, String str3, j23.n0 n0Var) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        String strOptString = a0Var.optString("url");
        m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "download taskId:%s url:%s", str2, strOptString);
        synchronized (this.f360605e) {
            if (this.f360605e.size() >= this.f360601a) {
                n0Var.c(300007, "fail:network exceed max task count", null, null);
                m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "exceed max task count mDownloadTaskList.size():%d,mMaxConnected:%d", Integer.valueOf(this.f360605e.size()), Integer.valueOf(this.f360601a));
                return;
            }
            String str4 = this.f360602b;
            String str5 = z2.a(strOptString) + "temp" + System.currentTimeMillis();
            int iOptInt = a0Var.optInt("fileType", 0);
            z2.b(strOptString.getBytes());
            System.currentTimeMillis();
            m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "download taskId %s,fileDir %s, fileName %s, fileType %d", str2, str4, str5, Integer.valueOf(iOptInt));
            d dVar = new d(str, strOptString, str5, str4, iOptInt, new l(this, str2, n0Var));
            dVar.f360563q = i16;
            dVar.f360554e = true;
            dVar.f360565s = str2;
            dVar.f360567u = str3;
            synchronized (this.f360605e) {
                this.f360605e.add(dVar);
            }
            synchronized (this.f360604d) {
                if (((Hashtable) this.f360604d).containsKey(strOptString)) {
                    concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f360604d).get(strOptString);
                } else {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    ((Hashtable) this.f360604d).put(strOptString, concurrentLinkedQueue);
                }
                concurrentLinkedQueue.offer(dVar);
            }
            if (((Hashtable) this.f360604d).get(strOptString) == null || ((ConcurrentLinkedQueue) ((Hashtable) this.f360604d).get(strOptString)).size() <= 1) {
                ((t0) t0.f344539d).h(new k(this, strOptString), "magicbrush_cdndownload_thread");
            } else {
                m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "hy: more than one same url in the queue, just add and wait", null);
            }
        }
    }

    @Override // j23.r
    public boolean d(String str) {
        return this.f360603c.contains(str);
    }

    public final void e(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.f360605e) {
            Iterator it = this.f360605e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d dVar = (d) it.next();
                if (str.equals(dVar.f360565s)) {
                    this.f360605e.remove(dVar);
                    break;
                }
            }
        }
    }
}
