package com.tencent.mm.plugin.ting.uic;

import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import vj.a9;
import vj.ga;

/* loaded from: classes12.dex */
public final class h0 implements a9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f164796a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TingMemberShipSubscribeRequest f164797b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f164798c;

    public h0(j0 j0Var, TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, di5.l lVar) {
        this.f164796a = j0Var;
        this.f164797b = tingMemberShipSubscribeRequest;
        this.f164798c = lVar;
    }

    @Override // vj.a9
    public void a(ga result) {
        kotlin.jvm.internal.o.g(result, "result");
        j0.B3(this.f164796a, this.f164797b, result, this.f164798c);
    }
}
