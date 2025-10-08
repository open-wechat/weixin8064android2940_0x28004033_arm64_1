package hm;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263271d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f263271d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r3 r3Var = (r3) this.f263271d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
