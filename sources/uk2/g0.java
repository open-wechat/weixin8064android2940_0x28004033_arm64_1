package uk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;
import wk2.u5;
import wk2.x4;
import wq4.fu1;
import wq4.yw3;
import zd2.c6;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h1 h1Var) {
        super(3);
        this.f373684d = h1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errmsg = (String) obj2;
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        kotlin.jvm.internal.o.g((fu1) obj3, "<anonymous parameter 2>");
        h1 h1Var = this.f373684d;
        if (zBooleanValue) {
            h1.O(h1Var, null, 0, true, false, 8, null);
            u5 u5VarK = h1Var.k();
            yw3 yw3Var = ((c6) u5VarK.f393097f.a(c6.class)).H;
            if (yw3Var != null) {
                h12.f fVar = h12.f.f257991a;
                View viewFindViewById = u5VarK.o().findViewById(R.id.fln);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                fVar.j(viewFindViewById, 20.0f, 20.0f);
                View viewFindViewById2 = u5VarK.o().findViewById(R.id.flo);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                fVar.g((TextView) viewFindViewById2, 12.0f);
                View viewO = u5VarK.o();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkShowLicense", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewO, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkShowLicense", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                u5VarK.o().setOnClickListener(new x4(u5VarK, yw3Var));
                View viewFindViewById3 = u5VarK.o().findViewById(R.id.flo);
                TextView textView = (TextView) viewFindViewById3;
                kotlin.jvm.internal.o.d(textView);
                textView.setTextSize(1, (js4.e.g() * 12.0f) / 400);
                kotlin.jvm.internal.o.f(viewFindViewById3, "apply(...)");
                ((TextView) viewFindViewById3).setTextSize(1, 12.0f);
            }
        } else {
            u7.makeText(h1Var.f373696d.getContext(), h1Var.f373696d.getContext().getResources().getString(R.string.eea), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
