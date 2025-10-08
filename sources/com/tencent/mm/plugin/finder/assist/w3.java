package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.NetError;
import qb2.nc;
import wq4.al2;

/* loaded from: classes.dex */
public final class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f97155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f97156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f97157f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.r f97158g;

    public w3(String str, int i16, al2 al2Var, di5.r rVar) {
        this.f97155d = str;
        this.f97156e = i16;
        this.f97157f = al2Var;
        this.f97158g = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String strE;
        di5.r rVar = this.f97158g;
        StringBuilder sb6 = new StringBuilder("verify ");
        String str2 = this.f97155d;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMpLinkVerifier", sb6.toString(), null);
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderExtendedReadingPrefix");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                strD = "https://" + w9.a(R.string.fy9) + ';';
            }
            kotlin.jvm.internal.o.d(strD);
            List listA0 = wk5.n0.a0(wk5.n0.q0(strD).toString(), new char[]{';'}, false, 0, 6, null);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listA0) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(wk5.n0.q0((String) obj).toString())) {
                    arrayList.add(obj);
                }
            }
            boolean z16 = false;
            for (String str3 : arrayList) {
                String lowerCase = str2.toLowerCase();
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                if (wk5.i0.w(lowerCase, wk5.n0.q0(str3).toString(), false)) {
                    z16 = true;
                }
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMpLinkVerifier", "scheme or host not valid", null);
                rVar.E(-100, "", "", null);
                return;
            }
            nc ncVar = nc.f334681a;
            tb2.e eVar = nc.E;
            if (eVar != null) {
                if (((zd2.v0) eVar.a(zd2.v0.class)).Q) {
                    strE = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
                } else if (md2.k4.f304092a.A1()) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    strE = np2.c.e(context);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMpLinkVerifier", "verify but role invalid", null);
                    strE = null;
                }
                str = strE;
            } else {
                str = null;
            }
            new g32.s3(this.f97156e, this.f97155d, 1, null, this.f97157f, str, null, 72, null).j().K(new v3(rVar, str2));
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveMpLinkVerifier", e16, "MalformedURLException", new Object[0]);
            rVar.E(-100, "", "", null);
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveMpLinkVerifier", e17, "IOException", new Object[0]);
            rVar.E(Integer.valueOf(NetError.ERR_INVALID_URL), null, "", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveMpLinkVerifier", th6, "Throwable", new Object[0]);
            rVar.E(Integer.valueOf(NetError.ERR_INVALID_URL), "", "", null);
        }
    }
}
