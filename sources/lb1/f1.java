package lb1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f297134d;

    public f1(j1 j1Var) {
        this.f297134d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberAddView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f297134d;
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = j1Var.f297164d;
        String strValueOf = String.valueOf(mMFormVerifyCodeInputView != null ? mMFormVerifyCodeInputView.getText() : null);
        List list = j1Var.f297168h;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                PhoneItem phoneItem = (PhoneItem) it.next();
                boolean z17 = x8.f182599a;
                if (kotlin.jvm.internal.o.b(strValueOf, phoneItem.f82302d)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(j1Var.f297161a);
            f0Var.d(R.string.a3h);
            f0Var.f(R.string.gpa);
            f0Var.h();
        } else {
            d0 d0Var = j1Var.f297162b;
            if (d0Var != null) {
                MMFormVerifyCodeInputView mMFormVerifyCodeInputView2 = j1Var.f297164d;
                String strValueOf2 = String.valueOf(mMFormVerifyCodeInputView2 != null ? mMFormVerifyCodeInputView2.getText() : null);
                b1 b1Var = (b1) d0Var;
                boolean zK0 = x8.K0(strValueOf2);
                Context context = b1Var.f297089a;
                if (zK0) {
                    String string = context.getString(R.string.a3l);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    b1Var.a(string);
                } else {
                    String str = context.getString(R.string.mf) + strValueOf2;
                    String string2 = context.getString(R.string.me);
                    String string3 = context.getString(R.string.a4f);
                    String string4 = context.getString(R.string.a4j);
                    p0 p0Var = new p0(b1Var, strValueOf2);
                    q0 q0Var = q0.f297249d;
                    com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                    aVar.f198315a = string2;
                    aVar.f198335s = str;
                    aVar.f198338v = string3;
                    aVar.E = p0Var;
                    aVar.f198339w = string4;
                    aVar.F = q0Var;
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                    g0Var.e(aVar);
                    com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                    if (a0Var != null) {
                        a0Var.a(g0Var.f198412r);
                    }
                    g0Var.show();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberAddView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
