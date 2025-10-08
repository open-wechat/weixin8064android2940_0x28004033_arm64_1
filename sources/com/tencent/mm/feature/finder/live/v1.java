package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import wq4.wz0;

/* loaded from: classes.dex */
public final class v1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v4 f63080a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f63081b;

    public v1(v4 v4Var, Context context) {
        this.f63080a = v4Var;
        this.f63081b = context;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        s00.x0.vf(this.f63080a, this.f63081b, (FinderObject) ((wz0) ((com.tencent.mm.modelbase.f) obj).f66523d).getCustom(2), false, null, 12, null);
        return oh5.f0.f319900a;
    }
}
