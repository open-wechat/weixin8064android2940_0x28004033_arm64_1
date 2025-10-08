package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.model.q0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import r75.a0;

/* loaded from: classes3.dex */
public class TaskHeaderView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f92020d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f92021e;

    /* renamed from: f, reason: collision with root package name */
    public View f92022f;

    public TaskHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(q0 q0Var, boolean z16) {
        int i16 = q0Var.f91942c;
        if (i16 == 1) {
            this.f92020d.setText(getResources().getString(R.string.bs7));
            this.f92021e.setVisibility(8);
        } else if (i16 == 3) {
            this.f92020d.setText(getResources().getString(R.string.k3i));
            this.f92021e.setText(getResources().getString(R.string.k3h, Integer.valueOf(q0Var.f91951l)));
            this.f92021e.setVisibility(0);
        } else if (i16 == 5) {
            this.f92020d.setText(getResources().getString(R.string.brl));
            this.f92021e.setVisibility(8);
        }
        if (z16) {
            View view = this.f92022f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/TaskHeaderView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/downloader_app/ui/TaskHeaderView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f92022f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/downloader_app/ui/TaskHeaderView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/downloader_app/ui/TaskHeaderView", "setData", "(Lcom/tencent/mm/plugin/downloader_app/model/TaskInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (q0Var.f91940a) {
            this.f92020d.setTextColor(getContext().getResources().getColor(R.color.f35728k5));
            this.f92021e.setVisibility(8);
        } else {
            this.f92020d.setTextColor(getContext().getResources().getColor(R.color.f36115v2));
            this.f92021e.setVisibility(0);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f92022f = findViewById(R.id.d0u);
        this.f92020d = (TextView) findViewById(R.id.i0j);
        this.f92021e = (TextView) findViewById(R.id.m4j);
    }
}
