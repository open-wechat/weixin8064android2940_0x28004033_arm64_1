package qx;

import gf5.p40;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f340818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f340818d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("reqType:");
        u uVar = this.f340818d;
        sb6.append(uVar.f340819a);
        StringBuilder sb7 = new StringBuilder(sb6.toString());
        for (p40 p40Var : uVar.f340820b) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(p40Var.f243258e[1] ? p40Var.f243257d : "");
            sb8.append('_');
            sb7.append(sb8.toString());
        }
        return sb7.toString();
    }
}
