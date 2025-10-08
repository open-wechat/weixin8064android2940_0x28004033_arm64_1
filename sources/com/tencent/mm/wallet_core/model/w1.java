package com.tencent.mm.wallet_core.model;

/* loaded from: classes10.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f200655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f200656e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(kotlin.jvm.internal.h0 h0Var, String str) {
        super(1);
        this.f200655d = h0Var;
        this.f200656e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dm.i iVar = (dm.i) this.f200655d.f292782d;
        if (iVar != null) {
            iVar.f214949f = null;
        }
        z1.f200684a.d(this.f200656e);
        return oh5.f0.f319900a;
    }
}
