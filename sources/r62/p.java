package r62;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.c0;
import ph5.d0;
import wq4.g21;
import y62.xj;
import zd2.a5;

/* loaded from: classes3.dex */
public class p extends zd2.e {

    /* renamed from: f */
    public final String f342848f;

    /* renamed from: g */
    public final oh5.g f342849g;

    /* renamed from: h */
    public final List f342850h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f342848f = "FinderLiveMsgRespChain";
        this.f342849g = oh5.h.a(new o(liveContext));
        this.f342850h = c0.i(new u62.c(), new u62.e(liveContext), new u62.d(), new v62.n(liveContext), new v62.j(liveContext), new v62.h(), new v62.l(), new v62.k(liveContext), new v62.p(liveContext), new xj(liveContext), new v62.o(liveContext), new v62.m(liveContext), new v62.g(liveContext), new s62.n(liveContext), new v62.f(liveContext), new t62.a(liveContext), new v62.c(), new w(liveContext), new v62.d(liveContext), new v62.b(liveContext), new v62.a(liveContext), new v62.e(liveContext));
    }

    public final void A3() {
        onCleared();
        ((a5) business(a5.class)).f443572g = new n(this);
    }

    public final void B3(LinkedList msgList, LinkedList appMsgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        kotlin.jvm.internal.o.g(appMsgList, "appMsgList");
        s62.n nVar = (s62.n) ((oh5.n) this.f342849g).getValue();
        g21 g21Var = new g21();
        g21Var.set(2, msgList);
        g21Var.set(14, appMsgList);
        nVar.b(new b(g21Var, 0, 2, null));
    }

    public boolean C3(c cgiResp) {
        kotlin.jvm.internal.o.g(cgiResp, "cgiResp");
        Iterator it = D3().iterator();
        boolean zA = false;
        while (it.hasNext() && (zA = ((v) it.next()).a(cgiResp))) {
        }
        return zA;
    }

    public List D3() {
        return this.f342850h;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        List listD3 = D3();
        ArrayList<v> arrayList = new ArrayList();
        for (Object obj : listD3) {
            if (((v) obj) instanceof q) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (v vVar : arrayList) {
            kotlin.jvm.internal.o.e(vVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.component.msginterceptor.IAfterCheckInterceptor");
            arrayList2.add((q) vVar);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((q) it.next()).c();
        }
    }
}
