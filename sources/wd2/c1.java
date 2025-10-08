package wd2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390814d;

    public c1(x3 x3Var) {
        this.f390814d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f390814d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(x3Var.getContext(), 0, 0);
        View viewInflate = LayoutInflater.from(x3Var.getContext()).inflate(R.layout.aw9, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.f41750h64);
        WebView webView = (WebView) viewInflate.findViewById(R.id.fes);
        oj.o0(((TextView) viewInflate.findViewById(R.id.fer)).getPaint(), 0.8f);
        webView.loadUrl(x3Var.f391181x1);
        webView.getLayoutParams().height = nk.b(x3Var.getContext()).y / 2;
        viewFindViewById.setOnClickListener(new r3(o3Var));
        o3Var.k(viewInflate, 0, 0);
        o3Var.A();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
