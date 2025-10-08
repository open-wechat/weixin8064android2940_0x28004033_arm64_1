package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181227d;

    public i(AppChooserUI appChooserUI) {
        this.f181227d = appChooserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppChooserUI appChooserUI = this.f181227d;
        appChooserUI.f180910s = true;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(appChooserUI);
        appChooserUI.f180904n = v1Var;
        v1Var.j(R.layout.acv);
        View view2 = appChooserUI.f180904n.f198618f;
        oj.p0(((TextView) view2.findViewById(R.id.e1p)).getPaint());
        Button button = (Button) view2.findViewById(R.id.e1m);
        Button button2 = (Button) view2.findViewById(R.id.e1n);
        button.setOnClickListener(new j(appChooserUI));
        button2.setOnClickListener(appChooserUI.T);
        appChooserUI.f180905o = (WxRecyclerView) view2.findViewById(R.id.e1o);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.pluginsdk.ui.tools.AppChooserUI.17
            public AnonymousClass17() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int i16) {
                return i16 == 2 ? new z(AppChooserUI.this) : new x(AppChooserUI.this);
            }
        }, appChooserUI.E, true);
        appChooserUI.f180906p = wxRecyclerAdapter;
        wxRecyclerAdapter.M(new k(appChooserUI), false);
        appChooserUI.f180905o.setLayoutManager(new LinearLayoutManager(appChooserUI));
        appChooserUI.f180905o.setAdapter(appChooserUI.f180906p);
        appChooserUI.f180906p.notifyDataSetChanged();
        appChooserUI.f180904n.m(appChooserUI.Y);
        appChooserUI.f180904n.q();
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).da(3, appChooserUI.A, "", appChooserUI.H);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
