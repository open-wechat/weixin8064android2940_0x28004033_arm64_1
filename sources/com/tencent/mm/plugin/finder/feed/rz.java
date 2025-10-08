package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class rz extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f103096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz(c00 c00Var) {
        super(1);
        this.f103096d = c00Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        c00 c00Var = this.f103096d;
        if (iIntValue == -6) {
            return new com.tencent.mm.plugin.finder.convert.hj(new qz(c00Var));
        }
        j42.k.a(c00Var.f100569i, iIntValue);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}
