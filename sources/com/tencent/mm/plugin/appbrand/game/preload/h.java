package com.tencent.mm.plugin.appbrand.game.preload;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h implements ia1.d {

    /* renamed from: a */
    public final /* synthetic */ String f73766a;

    /* renamed from: b */
    public final /* synthetic */ String f73767b;

    /* renamed from: c */
    public final /* synthetic */ i f73768c;

    public h(i iVar, String str, String str2) {
        this.f73768c = iVar;
        this.f73766a = str;
        this.f73767b = str2;
    }

    @Override // ia1.d
    public void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                this.f73768c.f73777i.addAndGet(jSONObject.getInt("Content-Length"));
            } catch (JSONException e16) {
                m2.n("MicroMsg.WAGamePreloadManager", e16, "content-length get error", new Object[0]);
            }
        }
    }

    @Override // ia1.d
    public void b(int i16, long j16, long j17) {
    }

    @Override // ia1.d
    public void c(int i16, String str, String str2, int i17, long j16, Map map) {
        String str3 = this.f73766a;
        i iVar = this.f73768c;
        if (iVar.f73772d == null || i17 != 200) {
            m2.e("MicroMsg.WAGamePreloadManager", "download fileSystem is null or download failed!", null);
            return;
        }
        iVar.getClass();
        if (!x8.K0(str3)) {
            synchronized (iVar.f73775g) {
                CopyOnWriteArrayList copyOnWriteArrayList = iVar.f73775g;
                if (copyOnWriteArrayList != null) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (str3.equals((String) it.next())) {
                            iVar.f73775g.remove(str3);
                            break;
                        }
                    }
                }
            }
        }
        this.f73768c.a();
        String str4 = this.f73767b;
        i1 i1VarMkdir = this.f73768c.f73772d.mkdir(str4.substring(0, str4.lastIndexOf("/") + 1), true);
        if (i1VarMkdir == i1.OK || i1VarMkdir == i1.RET_ALREADY_EXISTS) {
            this.f73768c.f73772d.copyTo(this.f73767b, new r6(z7.a(str2)), true);
        }
        this.f73768c.f73778j.addAndGet(1);
    }

    @Override // ia1.d
    public void d(int i16, String str, int i17) {
    }
}
