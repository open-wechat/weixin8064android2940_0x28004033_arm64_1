package rq0;

/* loaded from: classes6.dex */
public final class a9 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ d9 f347773d;

    public a9(d9 d9Var) {
        this.f347773d = d9Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        de5.c cVar;
        b7 b7Var = (b7) obj;
        b7 b7Var2 = b7.f347807f;
        d9 d9Var = this.f347773d;
        if (b7Var == b7Var2) {
            d9Var.B3();
            return;
        }
        if ((b7Var != b7.f347806e && b7Var != b7.f347812n && b7Var != b7.f347811m) || d9Var.f347882d || (cVar = d9Var.f347885g) == null) {
            return;
        }
        try {
            cVar.cancel(true);
        } catch (Exception unused) {
        }
        d9Var.f347885g = null;
    }
}
