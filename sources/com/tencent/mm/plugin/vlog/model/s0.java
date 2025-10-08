package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f165648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var) {
        super(2);
        this.f165648d = u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        this.f165648d.getClass();
        m2.j("MicroMsg.MultiMediaModel", "setup: get first frame", null);
        return oh5.f0.f319900a;
    }
}
