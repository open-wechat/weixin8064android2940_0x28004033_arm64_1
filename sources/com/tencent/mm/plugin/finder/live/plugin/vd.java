package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class vd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108669d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(vf vfVar) {
        super(1);
        this.f108669d = vfVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        View chatButton = (View) obj;
        kotlin.jvm.internal.o.g(chatButton, "chatButton");
        if (chatButton.getVisibility() == 0) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
            bundle.putInt("PARAM_FINDER_LIVE_INPUT_SOURCE", 3);
            this.f108669d.f108687p.statusChange(aj0.b.X, bundle);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.He((yc2.p0) mVarC, 2, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
