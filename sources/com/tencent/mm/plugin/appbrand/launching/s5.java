package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.je;
import wq4.ke;
import wq4.u20;

/* loaded from: classes8.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f80285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f80287f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f80288g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f80289h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f80290i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u20 f80291m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ LinkedList f80292n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(String str, di5.l lVar, di5.q qVar, LinkedList linkedList, int i16, u20 u20Var, LinkedList linkedList2, Continuation continuation) {
        super(2, continuation);
        this.f80286e = str;
        this.f80287f = lVar;
        this.f80288g = qVar;
        this.f80289h = linkedList;
        this.f80290i = i16;
        this.f80291m = u20Var;
        this.f80292n = linkedList2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f80286e, this.f80287f, this.f80288g, this.f80289h, this.f80290i, this.f80291m, this.f80292n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f80285d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                je jeVar = new je();
                LinkedList linkedList = this.f80289h;
                int i17 = this.f80290i;
                u20 u20Var = this.f80291m;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    jeVar.f402292d.addAll(v5.f80390a.b((x6) it.next()));
                }
                jeVar.f402293e = i17;
                jeVar.f402294f = u20Var;
                com.tencent.mm.plugin.appbrand.appcache.t tVar = new com.tencent.mm.plugin.appbrand.appcache.t(jeVar, this.f80286e);
                this.f80285d = 1;
                obj = ch0.h.a(tVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((ke) obj).f403070d.addAll(this.f80292n);
            this.f80287f.invoke(obj);
        } catch (ch0.j e16) {
            this.f80288g.invoke(new Integer(e16.f23797e), new Integer(e16.f23798f), e16.f23799g);
        }
        return oh5.f0.f319900a;
    }
}
