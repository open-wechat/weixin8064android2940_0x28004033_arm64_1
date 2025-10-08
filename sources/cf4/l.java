package cf4;

import com.tencent.mm.ui.widget.dialog.v1;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f23446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u uVar) {
        super(1);
        this.f23446d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ef4.c0 it = (ef4.c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f23446d;
        ef4.c0 c0Var = uVar.f23471c;
        if (c0Var == null) {
            kotlin.jvm.internal.o.o("consumePanel");
            throw null;
        }
        c0Var.f220909c.o();
        ge4.l lVar = uVar.f23469a;
        v1 v1Var = new ef4.f0(lVar.f237864l, lVar.f237854b).f220967a;
        v1Var.f198628s = new k(uVar);
        v1Var.q();
        return oh5.f0.f319900a;
    }
}
