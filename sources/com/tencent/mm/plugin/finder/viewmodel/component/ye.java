package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class ye extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ ze f128389a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f128390b;

    public ye(ze zeVar, BaseFinderFeed baseFinderFeed) {
        this.f128389a = zeVar;
        this.f128390b = baseFinderFeed;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            ze zeVar = this.f128389a;
            cr4 cr4Var = zeVar.f128494n;
            zeVar.S3(this.f128390b, cr4Var != null ? cr4Var.getString(4) : null);
        }
    }
}
