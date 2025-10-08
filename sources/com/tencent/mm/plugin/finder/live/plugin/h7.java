package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f106820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(q7 q7Var) {
        super(0);
        this.f106820d = q7Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        qa2.s.b(qa2.s.f334078a, yc2.m2.E, null, null, 0, 0, 30, null);
        q7 q7Var = this.f106820d;
        aj0.c cVar = q7Var.f107932p;
        aj0.b bVar = aj0.b.f3843y3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SELF_EXIT_PK", true);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_NEED_TOAST_MIC", true);
        cVar.statusChange(bVar, bundle);
        q7Var.C1();
        return oh5.f0.f319900a;
    }
}
