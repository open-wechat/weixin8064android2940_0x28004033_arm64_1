package cc2;

/* loaded from: classes.dex */
public final class w8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(p8 p8Var) {
        super(1);
        this.f22756d = p8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.view.w2 w2Var;
        com.tencent.mm.plugin.finder.view.w2 w2Var2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p8 p8Var = this.f22756d;
        if (zBooleanValue) {
            e8 e8Var = p8Var.f22525f;
            if (e8Var != null && (w2Var2 = e8Var.f22207h) != null) {
                w2Var2.i();
            }
        } else {
            e8 e8Var2 = p8Var.f22525f;
            if (e8Var2 != null && (w2Var = e8Var2.f22207h) != null) {
                w2Var.f125222o = true;
                w2Var.h();
            }
        }
        return oh5.f0.f319900a;
    }
}
