package t33;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import j23.r;
import j23.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import l23.a0;
import l23.h0;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class p implements r {

    /* renamed from: a */
    public final int f360611a;

    /* renamed from: b */
    public final Long f360612b;

    /* renamed from: c */
    public final String f360613c;

    /* renamed from: e */
    public final ArrayList f360615e = new ArrayList();

    /* renamed from: g */
    public final ArrayList f360617g = new ArrayList();

    /* renamed from: d */
    public final String f360614d = ((h4) n0.c(h4.class)).p8();

    /* renamed from: f */
    public final Map f360616f = new Hashtable(10);

    public p(String str) {
        this.f360611a = ((i5) ((v3) n0.c(v3.class))).aa(str).f276211c;
        this.f360612b = Long.valueOf(((i5) ((v3) n0.c(v3.class))).aa(str).f276210b);
        String strI = w6.i(u33.l.b(), true);
        this.f360613c = strI;
        m2.j("MicroMsg.MagicBrushNetworkDownload", "lm: FILE_PATH_BASE %s", strI);
    }

    @Override // j23.r
    public s a(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.f360617g) {
            Iterator it = this.f360617g.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                if (str.equals(jVar.f360589t)) {
                    return jVar;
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
        this.f360615e.add(sVar.getTaskId());
        e(sVar.getTaskId());
        sVar.a();
    }

    @Override // j23.r
    public void c(h0 h0Var, String str, a0 a0Var, int i16, String str2, String str3, j23.n0 n0Var) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        String strOptString = a0Var.optString("url");
        m2.j("MicroMsg.MagicBrushNetworkDownload", "download taskId:%s url:%s", str2, strOptString);
        synchronized (this.f360617g) {
            if (this.f360617g.size() >= this.f360611a) {
                n0Var.c(300007, "fail:network exceed max task count", null, null);
                m2.j("MicroMsg.MagicBrushNetworkDownload", "exceed max task count mDownloadTaskList.size():%d,mMaxConnected:%d", Integer.valueOf(this.f360617g.size()), Integer.valueOf(this.f360611a));
                return;
            }
            HashMap map = new HashMap();
            try {
                JSONObject jSONObjectOptJSONObject = a0Var.optJSONObject("header");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (next != null) {
                            map.put(next.toLowerCase(), jSONObjectOptJSONObject.getString(next));
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MagicBrushNetworkUtil", e16, "Exception: get header error", new Object[0]);
            }
            String strOptString2 = a0Var.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
            String str4 = this.f360613c + z2.a(strOptString) + "temp" + System.currentTimeMillis();
            boolean zOptBoolean = a0Var.optBoolean("enableHttp2", false);
            boolean zOptBoolean2 = a0Var.optBoolean("enableQuic", false);
            boolean zOptBoolean3 = a0Var.optBoolean("enableCache", false);
            boolean zOptBoolean4 = a0Var.optBoolean("enableProfile", true);
            m2.j("MicroMsg.MagicBrushNetworkDownload", "download taskId %s,useHttp2 %b, useQuic %b, useMemoryCache %b, useProfile %b", str2, Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean4));
            j jVar = new j(h0Var, str, strOptString, str4, strOptString2, this.f360614d, zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, new o(this, str2, n0Var));
            jVar.f360585p = map;
            jVar.f360586q = i16;
            jVar.f360579g = true;
            jVar.f360587r = this.f360612b.longValue();
            jVar.f360589t = str2;
            jVar.f360592w = str3;
            synchronized (this.f360617g) {
                this.f360617g.add(jVar);
            }
            synchronized (this.f360616f) {
                if (((Hashtable) this.f360616f).containsKey(strOptString)) {
                    concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f360616f).get(strOptString);
                } else {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    ((Hashtable) this.f360616f).put(strOptString, concurrentLinkedQueue);
                }
                concurrentLinkedQueue.offer(jVar);
            }
            if (((Hashtable) this.f360616f).get(strOptString) == null || ((ConcurrentLinkedQueue) ((Hashtable) this.f360616f).get(strOptString)).size() <= 1) {
                ((t0) t0.f344539d).h(new n(this, strOptString), "magicbrush_download_thread");
            } else {
                m2.j("MicroMsg.MagicBrushNetworkDownload", "hy: more than one same url in the queue, just add and wait", null);
            }
        }
    }

    @Override // j23.r
    public boolean d(String str) {
        return this.f360615e.contains(str);
    }

    public final void e(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.f360617g) {
            Iterator it = this.f360617g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                j jVar = (j) it.next();
                if (str.equals(jVar.f360589t)) {
                    this.f360617g.remove(jVar);
                    break;
                }
            }
        }
    }
}
