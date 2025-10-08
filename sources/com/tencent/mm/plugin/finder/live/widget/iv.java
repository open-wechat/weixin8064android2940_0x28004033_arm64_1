package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import org.json.JSONException;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class iv extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qv f112117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ux3 f112118b;

    public iv(qv qvVar, ux3 ux3Var) {
        this.f112117a = qvVar;
        this.f112118b = ux3Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            qv qvVar = this.f112117a;
            ux3 ux3Var = this.f112118b;
            qv.b(qvVar, 3, ux3Var.getString(0), ux3Var.getString(1), 0L, 8, null);
        }
    }
}
