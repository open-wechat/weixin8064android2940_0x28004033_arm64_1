package com.tencent.mm.plugin.mv.ui.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f143098d;

    /* renamed from: e */
    public /* synthetic */ Object f143099e;

    /* renamed from: f */
    public final /* synthetic */ FrameListView2 f143100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FrameListView2 frameListView2, Continuation continuation) {
        super(2, continuation);
        this.f143100f = frameListView2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f143100f, continuation);
        pVar.f143099e = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f143098d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f143099e;
            FrameListView2 frameListView2 = this.f143100f;
            com.tencent.mm.sdk.platformtools.m2.j(frameListView2.f142782d, x0Var.hashCode() + " setTrackInfo launch", null);
            cc4.a aVar2 = frameListView2.f142784f;
            if (aVar2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j(frameListView2.f142782d, x0Var.hashCode() + " setTrackInfo init thumb fetcher", null);
                l65.k kVar = frameListView2.f142795t;
                if (kVar != null) {
                    kVar.destroy();
                }
                l65.k kVarA = frameListView2.f142796u.a(aVar2, frameListView2.f142797v);
                frameListView2.f142795t = kVarA;
                if (kVarA != null) {
                    kVarA.setSize(aVar2.f22827a, aVar2.f22828b);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(x0Var.hashCode());
                sb6.append(" setTrackInfo finish init thumb fetcher, frames.size:");
                LinkedList linkedList = aVar2.f22833g;
                sb6.append(linkedList.size());
                String string = sb6.toString();
                String str = frameListView2.f142782d;
                com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
                l65.k kVar2 = frameListView2.f142795t;
                if (kVar2 != null) {
                    kVar2.a(ph5.b0.c(new Long(0L)), new m(frameListView2));
                }
                l65.k kVar3 = frameListView2.f142795t;
                if (kVar3 != null) {
                    ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Long(((cc4.m) it.next()).f22880a));
                    }
                    kVar3.a(arrayList, new n(frameListView2, aVar2));
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, x0Var.hashCode() + " setTrackInfo request layout", null);
                if (!frameListView2.isInLayout() || aVar2.f22834h) {
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                    o oVar = new o(frameListView2, null);
                    this.f143098d = 1;
                    if (kotlinx.coroutines.l.g(f3Var, oVar, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
