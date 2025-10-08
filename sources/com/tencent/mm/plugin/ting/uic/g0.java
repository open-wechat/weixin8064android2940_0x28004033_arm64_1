package com.tencent.mm.plugin.ting.uic;

import android.content.res.Resources;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import vj.a9;
import vj.ga;

/* loaded from: classes12.dex */
public final class g0 implements a9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f164791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TingMemberShipSubscribeRequest f164792b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f164793c;

    public g0(j0 j0Var, TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, di5.l lVar) {
        this.f164791a = j0Var;
        this.f164792b = tingMemberShipSubscribeRequest;
        this.f164793c = lVar;
    }

    @Override // vj.a9
    public void a(ga result) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(result, "result");
        j0.B3(this.f164791a, this.f164792b, result, this.f164793c);
    }
}
