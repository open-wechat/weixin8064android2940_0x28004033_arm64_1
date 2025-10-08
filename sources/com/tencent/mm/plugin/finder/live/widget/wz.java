package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class wz extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b00 f113580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz(b00 b00Var) {
        super(1);
        this.f113580d = b00Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        b00 b00Var = this.f113580d;
        b00Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        b00Var.f111292n = jCurrentTimeMillis;
        qb2.dd ddVar = b00Var.f111296r;
        if (ddVar != null) {
            ((qb2.e4) ddVar).P(jCurrentTimeMillis, new a00(b00Var));
        }
        return oh5.f0.f319900a;
    }
}
