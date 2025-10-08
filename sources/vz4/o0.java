package vz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingNoteMvvmView;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387724d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387725e;

    /* renamed from: f */
    public final /* synthetic */ ju0.o f387726f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.chatting.viewitems.a0 f387727g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(i8 i8Var, nx4.c cVar, ju0.o oVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var) {
        super(1);
        this.f387724d = i8Var;
        this.f387725e = cVar;
        this.f387726f = oVar;
        this.f387727g = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h0 it = (h0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ChattingNoteMvvmView chattingNoteMvvmView = it.f387669b;
        i8 i8Var = this.f387724d;
        nx4.c cVar = this.f387725e;
        if (chattingNoteMvvmView != null) {
            chattingNoteMvvmView.setTag(new gt(i8Var, cVar.B(), it, cVar.v()));
        }
        ju0.o oVar = this.f387726f;
        oVar.f284244i = new n0(cVar, i8Var, oVar);
        oVar.f284245m = this.f387727g.q(cVar);
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        oVar.f284246n = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        ChattingNoteMvvmView chattingNoteMvvmView2 = it.f387669b;
        if (chattingNoteMvvmView2 != null) {
            chattingNoteMvvmView2.setViewModel(oVar);
        }
        return oh5.f0.f319900a;
    }
}
