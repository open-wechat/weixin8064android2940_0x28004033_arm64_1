package c35;

import androidx.appcompat.app.AppCompatActivity;
import sz2.l1;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f19397d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f19398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(l0 l0Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f19397d = l0Var;
        this.f19398e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f19397d.getIntent().getStringExtra("label_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new l1(this.f19398e, stringExtra);
    }
}
