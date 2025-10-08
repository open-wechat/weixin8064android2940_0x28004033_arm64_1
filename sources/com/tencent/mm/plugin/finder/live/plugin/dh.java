package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tx3;

/* loaded from: classes3.dex */
public final class dh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tx3 f106383d;

    /* renamed from: e */
    public final /* synthetic */ vo2.d f106384e;

    /* renamed from: f */
    public final /* synthetic */ eh f106385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh(tx3 tx3Var, vo2.d dVar, eh ehVar) {
        super(1);
        this.f106383d = tx3Var;
        this.f106384e = dVar;
        this.f106385f = ehVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new ch(this.f106383d, ((Boolean) obj).booleanValue(), this.f106384e, this.f106385f));
        return oh5.f0.f319900a;
    }
}
