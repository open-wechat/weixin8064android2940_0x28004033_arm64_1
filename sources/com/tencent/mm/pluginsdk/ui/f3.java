package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes3.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpeechInputLayout f180406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(SpeechInputLayout speechInputLayout) {
        super(0);
        this.f180406d = speechInputLayout;
    }

    @Override // di5.a
    public Object invoke() {
        a3 a3Var = this.f180406d.f179543p;
        if (a3Var != null) {
            a3Var.onHide();
        }
        return oh5.f0.f319900a;
    }
}
