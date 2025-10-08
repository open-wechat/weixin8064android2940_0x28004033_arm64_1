package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;

/* loaded from: classes9.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r8 f112597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(r8 r8Var, boolean z16) {
        super(0);
        this.f112597d = r8Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        vi0.h hVarA;
        List<vi0.i> list;
        qb2.d dVar = qb2.d.f334249a;
        int suit = this.f112597d.f113015c.getSuit();
        vi0.k kVar = vi0.d0.f381967c;
        if (kVar == null || (hVarA = kVar.a(suit)) == null || (list = hVarA.f381996g) == null) {
            z16 = true;
        } else {
            for (vi0.i iVar : list) {
                qb2.d dVar2 = qb2.d.f334249a;
                String strA = dVar2.a(suit, iVar.f382003a);
                z16 = false;
                int iD = dVar2.d(suit, iVar.f382003a, false);
                if (dVar2.e().getInt(strA, iD) != iD) {
                    break;
                }
            }
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
