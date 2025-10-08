package com.tencent.mm.plugin.mv.ui.uic;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab3.j f142725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ab3.j jVar) {
        super(1);
        this.f142725d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<ab3.j> it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        for (ab3.j jVar : it) {
            jVar.f2166i = kotlin.jvm.internal.o.b(jVar.v(), this.f142725d.v());
        }
        return oh5.f0.f319900a;
    }
}
