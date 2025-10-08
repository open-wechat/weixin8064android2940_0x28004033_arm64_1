package com.tencent.mm.pluginsdk.model.app;

import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class f0 implements ds.j0 {

    /* renamed from: a */
    public final ConcurrentHashMap f178659a = new ConcurrentHashMap();

    public f0(e0 e0Var) {
    }

    public rn0.t a(long j16) {
        Iterator it = this.f178659a.keySet().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) ((ds.j0) it.next());
            if (f0Var.d(j16)) {
                return f0Var.a(j16);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(ds.k0.class)).all()) {
            if (((lw2.j) ((ds.k0) qVar.get())).b(j16)) {
                ((lw2.j) ((ds.k0) qVar.get())).getClass();
                lw2.i iVar = new lw2.i();
                iVar.field_msgId = j16;
                if (!((cw2.m0) bv4.n0.c(cw2.m0.class)).ma().get(iVar, new String[0])) {
                    com.tencent.mm.sdk.platformtools.m2.j("GameLife.AppMessageInterceptor", "[get] msg:" + j16 + " not found!", null);
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("GameLife.AppMessageInterceptor", "[get] appId:" + iVar.field_appId + " title:" + iVar.field_title + " desc:" + iVar.field_description + " type:" + iVar.field_type + " msgId:" + iVar.field_msgId, null);
                rn0.t tVar = new rn0.t();
                tVar.field_appId = iVar.field_appId;
                tVar.field_description = iVar.field_description;
                tVar.field_msgId = iVar.field_msgId;
                tVar.field_source = iVar.field_source;
                tVar.field_title = iVar.field_title;
                tVar.field_type = iVar.field_type;
                tVar.field_xml = iVar.field_xml;
                return tVar;
            }
        }
        return null;
    }

    public boolean b(rn0.t tVar, boolean z16) {
        Iterator it = this.f178659a.keySet().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) ((ds.j0) it.next());
            if (f0Var.d(tVar.field_msgId)) {
                return f0Var.b(tVar, z16);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(ds.k0.class)).all()) {
            if (((lw2.j) ((ds.k0) qVar.get())).b(tVar.field_msgId)) {
                lw2.j jVar = (lw2.j) ((ds.k0) qVar.get());
                jVar.getClass();
                boolean zInsertNotify = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ma().insertNotify(jVar.f(tVar), z16);
                com.tencent.mm.sdk.platformtools.m2.j("GameLife.AppMessageInterceptor", "[insert ret:" + zInsertNotify + "] appid:" + tVar.field_appId + " title:" + tVar.field_title + " desc:" + tVar.field_description + " type:" + tVar.field_type + " msgId:" + tVar.field_msgId, null);
                return zInsertNotify;
            }
        }
        return false;
    }

    public boolean c(rn0.t tVar, boolean z16) {
        Iterator it = this.f178659a.keySet().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) ((ds.j0) it.next());
            if (f0Var.d(tVar.field_msgId)) {
                return f0Var.c(tVar, z16);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(ds.k0.class)).all()) {
            if (((lw2.j) ((ds.k0) qVar.get())).b(tVar.field_msgId)) {
                lw2.j jVar = (lw2.j) ((ds.k0) qVar.get());
                jVar.getClass();
                boolean zReplace = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ma().replace(jVar.f(tVar), z16);
                com.tencent.mm.sdk.platformtools.m2.j("GameLife.AppMessageInterceptor", "[replace ret:" + zReplace + "] appid:" + tVar.field_appId + " title:" + tVar.field_title + " desc:" + tVar.field_description + " type:" + tVar.field_type + " msgId:" + tVar.field_msgId, null);
                return zReplace;
            }
        }
        return false;
    }

    public boolean d(long j16) {
        Iterator it = this.f178659a.keySet().iterator();
        while (it.hasNext()) {
            if (((f0) ((ds.j0) it.next())).d(j16)) {
                return true;
            }
        }
        Iterator it5 = ((zq.c) zq.g.f(ds.k0.class)).all().iterator();
        while (it5.hasNext()) {
            if (((lw2.j) ((ds.k0) ((zq.q) it5.next()).get())).b(j16)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(rn0.t tVar, boolean z16, String... keys) {
        Iterator it = this.f178659a.keySet().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) ((ds.j0) it.next());
            if (f0Var.d(tVar.field_msgId)) {
                return f0Var.e(tVar, z16, keys);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(ds.k0.class)).all()) {
            if (((lw2.j) ((ds.k0) qVar.get())).b(tVar.field_msgId)) {
                lw2.j jVar = (lw2.j) ((ds.k0) qVar.get());
                jVar.getClass();
                kotlin.jvm.internal.o.g(keys, "keys");
                boolean zUpdateNotify = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ma().updateNotify(jVar.f(tVar), z16, (String[]) Arrays.copyOf(keys, keys.length));
                com.tencent.mm.sdk.platformtools.m2.j("GameLife.AppMessageInterceptor", "[update ret:" + zUpdateNotify + "] appid:" + tVar.field_appId + " title:" + tVar.field_title + " desc:" + tVar.field_description + " type:" + tVar.field_type + " msgId:" + tVar.field_msgId, null);
                return zUpdateNotify;
            }
        }
        return false;
    }
}
