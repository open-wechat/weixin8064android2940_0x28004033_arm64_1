package xn2;

import android.content.Context;
import android.widget.EditText;
import bv4.n0;
import com.tencent.mm.ui.k1;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.g0;
import vr.r1;

/* loaded from: classes7.dex */
public class d implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f425464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f425465b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f425466c;

    public d(f0 f0Var, Context context, String str) {
        this.f425464a = f0Var;
        this.f425465b = context;
        this.f425466c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.a0
    public void a(EditText editText) {
        f0 f0Var;
        g0 g0Var;
        if (editText == null || (g0Var = (f0Var = this.f425464a).f198397c) == null) {
            return;
        }
        if (g0Var.getWindow() != null) {
            f0Var.f198397c.getWindow().setSoftInputMode(5);
        }
        ((a15.a) ((r1) n0.c(r1.class))).getClass();
        k1.c(editText, this.f425465b, this.f425466c);
        f0Var.f198397c.M = new c(this);
    }
}
