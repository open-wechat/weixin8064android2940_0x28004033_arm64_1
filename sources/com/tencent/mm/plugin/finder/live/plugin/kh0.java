package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class kh0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ oh0 f107173d;

    public kh0(oh0 oh0Var) {
        this.f107173d = oh0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb6 = new StringBuilder("micIntercomEnable: ");
        sb6.append(bool);
        sb6.append(" trtcSize: ");
        oh0 oh0Var = this.f107173d;
        sb6.append(oh0Var.f107731q.getTRTCDataList().size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", sb6.toString(), null);
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(oh0Var.R0(), new lf0.g(), new lf0.g(), new JSONObject(), true, null, 16, null);
        }
    }
}
