package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ce;
import wq4.n8;
import wq4.sz4;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f88901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f88902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f88903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sz4 f88904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(di5.q qVar, WeakReference weakReference, String str, sz4 sz4Var) {
        super(2);
        this.f88901d = qVar;
        this.f88902e = weakReference;
        this.f88903f = str;
        this.f88904g = sz4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        u0 result = (u0) obj;
        ce response = (ce) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(response, "response");
        boolean z17 = result.f89068a;
        WeakReference weakReference = this.f88902e;
        di5.q qVar = this.f88901d;
        boolean z18 = result.f89071d;
        if (z17) {
            LinkedList linkedList = response.f396345d;
            Boolean bool = null;
            if (linkedList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = linkedList.iterator();
                while (true) {
                    z16 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    n8 n8Var = (n8) next;
                    String str = n8Var != null ? n8Var.f405470d : null;
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        arrayList.add(next);
                    }
                }
                n8 n8Var2 = arrayList.isEmpty() ^ true ? (n8) arrayList.get(0) : null;
                if (n8Var2 != null) {
                    p1 p1Var = p1.f89025a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "[findAppMsgContext] url:%s", this.f88903f);
                    if (!z18) {
                        r0 r0Var = p1.f89033i;
                        String Url = n8Var2.f405470d;
                        kotlin.jvm.internal.o.f(Url, "Url");
                        r0Var.c(Url, n8Var2);
                        tj4.c cVar = new tj4.c();
                        cVar.f365062d = result.f89069b;
                        cVar.f365063e = result.f89070c;
                        cVar.f365059a = 1;
                        if (n8Var2.f405475i) {
                            cVar.f365061c++;
                            tj4.a.a(31);
                        } else {
                            cVar.f365060b++;
                            tj4.a.a(32);
                        }
                        cVar.f365064f += n8Var2.computeSize();
                        cVar.a();
                    }
                    int i16 = n8Var2.f405481r;
                    LinkedList linkedList2 = n8Var2.f405484u;
                    sz4 sz4Var = this.f88904g;
                    if (i16 == 8) {
                        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
                        int i17 = sz4Var.f410326h;
                        if (linkedList2 != null && !linkedList2.isEmpty()) {
                            z16 = false;
                        }
                        ((rj1.f0) uVar).G(i17, !z16 ? 20 : 21, 0, 0);
                    }
                    y1.f89107a.c(linkedList2, sz4Var.f410326h);
                    qVar.invoke(weakReference, result, n8Var2);
                    bool = Boolean.TRUE;
                }
            }
            if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                result.f89068a = false;
                qVar.invoke(weakReference, result, new n8());
            }
        } else {
            qVar.invoke(weakReference, result, new n8());
        }
        if (!z18) {
            tj4.a.a(20);
            tj4.a.a(26);
            tj4.a.a(result.f89068a ? 24 : 25);
        }
        return oh5.f0.f319900a;
    }
}
