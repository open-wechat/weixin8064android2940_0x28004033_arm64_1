package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f177601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var) {
        super(0);
        this.f177601d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var = (l0) f1.f177618o.poll();
        if (l0Var == null) {
            l0Var = new l0();
        }
        this.f177601d.f177624c = true;
        return l0Var;
    }
}
