package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.dl;
import com.tencent.mm.plugin.finder.view.wk;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180264e;

    public u3(ChatFooter chatFooter, String str) {
        this.f180264e = chatFooter;
        this.f180263d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$88", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        final Activity context = this.f180264e.D2.a().g();
        kotlin.jvm.internal.o.g(context, "context");
        String targetUsername = this.f180263d;
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        w2Var.g(View.inflate(context, R.layout.due, null), new FrameLayout.LayoutParams(context.getResources().getDisplayMetrics().widthPixels, -2));
        w2Var.a();
        w2Var.c(true);
        View view2 = w2Var.f125216f;
        TextView textView = (TextView) view2.findViewById(R.id.obc);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        final TextView textView2 = (TextView) view2.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.d(textView2);
        sj.a(textView2);
        final WxRecyclerView wxRecyclerView = (WxRecyclerView) view2.findViewById(R.id.lqa);
        final ArrayList arrayList2 = new ArrayList();
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.FinderWxProfileApi$openIdHalf$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new vk(new bl(textView2, context, arrayList2, wxRecyclerView));
            }
        }, arrayList2, false));
        int integer = k12.b.f285577e.u1().getInteger(4);
        xl.f125344b = integer;
        xl.f125345c = integer;
        for (k91 k91Var : ld2.g2.f297647a.b()) {
            String string = k91Var.getString(0);
            String str = "";
            if (string == null) {
                string = "";
            }
            int integer2 = k91Var.getInteger(2);
            String string2 = k91Var.getString(1);
            if (string2 != null) {
                str = string2;
            }
            arrayList2.add(new wk(string, integer2, str));
        }
        androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        textView2.setEnabled(false);
        textView2.setOnClickListener(new dl(context, w2Var, targetUsername));
        w2Var.i();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$88", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
