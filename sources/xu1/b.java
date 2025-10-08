package xu1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;
import oh5.f0;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dw3 f427634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f427635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427636f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(dw3 dw3Var, e eVar, String str) {
        super(0);
        this.f427634d = dw3Var;
        this.f427635e = eVar;
        this.f427636f = str;
    }

    @Override // di5.a
    public Object invoke() {
        dw3 dw3Var = this.f427634d;
        e eVar = this.f427635e;
        if (dw3Var != null) {
            eVar.f427643d.dismiss();
            su1.i.d(eVar.f427640a, null, 1111, 0, this.f427636f, "");
            eVar.f427641b.a(false);
        } else {
            r1 r1Var = new r1(eVar.f427640a);
            Context context = eVar.f427640a;
            r1Var.g(context.getResources().getString(R.string.jjz));
            r1Var.n(context.getResources().getString(R.string.f46478x1));
            r1Var.l(new a(eVar));
            r1Var.o();
        }
        return f0.f319900a;
    }
}
