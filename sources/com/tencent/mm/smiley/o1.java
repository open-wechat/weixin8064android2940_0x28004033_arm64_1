package com.tencent.mm.smiley;

import android.text.Spannable;

/* loaded from: classes10.dex */
public final class o1 implements a1 {

    /* renamed from: a */
    public final /* synthetic */ s1 f182841a;

    /* renamed from: b */
    public final /* synthetic */ Spannable f182842b;

    public o1(s1 s1Var, Spannable spannable) {
        this.f182841a = s1Var;
        this.f182842b = spannable;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        if (!(item instanceof g1)) {
            return false;
        }
        g.b().d(this.f182842b, this.f182841a.e((g1) item), i16, i17, true);
        return false;
    }
}
