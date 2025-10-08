package com.tencent.mm.plugin.subapp.ui.gallery;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import rg0.j1;
import tw4.e1;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f162475d;

    public b(c cVar) {
        this.f162475d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.d().o() == 6 || j1.d().o() == 4) {
            return;
        }
        c cVar = this.f162475d;
        j jVar = cVar.f162476d;
        if (jVar.f162485d == 1) {
            MMActivity mMActivity = jVar.f162487f;
            e1.r(mMActivity, mMActivity.getString(R.string.f46471wu), "");
            cVar.f162476d.e();
        }
    }
}
