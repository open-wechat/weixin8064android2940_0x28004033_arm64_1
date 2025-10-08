package com.tencent.mm.plugin.finder.profile.uic;

import wq4.rg2;

/* loaded from: classes2.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117468d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(g4 g4Var) {
        super(0);
        this.f117468d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f117468d.getIntent().getStringExtra("key_poi_interaction_info");
        if (stringExtra == null) {
            return null;
        }
        if (!(stringExtra.length() > 0)) {
            return null;
        }
        rg2 rg2Var = new rg2();
        byte[] bArrC = vc5.e.c(stringExtra);
        if (bArrC == null) {
            return null;
        }
        try {
            rg2Var.parseFrom(bArrC);
            return rg2Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            return null;
        }
    }
}
