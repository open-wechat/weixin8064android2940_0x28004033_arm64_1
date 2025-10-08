package com.tencent.mm.plugin.taskbar.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162842d;

    public x1(TaskBarView taskBarView, TaskBarView.AnonymousClass1 anonymousClass1) {
        this.f162842d = taskBarView;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        h3 h3VarV0 = recyclerView.v0(view);
        if (h3VarV0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TaskBarView", "null holder", null);
            return;
        }
        int adapterPosition = h3VarV0.getAdapterPosition();
        if (e3Var.f7707k && adapterPosition == -1) {
            adapterPosition = h3VarV0.getOldPosition();
        }
        int itemViewType = h3VarV0.getItemViewType();
        TaskBarView taskBarView = this.f162842d;
        if (adapterPosition == 0 || itemViewType == 2 || itemViewType == 7) {
            rect.top = 0;
        } else if (itemViewType == 4) {
            if (taskBarView.Y1.contains(2) || taskBarView.Y1.contains(1) || taskBarView.Y1.contains(7)) {
                rect.top = is4.a.f(view.getContext(), R.dimen.f36518cz);
            } else {
                rect.top = 0;
            }
        }
        if (itemViewType == 3) {
            rect.top = taskBarView.getEmptyViewTopMargin();
        }
        ArrayList arrayList = taskBarView.Y1;
        if (itemViewType == ((Integer) arrayList.get(arrayList.size() - 1)).intValue()) {
            rect.bottom = is4.a.f(view.getContext(), R.dimen.f36530db);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "getItemOffsets index:%d sectionType:%d rect:%s", Integer.valueOf(adapterPosition), Integer.valueOf(itemViewType), rect);
    }
}
