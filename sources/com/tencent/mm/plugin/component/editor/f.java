package com.tencent.mm.plugin.component.editor;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: d */
    public static final f f91130d = new f();

    /* renamed from: a */
    public final List f91131a = new ArrayList();

    /* renamed from: b */
    public final ConcurrentHashMap f91132b = new ConcurrentHashMap();

    /* renamed from: c */
    public final dm.j f91133c = new d(this);

    public static void a(f fVar, c cVar, b bVar) {
        Iterator it = ((ArrayList) fVar.f91131a).iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(cVar, bVar);
        }
    }

    public void b(e eVar) {
        List list = this.f91131a;
        if (((ArrayList) list).contains(eVar)) {
            return;
        }
        ((ArrayList) list).add(eVar);
    }

    public void c(c cVar) {
        ConcurrentHashMap concurrentHashMap = this.f91132b;
        if (concurrentHashMap.containsKey(cVar.f91113b)) {
            return;
        }
        String str = cVar.f91113b;
        concurrentHashMap.put(str, cVar);
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_EditorUI";
        nVar.f214949f = this.f91133c;
        nVar.field_mediaId = str;
        nVar.field_priority = 3;
        nVar.field_appType = CdnLogic.kGroupNoticeCDNAppType;
        nVar.field_bzScene = 2;
        int i16 = cVar.f91114c;
        boolean z16 = cVar.f91121j;
        String str2 = cVar.f91115d;
        if (z16) {
            nVar.f214948e = true;
            nVar.field_needStorage = true;
            nVar.field_totalLen = cVar.f91117f;
            nVar.field_aesKey = cVar.f91120i;
            nVar.field_fileId = cVar.f91119h;
            nVar.field_isStreamMedia = i16 == 4;
            nVar.field_fullpath = w6.i(str2, false);
            nVar.field_fileType = 20303;
            nVar.field_force_aeskeycdn = true;
            nVar.field_trysafecdn = false;
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(nVar);
        } else {
            nVar.f214948e = false;
            nVar.field_totalLen = cVar.f91117f;
            String str3 = cVar.f91119h;
            nVar.field_fileId = str3;
            nVar.f214975z = str3;
            nVar.D1 = str3;
            nVar.field_fullpath = w6.i(str2, false);
            String str4 = cVar.f91120i;
            nVar.field_aesKey = str4;
            nVar.P1 = str4;
            nVar.field_needStorage = true;
            nVar.field_isStreamMedia = i16 == 4;
            nVar.field_fileType = 20303;
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(nVar);
        }
        m2.j("MicroMsg.editor.EditorCdnManager", "startTransfer. CdnInfo: %s", cVar);
    }

    public void d() {
        ConcurrentHashMap concurrentHashMap = this.f91132b;
        if (concurrentHashMap.size() > 0) {
            for (c cVar : concurrentHashMap.values()) {
                boolean z16 = cVar.f91121j;
                String str = cVar.f91113b;
                if (z16) {
                    ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(str);
                    m2.j("MicroMsg.editor.EditorCdnManager", "cancelCurTask send: %s", str);
                } else {
                    ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
                    m2.j("MicroMsg.editor.EditorCdnManager", "cancelCurTask recv: %s", str);
                }
            }
            concurrentHashMap.clear();
        }
    }

    public void e(String str) {
        c cVar = (c) this.f91132b.get(str);
        if (cVar == null) {
            return;
        }
        boolean z16 = cVar.f91121j;
        String str2 = cVar.f91113b;
        if (z16) {
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(str2);
            m2.j("MicroMsg.editor.EditorCdnManager", "cancelCurTask send: %s", str2);
        } else {
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str2);
            m2.j("MicroMsg.editor.EditorCdnManager", "cancelCurTask recv: %s", str2);
        }
    }
}
