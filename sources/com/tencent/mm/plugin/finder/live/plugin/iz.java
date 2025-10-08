package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;
import wq4.kg1;

/* loaded from: classes3.dex */
public final class iz implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f107033d;

    public iz(oz ozVar) {
        this.f107033d = ozVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        kg1 kg1Var = (kg1) obj;
        oz ozVar = this.f107033d;
        String tag = ozVar.f107761q;
        StringBuilder sb6 = new StringBuilder("curBoxObserver ");
        sb6.append(kg1Var != null ? kg1Var.getString(1) : null);
        String str = sb6.toString();
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "liveDataLog ".concat(str), null);
        ozVar.w1("");
    }
}
