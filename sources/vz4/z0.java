package vz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.d6;

/* loaded from: classes7.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f387800d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387801e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(nx4.c cVar, i8 i8Var) {
        super(1);
        this.f387800d = cVar;
        this.f387801e = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t0 holder = (t0) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        nx4.c cVar = this.f387800d;
        hx4.y yVar = (hx4.y) cVar.f315255c.a(hx4.y.class);
        i8 i8Var = this.f387801e;
        if (yVar != null) {
            ((d6) yVar).i0(i8Var);
        }
        if (yVar != null) {
            ((d6) yVar).l0(i8Var);
        }
        if (yVar != null) {
            ((d6) yVar).j0(i8Var);
        }
        com.tencent.mm.ui.chatting.component.g0.f187392r.b(cVar, holder.convertView, i8Var);
        return oh5.f0.f319900a;
    }
}
