package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class k30 extends com.tencent.mm.plugin.finder.extension.reddot.za {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126868d;

    public k30(t40 t40Var) {
        this.f126868d = t40Var;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.za
    public void a(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var) throws JSONException {
        kr2 kr2Var;
        kr2 kr2Var2;
        String str = (j9Var == null || (kr2Var2 = j9Var.f99558b) == null) ? null : kr2Var2.f403391z;
        boolean z16 = str == null || str.length() == 0;
        t40 t40Var = this.f126868d;
        if (!z16) {
            if (!kotlin.jvm.internal.o.b((j9Var == null || (kr2Var = j9Var.f99558b) == null) ? null : kr2Var.f403391z, t40Var.f127839d)) {
                StringBuilder sb6 = new StringBuilder("return show this reddot ");
                sb6.append(j9Var != null ? j9Var.f99559c : null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.SelfUIC", sb6.toString(), null);
                return;
            }
        }
        t40Var.j4();
    }
}
