package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.live.core.view.LivePreviewView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class lh0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh0 f107330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l92.c f107331e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh0(oh0 oh0Var, l92.c cVar) {
        super(0);
        this.f107330d = oh0Var;
        this.f107331e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        Object next;
        vh0.p pVar;
        Object next2;
        oh0 oh0Var = this.f107330d;
        String strK5 = ((zd2.v0) oh0Var.P0(zd2.v0.class)).k5();
        if (strK5 == null) {
            strK5 = "";
        }
        l92.c cVar = this.f107331e;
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
        LivePreviewView livePreviewView = oh0Var.f107731q;
        Iterator<T> it5 = livePreviewView.getTRTCDataList().iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            ui0.a aVar2 = (ui0.a) next;
            if (aVar2.f373071c && kotlin.jvm.internal.o.b(aVar2.f373069a, strK5)) {
                break;
            }
        }
        ui0.a aVar3 = (ui0.a) next;
        if (aVar3 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "micCoverDataChangeEvent fakeData selfId: ".concat(strK5), null);
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it6.next();
                if (kotlin.jvm.internal.o.b(((ui0.a) next2).f373069a, strK5)) {
                    break;
                }
            }
            if (next2 == null) {
                arrayList.add(aVar3);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "micCoverDataChangeEvent fakeData selfId not exist, add", null);
            }
        }
        ni0.s sVarT1 = oh0Var.t1();
        if (sVarT1 != null && (pVar = sVarT1.D) != null && pVar.f381735i) {
            z16 = true;
        }
        livePreviewView.d(arrayList, cVar.f296818b, z16);
        return oh5.f0.f319900a;
    }
}
