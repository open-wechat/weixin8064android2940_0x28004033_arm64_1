package xp4;

import android.content.Context;
import android.widget.EditText;

/* loaded from: classes7.dex */
public class z0 implements com.tencent.mm.ui.widget.dialog.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.f0 f426184a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f426185b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f426186c;

    public z0(com.tencent.mm.ui.widget.dialog.f0 f0Var, Context context, String str) {
        this.f426184a = f0Var;
        this.f426185b = context;
        this.f426186c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.a0
    public void a(EditText editText) {
        com.tencent.mm.ui.widget.dialog.f0 f0Var;
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        if (editText == null || (g0Var = (f0Var = this.f426184a).f198397c) == null) {
            return;
        }
        if (g0Var.getWindow() != null) {
            f0Var.f198397c.getWindow().setSoftInputMode(5);
        }
        com.tencent.mm.ui.k1.c(editText, this.f426185b, this.f426186c);
        f0Var.f198397c.M = new y0(this);
    }
}
