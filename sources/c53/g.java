package c53;

import android.widget.TextView;
import com.tencent.mm.R;
import hl.e1;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l f19665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar) {
        super(2);
        this.f19665d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        l lVar = this.f19665d;
        if (str == null || str2 == null) {
            e1 e1Var = lVar.f19672u;
            if (e1Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            e1Var.a().setVisibility(8);
        } else {
            e1 e1Var2 = lVar.f19672u;
            if (e1Var2 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            e1Var2.a().setVisibility(0);
            e1 e1Var3 = lVar.f19672u;
            if (e1Var3 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (e1Var3.f262603f == null) {
                e1Var3.f262603f = (TextView) e1Var3.f262598a.findViewById(R.id.u27);
            }
            e1Var3.f262603f.setText(str);
            e1 e1Var4 = lVar.f19672u;
            if (e1Var4 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            if (e1Var4.f262600c == null) {
                e1Var4.f262600c = (TextView) e1Var4.f262598a.findViewById(R.id.u28);
            }
            e1Var4.f262600c.setText(str2);
        }
        return f0.f319900a;
    }
}
