package m10;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.ok;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.s1;
import nt0.t1;
import p53.u0;
import r53.i3;
import rg0.j1;
import rt.b0;
import wf1.p;

/* loaded from: classes.dex */
public final class h extends r {
    @Override // c75.r
    public int e() {
        return R.layout.ea7;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a item = (a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        Context context = holder.f20431e;
        o.e(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ComponentActivity componentActivity = (ComponentActivity) context;
        TextView textView = (TextView) holder.n(R.id.kbq);
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        String str = item.f301926d;
        d3 d3VarN = o3VarFa.n(str, true);
        String strAa = ((o53.a) ((u0) n0.c(u0.class))).aa(d3VarN);
        ao1.e eVar = (ao1.e) n0.c(ao1.e.class);
        String strH1 = d3VarN.h1();
        ((t1) eVar).getClass();
        int iO = s1.o(strH1);
        if (d3.E4(str)) {
            strAa = strAa + context.getString(R.string.n6d, Integer.valueOf(iO));
        }
        textView.setText(strAa);
        holder.n(R.id.a_4).setOnClickListener(new f(str, holder));
        View viewN = holder.n(R.id.d0v);
        int i18 = item.f301927e ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/feature/forward/ui/ForwardMsgPreviewConversationConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/feature/forward/ui/ForwardMsgPreviewConversationConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ok.i(((TextView) holder.n(R.id.kbq)).getPaint());
        b0 b0Var = (b0) n0.c(b0.class);
        View viewN2 = holder.n(R.id.a_4);
        o.f(viewN2, "getView(...)");
        ((p) b0Var).da((ImageView) viewN2, str);
        holder.n(R.id.tbq).setOnClickListener(new g(this, componentActivity, str));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
