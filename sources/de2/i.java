package de2;

import com.tencent.mm.plugin.finder.live.plugin.q7;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k4 k4Var) {
        super(1);
        this.f210403d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        k4 k4Var = this.f210403d;
        q7 q7Var = k4Var.M;
        if (q7Var != null) {
            q7Var.F1(zBooleanValue, ((zd2.d4) k4Var.c(zd2.d4.class)).V3());
        }
        return oh5.f0.f319900a;
    }
}
