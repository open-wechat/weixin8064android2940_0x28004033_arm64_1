package com.tencent.mm.plugin.finder.live.wish.view;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import oh5.f0;
import wq4.vj3;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vj3 f113847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f113848e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(vj3 vj3Var, w wVar) {
        super(0);
        this.f113847d = vj3Var;
        this.f113848e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderJumpInfo finderJumpInfo;
        vj3 vj3Var = this.f113847d;
        if (vj3Var != null && (finderJumpInfo = (FinderJumpInfo) vj3Var.getCustom(3)) != null) {
            this.f113848e.j(finderJumpInfo);
        }
        return f0.f319900a;
    }
}
