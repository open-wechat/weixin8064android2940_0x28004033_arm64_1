package com.tencent.mm.plugin.finder.ui.at;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class q extends c75.r {
    public q(Boolean bool) {
    }

    @Override // c75.r
    public int e() {
        return R.layout.anw;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        s item = (s) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        TextView textView = (TextView) holder.itemView.findViewById(R.id.eno);
        textView.setTextColor(context.getResources().getColor(R.color.FG_2));
        fs2.i iVar = new fs2.i();
        Resources resources = context.getResources();
        Object[] objArr = new Object[1];
        fs2.q qVar = item.f121237h;
        String str = qVar != null ? qVar.f233099a : null;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        iVar.f233066a = resources.getString(R.string.cll, objArr);
        iVar.f233067b = item.f121237h;
        iVar.f233068c = false;
        iVar.f233069d = false;
        iVar.f233073h = textView.getPaint();
        textView.setText(es2.q.d(iVar).f233078a);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
