package com.tencent.mm.plugin.game.chatroom.ui;

import androidx.recyclerview.widget.b0;
import java.util.List;

/* loaded from: classes9.dex */
public final class r extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f130454a;

    /* renamed from: b, reason: collision with root package name */
    public final List f130455b;

    public r(List oldList, List newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f130454a = oldList;
        this.f130455b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        fu2.c cVar = (fu2.c) this.f130454a.get(i16);
        fu2.c cVar2 = (fu2.c) this.f130455b.get(i17);
        if (cVar.f233648c == cVar2.f233648c && kotlin.jvm.internal.o.b(cVar.f233646a, cVar2.f233646a)) {
            fu2.e eVar = cVar.f233647b;
            String str = eVar.f233653b;
            fu2.e eVar2 = cVar2.f233647b;
            if (kotlin.jvm.internal.o.b(str, eVar2.f233653b) && kotlin.jvm.internal.o.b(eVar.f233654c, eVar2.f233654c) && cVar.f233649d == cVar2.f233649d) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return kotlin.jvm.internal.o.b(((fu2.c) this.f130454a.get(i16)).f233647b.f233652a, ((fu2.c) this.f130455b.get(i17)).f233647b.f233652a);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f130455b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f130454a.size();
    }
}
