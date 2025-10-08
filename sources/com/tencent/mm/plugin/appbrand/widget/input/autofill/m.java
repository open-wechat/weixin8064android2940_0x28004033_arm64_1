package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class m extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f86081a;

    public m(o oVar) {
        this.f86081a = oVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        o oVar = this.f86081a;
        if (oVar.f86085b.b()) {
            oVar.b(1);
        }
    }
}
