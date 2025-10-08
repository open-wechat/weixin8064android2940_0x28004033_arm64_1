package br0;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f17483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f17483d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f17483d;
        if (eVar.isShowing()) {
            eVar.dismiss();
        }
        return f0.f319900a;
    }
}
