package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.appbrand.launching.ac;
import com.tencent.mm.plugin.appbrand.service.f5;

/* loaded from: classes6.dex */
public final class h0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ int f71401a;

    /* renamed from: b */
    public final /* synthetic */ String f71402b;

    /* renamed from: c */
    public final /* synthetic */ f5 f71403c;

    public h0(int i16, String str, f5 f5Var) {
        this.f71401a = i16;
        this.f71402b = str;
        this.f71403c = f5Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16 = true;
        int i16 = this.f71401a;
        if (i16 == 2) {
            e65.b bVarC = e65.u.c();
            String str = this.f71402b;
            c3.d(ac.a(str, null, null), new g0(this.f71403c, bVarC, str, i16), true);
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
