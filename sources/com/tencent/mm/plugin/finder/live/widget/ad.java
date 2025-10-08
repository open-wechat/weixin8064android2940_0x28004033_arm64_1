package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import org.json.JSONException;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class ad extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f111236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ux3 f111237b;

    public ad(id idVar, ux3 ux3Var) {
        this.f111236a = idVar;
        this.f111237b = ux3Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            id idVar = this.f111236a;
            ux3 ux3Var = this.f111237b;
            id.b(idVar, 3, ux3Var.getString(0), ux3Var.getString(1), 0L, 8, null);
        }
    }
}
