package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.o22;

/* loaded from: classes9.dex */
public final class o0 extends c75.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o22 f110175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110176b;

    public o0(o22 o22Var, FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        this.f110175a = o22Var;
        this.f110176b = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        FinderObject finderObject = (FinderObject) this.f110175a.getCustom(2);
        if (finderObject != null) {
            FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110176b;
            if (z16) {
                yc2.u1 u1Var = yc2.u1.f434601x;
                int i16 = FinderLiveAfterPluginRecommendLiveView.f109381w;
                finderLiveAfterPluginRecommendLiveView.c(finderObject, u1Var, null);
                finderLiveAfterPluginRecommendLiveView.c(finderObject, yc2.u1.f434586f, null);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exp_time", j18);
            yc2.u1 u1Var2 = yc2.u1.f434602y;
            int i17 = FinderLiveAfterPluginRecommendLiveView.f109381w;
            finderLiveAfterPluginRecommendLiveView.c(finderObject, u1Var2, jSONObject);
        }
    }
}
