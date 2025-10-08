package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONObject;
import wq4.jp1;
import wq4.m11;

/* loaded from: classes9.dex */
public final class y1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f63154a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63155b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v4 f63156c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f63157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f63158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63159f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f63160g;

    public y1(String str, String str2, v4 v4Var, Context context, JSONObject jSONObject, String str3, pp2.m4 m4Var) {
        this.f63154a = str;
        this.f63155b = str2;
        this.f63156c = v4Var;
        this.f63157d = context;
        this.f63158e = jSONObject;
        this.f63159f = str3;
        this.f63160g = m4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = (FinderObject) ((m11) ((com.tencent.mm.modelbase.f) obj).f66523d).getCustom(1);
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.c2.f420105b).getValue()).p()).intValue();
        if (iIntValue == 1) {
            h0Var.f292782d = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "autoOpenFinderLive mock 1", null);
        } else if (iIntValue == 2) {
            FinderObject finderObject = (FinderObject) h0Var.f292782d;
            jp1 liveInfo = finderObject != null ? finderObject.getLiveInfo() : null;
            if (liveInfo != null) {
                liveInfo.set(2, 2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "autoOpenFinderLive mock 2", null);
        }
        ah0.v.V(new x1(this.f63154a, this.f63155b, this.f63156c, h0Var, this.f63157d, this.f63158e, this.f63159f, this.f63160g));
        return oh5.f0.f319900a;
    }
}
