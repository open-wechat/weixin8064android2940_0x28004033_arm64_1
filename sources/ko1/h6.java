package ko1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanOtherAccountUI f292036d;

    /* renamed from: e */
    public final /* synthetic */ TextView f292037e;

    /* renamed from: f */
    public final /* synthetic */ TextView f292038f;

    /* renamed from: g */
    public final /* synthetic */ View f292039g;

    public h6(CleanOtherAccountUI cleanOtherAccountUI, TextView textView, TextView textView2, View view) {
        this.f292036d = cleanOtherAccountUI;
        this.f292037e = textView;
        this.f292038f = textView2;
        this.f292039g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanOtherAccountUI cleanOtherAccountUI = this.f292036d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanOtherAccountUI, 1, true);
        i1Var.q(cleanOtherAccountUI.getString(R.string.dzy), 17, 0);
        i1Var.f198461i = new e6(cleanOtherAccountUI);
        i1Var.f198453d = new f6(cleanOtherAccountUI);
        i1Var.f198469q = new g6(this.f292037e, cleanOtherAccountUI, this.f292038f, this.f292039g);
        i1Var.u();
        cleanOtherAccountUI.f90399g = i1Var;
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
