package vz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingRecordMvvmView;

/* loaded from: classes7.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387604d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387605e;

    /* renamed from: f */
    public final /* synthetic */ ju0.p f387606f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.chatting.viewitems.a0 f387607g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(i8 i8Var, nx4.c cVar, ju0.p pVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var) {
        super(1);
        this.f387604d = i8Var;
        this.f387605e = cVar;
        this.f387606f = pVar;
        this.f387607g = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t0 it = (t0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ChattingRecordMvvmView chattingRecordMvvmView = it.f387760b;
        i8 i8Var = this.f387604d;
        nx4.c cVar = this.f387605e;
        if (chattingRecordMvvmView != null) {
            chattingRecordMvvmView.setTag(new gt(i8Var, cVar.B(), it, cVar.v()));
        }
        a1 a1Var = new a1(cVar, i8Var);
        ju0.p pVar = this.f387606f;
        pVar.f284250g = a1Var;
        pVar.f284251h = this.f387607g.q(cVar);
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        pVar.f284252i = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        ChattingRecordMvvmView chattingRecordMvvmView2 = it.f387760b;
        if (chattingRecordMvvmView2 != null) {
            chattingRecordMvvmView2.setViewModel(pVar);
        }
        return oh5.f0.f319900a;
    }
}
