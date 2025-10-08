package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import wq4.je;
import wq4.k53;
import wq4.ke;
import wq4.o14;
import wq4.u20;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: o, reason: collision with root package name */
    public final je f71558o;

    /* renamed from: p, reason: collision with root package name */
    public final String f71559p;

    public t(je jeVar, String str) {
        this.f71558o = jeVar;
        this.f71559p = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1713;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/batchgetwxadownloadurl";
        lVar.f66574a = jeVar;
        lVar.f66575b = new ke();
        u20 u20Var = jeVar.f402294f;
        if (u20Var == null || u20Var.f411237d == 0) {
            Iterator it = jeVar.f402292d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Integer num = (Integer) h21.k2.f258234e.get(((k53) it.next()).f402899d.f394743d);
                if (num != null && num.intValue() > 0) {
                    if (jeVar.f402294f == null) {
                        u20 u20Var2 = new u20();
                        jeVar.f402294f = u20Var2;
                        u20Var2.f411238e = false;
                        u20Var2.f411239f = 1;
                    }
                    jeVar.f402294f.f411237d = num.intValue();
                }
            }
        }
        k(lVar.a());
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str = this.f71559p;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void v(final int i16, final int i17, String str, ke keVar, com.tencent.mm.modelbase.n1 n1Var) {
        final ke keVar2;
        LinkedList linkedList;
        super.v(i16, i17, str, keVar, n1Var);
        je jeVar = (je) this.f66557f.f66620a.f66594a;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(hashCode());
        u20 u20Var = jeVar.f402294f;
        Objects.requireNonNull(u20Var);
        objArr[1] = ht0.a.a(u20Var);
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = Integer.valueOf(i17);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[4] = str;
        objArr[5] = Integer.valueOf((keVar == null || (linkedList = keVar.f403070d) == null) ? -1 : linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CgiBatchGetPkgDownloadInfo", "onCgiBack(%d), source:%s, errType:%d, errCode:%d, errMsg:%s, resp_list:%d", objArr);
        if (keVar != null) {
            keVar2 = new ke();
            keVar2.setBaseResponse(keVar.getBaseResponse());
            if (keVar.f403070d != null) {
                keVar2.f403070d = new LinkedList(keVar.f403070d);
            }
        } else {
            keVar2 = null;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appcache.t$$a
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
            
                r3.add(new com.tencent.mars.smc.IDKey(368, 114, 1));
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00c0, code lost:
            
                if (r3.isEmpty() != false) goto L69;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00c2, code lost:
            
                r0 = new com.tencent.mars.smc.IDKey(368, 110, 1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
            
                return;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 247
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.t$$a.run():void");
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    public final ma5.g j() {
        ma5.g gVarJ;
        je jeVar = (je) this.f66557f.f66620a.f66594a;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = Integer.valueOf(jeVar.f402293e);
        u20 u20Var = jeVar.f402294f;
        Objects.requireNonNull(u20Var);
        objArr[2] = ht0.a.a(u20Var);
        LinkedList<k53> linkedList = jeVar.f402292d;
        StringBuilder sb6 = new StringBuilder("[");
        for (k53 k53Var : linkedList) {
            sb6.append("{");
            if (!TextUtils.isEmpty(k53Var.f402899d.f394743d)) {
                sb6.append("appId:");
                sb6.append(k53Var.f402899d.f394743d);
            } else if (!TextUtils.isEmpty(k53Var.f402899d.f394744e)) {
                sb6.append("username:");
                sb6.append(k53Var.f402899d.f394744e);
            }
            sb6.append(", module:");
            sb6.append(k53Var.f402899d.f394745f);
            sb6.append(", package_type:");
            sb6.append(k53Var.f402899d.f394746g);
            sb6.append(", version_type:");
            sb6.append(k53Var.f402899d.f394747h);
            if (g0.a(k53Var.f402899d.f394747h) && k53Var.f402905m != 0) {
                sb6.append(", dev_uin:");
                sb6.append(rj.v.a(k53Var.f402905m));
            }
            if (k53Var.f402902g > 0) {
                sb6.append(", version:");
                sb6.append(k53Var.f402902g);
            }
            o14 o14Var = k53Var.f402900e;
            if (o14Var != null && o14Var.f406184d > 0) {
                sb6.append(", local_version:");
                sb6.append(k53Var.f402900e.f406184d);
            }
            if (k53Var.f402904i) {
                sb6.append(", need_zstd:true");
            }
            sb6.append("},");
        }
        sb6.append("]");
        objArr[3] = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CgiBatchGetPkgDownloadInfo", "run(%d), predownload_scene:%d, source:%s, req_list:%s", objArr);
        synchronized (this) {
            gVarJ = super.j();
        }
        return gVarJ;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public u20 z() {
        return this.f71558o.f402294f;
    }
}
