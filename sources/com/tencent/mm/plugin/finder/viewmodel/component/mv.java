package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.kr2;

/* loaded from: classes.dex */
public final class mv implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f127127d;

    /* renamed from: e */
    public final /* synthetic */ ov f127128e;

    public mv(kotlin.jvm.internal.c0 c0Var, ov ovVar) {
        this.f127127d = c0Var;
        this.f127128e = ovVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[MENU_ID_POST] red=");
        boolean z16 = false;
        sb6.append(j9Var != null && j9Var.f99557a);
        sb6.append("\uff0chasShowQualityBottomSheet = ");
        kotlin.jvm.internal.c0 c0Var = this.f127127d;
        sb6.append(c0Var.f292771d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostQualityUIC", sb6.toString(), null);
        if (j9Var != null && j9Var.f99557a) {
            z16 = true;
        }
        if (z16) {
            kr2 kr2Var = j9Var.f99558b;
            if (kotlin.jvm.internal.o.b(kr2Var != null ? kr2Var.f403374f : null, "temp") || c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOWN_GET_POST_QUALITY_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            ov ovVar = this.f127128e;
            ovVar.f127325d = new lv(ovVar);
        }
    }
}
