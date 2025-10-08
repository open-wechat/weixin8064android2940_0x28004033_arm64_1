package qe2;

import android.widget.EditText;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f336124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f336125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f336126f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(kotlin.jvm.internal.h0 h0Var, EditText editText, TextView textView) {
        super(0);
        this.f336124d = h0Var;
        this.f336125e = editText;
        this.f336126f = textView;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f336125e.getText().toString();
        kotlin.jvm.internal.h0 h0Var = this.f336124d;
        h0Var.f292782d = string;
        TextView confirm = this.f336126f;
        kotlin.jvm.internal.o.f(confirm, "$confirm");
        l3.b(confirm, ((CharSequence) h0Var.f292782d).length() > 0);
        return oh5.f0.f319900a;
    }
}
