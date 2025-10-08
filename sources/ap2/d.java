package ap2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f8500d;

    /* renamed from: e */
    public final /* synthetic */ w f8501e;

    /* renamed from: f */
    public final /* synthetic */ int f8502f;

    /* renamed from: g */
    public final /* synthetic */ TextView f8503g;

    public d(View view, w wVar, int i16, TextView textView) {
        this.f8500d = view;
        this.f8501e = wVar;
        this.f8502f = i16;
        this.f8503g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$SettingVoteViewHolder$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f8500d;
        i1 i1Var = new i1(view2.getContext(), 1, false);
        w wVar = this.f8501e;
        View view3 = this.f8500d;
        i1Var.f198461i = new b(wVar, view3);
        i1Var.f198469q = new c(wVar, this.f8502f, this.f8503g, view3, i1Var);
        Object systemService = wVar.f8565d.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view2.getWindowToken(), 0);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$SettingVoteViewHolder$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
