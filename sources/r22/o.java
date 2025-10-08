package r22;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f341536d;

    /* renamed from: e */
    public final /* synthetic */ t f341537e;

    /* renamed from: f */
    public final /* synthetic */ FinderContact f341538f;

    public o(String str, t tVar, FinderContact finderContact) {
        this.f341536d = str;
        this.f341537e = tVar;
        this.f341538f = finderContact;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$initDesigner$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zH = b32.g.h(b32.h.f11556a, this.f341536d, null, false, false, 14, null);
        FinderContact contact = this.f341538f;
        t tVar = this.f341537e;
        if (zH) {
            kotlin.jvm.internal.o.f(contact, "$contact");
            if (tVar.f341547i == null) {
                i1 i1Var = new i1((Context) tVar.getContext(), 1, true);
                i1Var.q(tVar.getContext().getResources().getString(R.string.cn3), 17, 0);
                i1Var.f198461i = new i(tVar);
                i1Var.f198469q = new j(tVar, contact);
                i1Var.f198453d = new k(tVar);
                tVar.f341547i = i1Var;
            }
            i1 i1Var2 = tVar.f341547i;
            if (i1Var2 != null && !i1Var2.i()) {
                i1Var2.u();
            }
        } else {
            kotlin.jvm.internal.o.f(contact, "$contact");
            tVar.L3(contact, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$initDesigner$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
