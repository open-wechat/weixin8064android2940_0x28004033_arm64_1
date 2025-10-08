package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(w7 w7Var) {
        super(0);
        this.f110844d = w7Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(7);
        View view = this.f110844d.f111038u;
        if (view != null) {
            view.setEnabled(true);
        }
        return oh5.f0.f319900a;
    }
}
