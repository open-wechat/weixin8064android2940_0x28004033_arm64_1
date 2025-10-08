package cc2;

/* loaded from: classes.dex */
public final class t2 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a */
    public final /* synthetic */ u2 f22653a;

    public t2(u2 u2Var) {
        this.f22653a = u2Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        kotlinx.coroutines.q2 q2Var = this.f22653a.f22672h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
