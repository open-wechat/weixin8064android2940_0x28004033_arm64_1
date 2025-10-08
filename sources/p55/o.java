package p55;

import android.widget.TextView;

/* loaded from: classes10.dex */
public final class o implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f324482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f324483b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f324484c;

    public o(com.tencent.mm.ui.widget.picker.b0 b0Var, TextView textView, w wVar) {
        this.f324482a = b0Var;
        this.f324483b = textView;
        this.f324484c = wVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f324482a;
        b0Var.d();
        if (z16) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.CharSequence");
            this.f324483b.setText((CharSequence) obj);
        }
        x.f324506f = b0Var.b();
        this.f324484c.f324500t = b0Var.b();
    }
}
