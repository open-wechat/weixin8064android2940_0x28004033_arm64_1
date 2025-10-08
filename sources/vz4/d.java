package vz4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.d6;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(nx4.c cVar, i8 i8Var) {
        super(1);
        this.f387631d = cVar;
        this.f387632e = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b it = (b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        hx4.y yVar = (hx4.y) this.f387631d.f315255c.a(hx4.y.class);
        i8 i8Var = this.f387632e;
        if (yVar != null) {
            ((d6) yVar).i0(i8Var);
        }
        if (yVar != null) {
            ((d6) yVar).l0(i8Var);
        }
        if (yVar != null) {
            ((d6) yVar).j0(i8Var);
        }
        return oh5.f0.f319900a;
    }
}
