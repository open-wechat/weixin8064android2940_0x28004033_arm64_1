package defpackage;

import ah0.v;
import bv4.n0;
import com.tencent.maas.camstudio.MJCDNDownloadRequest;
import com.tencent.maas.camstudio.MJCDNUploadRequest;
import com.tencent.maas.camstudio.i;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.sdk.platformtools.m2;
import dm.l;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rj.k;
import wk5.c;
import wv.f;
import xv.x;

/* loaded from: classes6.dex */
public final class p implements i {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f323546d;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f323543a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f323544b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Object f323545c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final g f323547e = h.a(new n(this));

    @Override // com.tencent.maas.camstudio.i
    public void a(String taskKey) {
        o.g(taskKey, "taskKey");
        m2.e("MaasTemplateCdnManager", "should not reach here onCancelUpload", null);
    }

    @Override // com.tencent.maas.camstudio.i
    public void b(MJCDNDownloadRequest request) {
        o.g(request, "request");
        synchronized (this.f323545c) {
            LinkedHashSet linkedHashSet = this.f323543a;
            boolean z16 = false;
            if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (o.b(((MJCDNDownloadRequest) it.next()).f29377a, request.f29377a)) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                m2.e("MaasTemplateCdnManager", "already add to waiting tasks", null);
                return;
            }
            if (this.f323544b.containsKey(request.f29377a)) {
                m2.e("MaasTemplateCdnManager", "already add to running tasks", null);
                return;
            }
            if (this.f323544b.size() >= 6) {
                this.f323543a.add(request);
            } else {
                String str = request.f29379c;
                o.f(str, "getCDNURL(...)");
                String str2 = request.f29380d;
                o.f(str2, "getResultFilePath(...)");
                l lVarE = e(str, str2);
                HashMap map = this.f323544b;
                String field_mediaId = lVarE.field_mediaId;
                o.f(field_mediaId, "field_mediaId");
                String str3 = request.f29377a;
                o.f(str3, "getTaskKey(...)");
                map.put(field_mediaId, str3);
                String str4 = request.f29377a;
                o.f(str4, "getTaskKey(...)");
                g(lVarE, str4);
            }
        }
    }

    @Override // com.tencent.maas.camstudio.i
    public void c(MJCDNUploadRequest request) {
        o.g(request, "request");
        m2.e("MaasTemplateCdnManager", "should not reach here onBeginUpload", null);
    }

    @Override // com.tencent.maas.camstudio.i
    public void d(String taskKey) {
        o.g(taskKey, "taskKey");
        if (this.f323546d == null) {
            return;
        }
        Object obj = null;
        m2.j("MaasTemplateCdnManager", "on cancel ".concat(taskKey), null);
        synchronized (this.f323545c) {
            if (!v.b0(this.f323543a, new m(taskKey))) {
                Set setEntrySet = this.f323544b.entrySet();
                o.f(setEntrySet, "<get-entries>(...)");
                Iterator it = setEntrySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (o.b(((Map.Entry) next).getValue(), taskKey)) {
                        obj = next;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry != null) {
                    Object key = entry.getKey();
                    o.f(key, "<get-key>(...)");
                    String str = (String) key;
                    ((f) ((x) n0.c(x.class))).aa(str, new WeakReference((l) ((n) this.f323547e).getValue()));
                    this.f323544b.remove(str);
                    f();
                }
            }
        }
    }

    public final l e(String str, String str2) {
        dm.i iVar = new dm.i();
        iVar.f214947d = "task_FinderCdnDownloader";
        StringBuilder sb6 = new StringBuilder("finder-template-down-");
        byte[] bytes = ("" + str).getBytes(c.f393260a);
        o.f(bytes, "getBytes(...)");
        sb6.append(k.g(bytes));
        iVar.field_mediaId = sb6.toString();
        iVar.f214943x1 = str2;
        iVar.field_fullpath = str2;
        iVar.f214941v1 = new URL(str).getHost();
        iVar.f214940u1 = str;
        iVar.field_fileType = 5;
        iVar.field_talker = "";
        iVar.field_priority = 2;
        iVar.field_needStorage = true;
        iVar.field_isStreamMedia = false;
        iVar.field_appType = e2.CTRL_INDEX;
        iVar.field_bzScene = 2;
        return iVar;
    }

    public final void f() {
        synchronized (this.f323545c) {
            while (this.f323544b.size() < 6) {
                MJCDNDownloadRequest mJCDNDownloadRequest = (MJCDNDownloadRequest) v.Z(this.f323543a, new o(this));
                if (mJCDNDownloadRequest == null) {
                    return;
                }
                String str = mJCDNDownloadRequest.f29379c;
                o.f(str, "getCDNURL(...)");
                String str2 = mJCDNDownloadRequest.f29380d;
                o.f(str2, "getResultFilePath(...)");
                l lVarE = e(str, str2);
                HashMap map = this.f323544b;
                String field_mediaId = lVarE.field_mediaId;
                o.f(field_mediaId, "field_mediaId");
                String str3 = mJCDNDownloadRequest.f29377a;
                o.f(str3, "getTaskKey(...)");
                map.put(field_mediaId, str3);
                String str4 = mJCDNDownloadRequest.f29377a;
                o.f(str4, "getTaskKey(...)");
                g(lVarE, str4);
            }
        }
    }

    public final void g(l lVar, String str) {
        m2.j("MaasTemplateCdnManager", "add key " + str + " success", null);
        ((f) ((x) n0.c(x.class))).ma(lVar, new WeakReference((l) ((n) this.f323547e).getValue()));
    }
}
