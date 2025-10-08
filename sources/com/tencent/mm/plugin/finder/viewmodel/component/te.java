package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class te extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ ue f127919a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f127920b;

    public te(ue ueVar, BaseFinderFeed baseFinderFeed) {
        this.f127919a = ueVar;
        this.f127920b = baseFinderFeed;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            ue ueVar = this.f127919a;
            cr4 cr4Var = ueVar.f128013n;
            ueVar.S3(this.f127920b, cr4Var != null ? cr4Var.getString(4) : null);
        }
    }
}
