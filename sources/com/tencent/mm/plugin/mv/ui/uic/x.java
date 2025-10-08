package com.tencent.mm.plugin.mv.ui.uic;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab3.j f142705d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ab3.j jVar) {
        super(1);
        this.f142705d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<ab3.j> it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        for (ab3.j jVar : it) {
            jVar.f2166i = kotlin.jvm.internal.o.b(jVar.v(), this.f142705d.v());
        }
        return oh5.f0.f319900a;
    }
}
