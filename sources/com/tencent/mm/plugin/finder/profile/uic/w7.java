package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class w7 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f117439a;

    public w7(lb lbVar) {
        this.f117439a = lbVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5.e(fk2.p5.f230556a, this.f117439a.getContextObj(), "profile_name_banner", 0, null, false, 24, null);
        }
    }
}
