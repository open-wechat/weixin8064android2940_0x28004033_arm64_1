package com.tencent.mm.ui.chatting.component;

/* loaded from: classes8.dex */
public final class z7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f188402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(j8 j8Var) {
        super(1);
        this.f188402d = j8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        return Boolean.valueOf((jLongValue == 0 || ((i8) this.f188402d.f187591x).b(jLongValue) == null) ? false : true);
    }
}
