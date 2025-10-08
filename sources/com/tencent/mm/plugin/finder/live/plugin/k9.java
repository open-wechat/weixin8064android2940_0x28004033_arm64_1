package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.live.core.view.LivePreviewView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l92.c f107142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(s9 s9Var, l92.c cVar) {
        super(0);
        this.f107141d = s9Var;
        this.f107142e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        vh0.p pVar;
        s9 s9Var = this.f107141d;
        LivePreviewView livePreviewView = s9Var.f108232r;
        l92.c cVar = this.f107142e;
        LinkedList linkedList = cVar.f296817a;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (true) {
            z16 = false;
            if (!it.hasNext()) {
                break;
            }
            l92.a aVar = (l92.a) it.next();
            String strB = aVar.b();
            l92.h hVar = aVar.f296807b;
            arrayList.add(new ui0.a(strB, new b75.b(hVar.f13002a, hVar.f13003b, hVar.f13004c, hVar.f13005d), false));
        }
        th0.q qVarA1 = s9Var.A1();
        if (qVarA1 != null && (pVar = qVarA1.D) != null && pVar.f381735i) {
            z16 = true;
        }
        livePreviewView.d(arrayList, cVar.f296818b, z16);
        return oh5.f0.f319900a;
    }
}
