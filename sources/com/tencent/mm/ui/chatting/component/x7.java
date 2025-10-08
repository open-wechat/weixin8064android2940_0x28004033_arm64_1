package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f188331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(j8 j8Var) {
        super(1);
        this.f188331d = j8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.storage.i8 it = (com.tencent.mm.storage.i8) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf((it.getType() == 1 || it.T2()) && com.tencent.mm.sdk.platformtools.x8.D0(it.V0(), this.f188331d.f186947d.v()));
    }
}
