package tz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class o0 extends py4.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(nx4.c chattingContext, i8 msgInfo) {
        super(chattingContext, msgInfo);
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
    }

    @Override // py4.c, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // py4.a
    public boolean i() {
        return true;
    }

    @Override // py4.c
    public a k() {
        return zu4.o.f(this.f331873e) ? new m0() : new u();
    }
}
