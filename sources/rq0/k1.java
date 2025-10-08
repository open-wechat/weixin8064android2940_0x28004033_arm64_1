package rq0;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f348078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f348079e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(com.tencent.mm.ui.widget.dialog.r3 r3Var, di5.l lVar) {
        super(1);
        this.f348078d = r3Var;
        this.f348079e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Addr addr = (Addr) obj;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f348078d;
        if (r3Var.isShowing()) {
            r3Var.dismiss();
        }
        this.f348079e.invoke(addr);
        return oh5.f0.f319900a;
    }
}
