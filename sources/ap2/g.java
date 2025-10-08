package ap2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f8518d;

    /* renamed from: e */
    public final /* synthetic */ View f8519e;

    /* renamed from: f */
    public final /* synthetic */ TextView f8520f;

    /* renamed from: g */
    public final /* synthetic */ int f8521g;

    public g(w wVar, View view, TextView textView, int i16) {
        this.f8518d = wVar;
        this.f8519e = view;
        this.f8520f = textView;
        this.f8521g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$SettingVoteViewHolder$_onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f8519e;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        w wVar = this.f8518d;
        wVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 1; i16 < 16; i16++) {
            arrayList2.add(context.getResources().getString(R.string.eju, String.valueOf(i16)));
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(view2.getContext(), arrayList2);
        b0Var.i(wVar.f8573o);
        View viewInflate = LayoutInflater.from(view2.getContext()).inflate(R.layout.b1s, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.mnn);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        b0Var.g(viewInflate);
        b0Var.f198850t = new f(b0Var, this.f8520f, wVar, this.f8521g);
        Object systemService = wVar.f8565d.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view2.getWindowToken(), 0);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$SettingVoteViewHolder$_onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
