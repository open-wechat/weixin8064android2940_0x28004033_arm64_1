package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class e5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp2.f8 f96646a;

    public e5(pp2.f8 f8Var) {
        this.f96646a = f8Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        int i16;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i17 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        pp2.f8 f8Var = this.f96646a;
        if (i17 == 0 && (i16 = fVar.f66521b) == 0) {
            if (f8Var != null) {
                ((b45.o5) f8Var).a(i17, i16, ((FinderUserPageResponse) fVar.f66523d).getContact());
                return f0Var;
            }
        } else if (f8Var != null) {
            ((b45.o5) f8Var).a(i17, fVar.f66521b, null);
            return f0Var;
        }
        return null;
    }
}
