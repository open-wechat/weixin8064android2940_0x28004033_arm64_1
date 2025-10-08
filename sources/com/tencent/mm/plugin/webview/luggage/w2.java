package com.tencent.mm.plugin.webview.luggage;

import java.util.HashSet;
import java.util.Set;
import tq4.kf;

/* loaded from: classes6.dex */
public class w2 implements ad.c {

    /* renamed from: c */
    public final e0 f172625c;

    /* renamed from: d */
    public final com.tencent.mm.plugin.webview.permission.d f172626d;

    /* renamed from: e */
    public final Set f172627e = new HashSet();

    public w2(e0 e0Var, com.tencent.mm.plugin.webview.permission.d dVar) {
        this.f172625c = e0Var;
        this.f172626d = dVar;
    }

    @Override // ad.c
    public void a(String str, ad.e eVar) {
        eVar.a(ad.d.PASS);
    }

    @Override // ad.c
    public void b(String str, ad.e eVar) {
        HashSet hashSet = (HashSet) this.f172627e;
        boolean zContains = hashSet.contains(str);
        ad.d dVar = ad.d.PASS;
        if (zContains) {
            hashSet.remove(str);
            eVar.a(dVar);
            return;
        }
        String strU = this.f172625c.u();
        com.tencent.mm.plugin.webview.permission.d dVar2 = this.f172626d;
        dVar2.getClass();
        tq4.m mVarB = kf.b(str);
        if (!(dVar2.h(strU).d(mVarB == null ? -1 : mVarB.f366635c) == 1)) {
            dVar = ad.d.REJECT;
        }
        eVar.a(dVar);
    }
}
