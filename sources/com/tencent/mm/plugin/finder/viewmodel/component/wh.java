package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class wh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final wh f128201d = new wh();

    public wh() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119049h4).getValue()).p()).intValue();
        if (iIntValue <= 0) {
            iIntValue = 2;
        }
        return Integer.valueOf(iIntValue);
    }
}
