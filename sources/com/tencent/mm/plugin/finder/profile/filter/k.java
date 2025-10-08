package com.tencent.mm.plugin.finder.profile.filter;

import android.view.View;
import org.json.JSONException;
import s65.n0;

/* loaded from: classes2.dex */
public final class k extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTopicFilterView f116451a;

    public k(FinderTopicFilterView finderTopicFilterView) {
        this.f116451a = finderTopicFilterView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderTopicFilterView.a(this.f116451a, false, true);
        }
    }
}
