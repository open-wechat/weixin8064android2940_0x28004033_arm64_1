package com.tencent.mm.plugin.fts.ui.widget;

import android.widget.CompoundButton;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class m implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f129955a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ts2.g f129956b;

    public m(n nVar, ts2.g gVar) {
        this.f129955a = nVar;
        this.f129956b = gVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(compoundButton, "compoundButton");
        v0 v0Var = v0.f129986f;
        n nVar = this.f129955a;
        nVar.setLargeModeSwitchType(v0Var);
        nVar.n();
        nVar.C.invoke(Boolean.valueOf(z16));
        ts2.g gVar = this.f129956b;
        gVar.f366808c = z16;
        nVar.D = z16;
        String str = gVar.f366806a;
        if (kotlin.jvm.internal.o.b(str, "globalSearchAskRealPeople")) {
            if (z16) {
                nVar.f129962y.f129978b.W3(ph4.a.f327342i, ph4.b.f327359h);
                return;
            } else {
                nVar.f129962y.f129978b.W3(ph4.a.f327343m, ph4.b.f327359h);
                return;
            }
        }
        if (kotlin.jvm.internal.o.b(str, "globalSearchDeepThink")) {
            if (z16) {
                nVar.f129962y.f129978b.W3(ph4.a.f327342i, ph4.b.f327358g);
            } else {
                nVar.f129962y.f129978b.W3(ph4.a.f327343m, ph4.b.f327358g);
            }
        }
    }
}
