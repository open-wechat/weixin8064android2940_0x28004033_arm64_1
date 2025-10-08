package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.coroutines.Continuation;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class p70 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107794d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f107795e;

    /* renamed from: f */
    public final /* synthetic */ y70 f107796f;

    /* renamed from: g */
    public final /* synthetic */ boolean f107797g;

    /* renamed from: h */
    public final /* synthetic */ qd2.m0 f107798h;

    /* renamed from: i */
    public final /* synthetic */ cu2 f107799i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p70(FinderJumpInfo finderJumpInfo, y70 y70Var, boolean z16, qd2.m0 m0Var, cu2 cu2Var, Continuation continuation) {
        super(2, continuation);
        this.f107795e = finderJumpInfo;
        this.f107796f = y70Var;
        this.f107797g = z16;
        this.f107798h = m0Var;
        this.f107799i = cu2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p70(this.f107795e, this.f107796f, this.f107797g, this.f107798h, this.f107799i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p70) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.p70.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
