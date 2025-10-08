package ko1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanAllMessagesUI f292536d;

    /* renamed from: e */
    public final /* synthetic */ TextView f292537e;

    /* renamed from: f */
    public final /* synthetic */ TextView f292538f;

    /* renamed from: g */
    public final /* synthetic */ View f292539g;

    public x(CleanAllMessagesUI cleanAllMessagesUI, TextView textView, TextView textView2, View view) {
        this.f292536d = cleanAllMessagesUI;
        this.f292537e = textView;
        this.f292538f = textView2;
        this.f292539g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanAllMessagesUI cleanAllMessagesUI = this.f292536d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanAllMessagesUI, 1, true);
        i1Var.q(cleanAllMessagesUI.getString(R.string.a_j), 17, 0);
        i1Var.f198461i = new u(cleanAllMessagesUI);
        i1Var.f198453d = new v(cleanAllMessagesUI);
        i1Var.f198469q = new w(this.f292537e, cleanAllMessagesUI, this.f292538f, this.f292539g);
        i1Var.u();
        cleanAllMessagesUI.f90266f = i1Var;
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
