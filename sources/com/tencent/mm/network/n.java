package com.tencent.mm.network;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.util.List;
import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.DefaultHttpClient;

/* loaded from: classes10.dex */
public abstract class n {

    /* renamed from: a */
    public static l f67971a;

    public static int a(g2 g2Var) {
        try {
            return g2Var.b() != 200 ? -1 : 0;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
            return -3;
        }
    }

    public static InputStream b(String str, int i16, int i17) {
        f2 f2VarD = d(str, null);
        f2VarD.d(i16);
        f2VarD.h(i17);
        f2VarD.k("GET");
        if (a(f2VarD) != 0) {
            return null;
        }
        return f2VarD.getInputStream();
    }

    public static HttpClient c() {
        return new DefaultHttpClient();
    }

    public static f2 d(String str, m mVar) {
        if (mVar == null) {
            mVar = new m(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GprsSetting", "hy: url redirect host: %s, url: %s, ip: %s, dns_type: %d", mVar.f67935a, mVar.f67936b, mVar.f67937c, Integer.valueOf(mVar.f67938d));
        f2 f2Var = new f2(mVar.f67936b, mVar.f67938d);
        f2Var.f67851c = mVar.f67937c;
        if (1 == mVar.f67938d) {
            String str2 = mVar.f67935a;
            f2Var.e("Host", str2);
            f2Var.e("X-Online-Host", str2);
        }
        return f2Var;
    }

    public static h2 e(String str, m mVar) {
        if (mVar == null) {
            mVar = new m(str);
        }
        h2 h2Var = new h2(str, mVar.f67938d);
        h2Var.f67892h = mVar.f67937c;
        if (1 == mVar.f67938d) {
            String str2 = mVar.f67935a;
            h2Var.e("Host", str2);
            h2Var.e("X-Online-Host", str2);
        }
        return h2Var;
    }

    public static int f(String str, boolean z16, List list) {
        l lVar = f67971a;
        if (lVar != null && lVar.a() != null) {
            try {
                return f67971a.a().t0(str, z16, list);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
            }
        }
        return -1;
    }

    public static void g(String str) {
        l lVar = f67971a;
        if (lVar == null || lVar.a() == null) {
            return;
        }
        f67971a.a().w(str);
    }

    public static void h(l lVar) {
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(lVar == null);
        boolean z16 = x8.f182599a;
        objArr[1] = new c4();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GprsSetting", "sethostimpl %b, [%s]", objArr);
        f67971a = lVar;
    }
}
