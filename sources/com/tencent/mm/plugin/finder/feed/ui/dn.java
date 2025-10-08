package com.tencent.mm.plugin.finder.feed.ui;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class dn extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(OccupyFinderUI39 occupyFinderUI39) {
        super(1);
        this.f104192d = occupyFinderUI39;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String word = (String) obj;
        kotlin.jvm.internal.o.g(word, "word");
        OccupyFinderUI39 occupyFinderUI39 = this.f104192d;
        od2.k8 k8Var = occupyFinderUI39.f103887w;
        k8Var.getClass();
        ArrayList arrayList = (ArrayList) k8Var.f318339e;
        int iIndexOf = arrayList.indexOf(word);
        arrayList.remove(word);
        k8Var.notifyItemRemoved(iIndexOf);
        occupyFinderUI39.X6(k8Var.getItemCount());
        kotlinx.coroutines.l.d(us4.m.b(occupyFinderUI39), null, null, new gn(occupyFinderUI39, word, null), 3, null);
        return oh5.f0.f319900a;
    }
}
