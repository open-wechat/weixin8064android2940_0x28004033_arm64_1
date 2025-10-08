package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f89199e;

    public d(boolean z16) {
        this.f89199e = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44350o3;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        TextView textView;
        a item = (a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.awu);
        ProgressBar progressBar = (ProgressBar) holder.n(R.id.awv);
        boolean z17 = item.f89191f;
        progressBar.setVisibility(z17 ? 0 : 8);
        int i18 = z17 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BizServiceManageFootConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/brandservice/ui/userinfo/ui/BizServiceManageDataItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/brandservice/ui/userinfo/ui/BizServiceManageFootConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/brandservice/ui/userinfo/ui/BizServiceManageDataItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!this.f89199e || (textView = (TextView) holder.n(R.id.an6)) == null) {
            return;
        }
        textView.setText(textView.getContext().getString(R.string.n5b));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
