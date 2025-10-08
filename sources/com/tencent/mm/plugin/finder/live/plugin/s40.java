package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class s40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f108216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v40 f108217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s40(Bundle bundle, v40 v40Var) {
        super(0);
        this.f108216d = bundle;
        this.f108217e = v40Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        Bundle bundle = this.f108216d;
        this.f108217e.y1(bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_PROMOTE_DELETE_BY_ANCHOR") : false, true, bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_PROMOTE_DELETE_BY_VISITOR_CLICK_CLOSE") : false);
        return oh5.f0.f319900a;
    }
}
