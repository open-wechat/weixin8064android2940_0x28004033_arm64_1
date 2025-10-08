package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class r40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s40 f120322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r40(s40 s40Var) {
        super(0);
        this.f120322d = s40Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("FinderMixLocalItem_");
        s40 s40Var = this.f120322d;
        sb6.append(s40Var.f120379a.getInteger(0));
        sb6.append('_');
        String string = s40Var.f120379a.getString(1);
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        return Long.valueOf(com.tencent.mm.sdk.platformtools.z2.a(sb6.toString()).hashCode());
    }
}
