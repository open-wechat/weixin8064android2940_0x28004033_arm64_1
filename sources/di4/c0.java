package di4;

import android.widget.TextView;
import ph5.n0;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ f0 f211744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var) {
        super(2);
        this.f211744d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oh5.f0 f0Var;
        int iIntValue = ((Number) obj).intValue();
        TextView view = (TextView) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        fi4.j jVar = (fi4.j) n0.Y(this.f211744d.f211750b, iIntValue);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (jVar != null) {
            view.setText(((ki4.e0) jVar).f290373c);
            view.setOnClickListener(new b0(jVar));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            view.setText("");
            view.setOnClickListener(null);
        }
        return f0Var2;
    }
}
