package y62;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import wq4.a70;
import wq4.b70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class gh extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ th f430737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh(th thVar) {
        super(3);
        this.f430737d = thVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        oh5.f0 f0Var;
        String string;
        a70 a70Var = (a70) obj;
        String selectKey = (String) obj2;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(selectKey, "selectKey");
        th thVar = this.f430737d;
        z52.h hVar = thVar.f431790J;
        b70 b70VarJ0 = hVar != null ? hVar.J0() : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (a70Var == null || (string = a70Var.getString(4)) == null) {
            f0Var = null;
        } else {
            a70Var.set(2, selectKey);
            MagicRewardView magicRewardView = thVar.f431797s;
            if (magicRewardView != null) {
                magicRewardView.j(string, selectKey);
            }
            thVar.U3("onCustomerSelectComponent");
            f0Var = f0Var2;
        }
        String str = thVar.f431791m;
        if (f0Var == null) {
            StringBuilder sb6 = new StringBuilder("onCustomerSelectComponent but ");
            sb6.append(ah0.b0.g(a70Var == null ? "" : a70Var));
            sb6.append(" component_key is null");
            com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        }
        boolean zN3 = thVar.N3("", thVar.I, thVar.f431790J);
        boolean zO3 = thVar.O3(thVar.I, thVar.f431790J);
        TextView textView = thVar.f431796r;
        if (textView != null) {
            textView.setEnabled(zN3 || zO3);
        }
        StringBuilder sb7 = new StringBuilder("onCustomerSelectComponent key:");
        sb7.append(selectKey);
        sb7.append(",component:");
        sb7.append(a70Var);
        sb7.append(", componentChange:");
        sb7.append(zN3);
        sb7.append(",customGiftTextChange:");
        sb7.append(zO3);
        sb7.append(", new customComponentList:");
        sb7.append(thVar.P3(b70VarJ0 != null ? b70VarJ0.getList(0) : null));
        sb7.append(" customText:");
        sb7.append(b70VarJ0 != null ? (d70) b70VarJ0.getCustom(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        return f0Var2;
    }
}
