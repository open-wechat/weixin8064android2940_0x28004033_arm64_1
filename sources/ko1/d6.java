package ko1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanOtherAccountUI f291944d;

    /* renamed from: e */
    public final /* synthetic */ View f291945e;

    /* renamed from: f */
    public final /* synthetic */ View f291946f;

    /* renamed from: g */
    public final /* synthetic */ View f291947g;

    /* renamed from: h */
    public final /* synthetic */ TextView f291948h;

    /* renamed from: i */
    public final /* synthetic */ TextView f291949i;

    /* renamed from: m */
    public final /* synthetic */ int f291950m;

    /* renamed from: n */
    public final /* synthetic */ View f291951n;

    /* renamed from: o */
    public final /* synthetic */ m6 f291952o;

    public d6(CleanOtherAccountUI cleanOtherAccountUI, View view, View view2, View view3, TextView textView, TextView textView2, int i16, View view4, m6 m6Var) {
        this.f291944d = cleanOtherAccountUI;
        this.f291945e = view;
        this.f291946f = view2;
        this.f291947g = view3;
        this.f291948h = textView;
        this.f291949i = textView2;
        this.f291950m = i16;
        this.f291951n = view4;
        this.f291952o = m6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanOtherAccountUI cleanOtherAccountUI = this.f291944d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanOtherAccountUI, 1, true);
        View view2 = this.f291945e;
        View view3 = this.f291946f;
        View view4 = this.f291947g;
        TextView textView = this.f291948h;
        TextView textView2 = this.f291949i;
        int i16 = this.f291950m;
        View view5 = this.f291951n;
        m6 m6Var = this.f291952o;
        i1Var.q(cleanOtherAccountUI.getString(R.string.dyi), 17, 0);
        i1Var.f198461i = new y5(cleanOtherAccountUI);
        i1Var.f198469q = new c6(view2, view3, view4, textView, cleanOtherAccountUI, textView2, i16, view5, m6Var);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
