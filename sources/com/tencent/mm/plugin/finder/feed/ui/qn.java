package com.tencent.mm.plugin.finder.feed.ui;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class qn extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f104671d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn(OccupyFinderUI40 occupyFinderUI40) {
        super(1);
        this.f104671d = occupyFinderUI40;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String word = (String) obj;
        kotlin.jvm.internal.o.g(word, "word");
        OccupyFinderUI40 occupyFinderUI40 = this.f104671d;
        od2.k8 k8Var = occupyFinderUI40.A;
        k8Var.getClass();
        ArrayList arrayList = (ArrayList) k8Var.f318339e;
        int iIndexOf = arrayList.indexOf(word);
        arrayList.remove(word);
        k8Var.notifyItemRemoved(iIndexOf);
        kotlinx.coroutines.l.d(us4.m.b(occupyFinderUI40), null, null, new rn(occupyFinderUI40, word, null), 3, null);
        return oh5.f0.f319900a;
    }
}
