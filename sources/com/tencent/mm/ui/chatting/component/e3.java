package com.tencent.mm.ui.chatting.component;

/* loaded from: classes9.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f187301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f187302e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f187303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(j3 j3Var, int i16, Long l16) {
        super(0);
        this.f187301d = j3Var;
        this.f187302e = i16;
        this.f187303f = l16;
    }

    @Override // di5.a
    public Object invoke() {
        j3 j3Var = this.f187301d;
        if (j3Var.f187561e && this.f187302e == 1 && kotlin.jvm.internal.o.b(j3Var.f187563g, this.f187303f)) {
            j3Var.i0("liveInfoUpdate");
        }
        return oh5.f0.f319900a;
    }
}
