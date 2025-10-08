package tz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.dq;
import com.tencent.mm.ui.chatting.viewitems.wb;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f368468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368469f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(nx4.c cVar, i8 i8Var, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f368467d = cVar;
        this.f368468e = i8Var;
        this.f368469f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        wb.c(it.f190748b.getContext(), this.f368467d, dq.b(this.f368468e), (CharSequence) this.f368469f.f292782d, it.f190748b, this.f368468e, 4);
        return oh5.f0.f319900a;
    }
}
