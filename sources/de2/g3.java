package de2;

import com.tencent.mm.plugin.finder.live.plugin.q7;

/* loaded from: classes3.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(k4 k4Var, xd2.p pVar) {
        super(0);
        this.f210392d = k4Var;
        this.f210393e = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        q7 q7Var = this.f210392d.M;
        if (q7Var != null) {
            q7Var.F1(true, this.f210393e);
        }
        return oh5.f0.f319900a;
    }
}
