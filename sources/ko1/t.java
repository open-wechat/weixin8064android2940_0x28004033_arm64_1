package ko1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanAllMessagesUI f292450d;

    /* renamed from: e */
    public final /* synthetic */ View f292451e;

    /* renamed from: f */
    public final /* synthetic */ View f292452f;

    /* renamed from: g */
    public final /* synthetic */ View f292453g;

    /* renamed from: h */
    public final /* synthetic */ TextView f292454h;

    /* renamed from: i */
    public final /* synthetic */ View f292455i;

    /* renamed from: m */
    public final /* synthetic */ b0 f292456m;

    public t(CleanAllMessagesUI cleanAllMessagesUI, View view, View view2, View view3, TextView textView, View view4, b0 b0Var) {
        this.f292450d = cleanAllMessagesUI;
        this.f292451e = view;
        this.f292452f = view2;
        this.f292453g = view3;
        this.f292454h = textView;
        this.f292455i = view4;
        this.f292456m = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = new s(this.f292451e, this.f292452f, this.f292453g, this.f292450d, this.f292454h, this.f292455i, this.f292456m);
        ArrayList arrayListDa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).da();
        CleanAllMessagesUI cleanAllMessagesUI = this.f292450d;
        if (arrayListDa == null || !(!arrayListDa.isEmpty())) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanAllMessagesUI, 1, true);
            i1Var.q(cleanAllMessagesUI.getString(R.string.a_k), 17, 0);
            i1Var.f198461i = new o(cleanAllMessagesUI);
            i1Var.f198469q = new p(sVar);
            i1Var.u();
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanAllMessagesUI, 1, true);
            i1Var2.q(cleanAllMessagesUI.getString(R.string.kkb, Integer.valueOf(arrayListDa.size())), 17, 0);
            i1Var2.f198461i = new m(cleanAllMessagesUI);
            i1Var2.f198469q = new n(arrayListDa, cleanAllMessagesUI, sVar);
            i1Var2.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
