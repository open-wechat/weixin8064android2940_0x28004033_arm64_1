package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import qb2.ae;
import qb2.nc;

/* loaded from: classes3.dex */
public class a4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        sh0.f fVar;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        int iD1 = x8.D1(intent.getStringExtra("seek"), 0);
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u7f8e\u5986\u503c: " + iD1, 1).show();
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        if (iD1 <= 0) {
            ae.f334170a.j("original");
        } else {
            ae.f334170a.j("baitao");
            Iterator it = ((ArrayList) vi0.i1.f382034f).iterator();
            while (it.hasNext()) {
                ae aeVar = ae.f334170a;
                aeVar.l("baitao", 1, iD1);
                aeVar.l("baitao", 2, iD1);
            }
        }
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var == null || (fVar = v0Var.f221503t) == null) {
            return;
        }
        if (iD1 <= 0) {
            ((sh0.t) fVar).g("", "");
            return;
        }
        vi0.w0 w0Var = (vi0.w0) ph5.n0.Y(vi0.i1.f382034f, 1);
        if (w0Var != null) {
            sh0.t tVar = (sh0.t) fVar;
            tVar.g(w0Var.f382106f, w0Var.f382107g);
            Iterator it5 = w0Var.f382110j.iterator();
            while (it5.hasNext()) {
                int i16 = ((vi0.x0) it5.next()).f382117f;
                tVar.f(i16, ae.f334170a.h(w0Var.f382101a, i16));
            }
            sh0.f.a(fVar, iD1, false, false, 4, null);
        }
    }
}
