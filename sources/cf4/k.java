package cf4;

import com.tencent.mm.ui.widget.dialog.e2;

/* loaded from: classes10.dex */
public final class k implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23442a;

    public k(u uVar) {
        this.f23442a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        ef4.c0 c0Var = this.f23442a.f23471c;
        if (c0Var != null) {
            c0Var.f220909c.q();
        } else {
            kotlin.jvm.internal.o.o("consumePanel");
            throw null;
        }
    }
}
