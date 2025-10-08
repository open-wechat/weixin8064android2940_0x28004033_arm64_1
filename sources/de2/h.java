package de2;

import com.tencent.mm.plugin.finder.live.plugin.q7;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k4 k4Var, xd2.p pVar) {
        super(1);
        this.f210396d = k4Var;
        this.f210397e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q7 q7Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue && (q7Var = this.f210396d.M) != null) {
            q7Var.F1(zBooleanValue, this.f210397e);
        }
        return oh5.f0.f319900a;
    }
}
