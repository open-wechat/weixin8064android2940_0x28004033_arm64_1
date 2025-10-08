package com.tencent.mm.plugin.taskbar.ui;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TaskBarContainer f162779d;

    public p0(TaskBarContainer taskBarContainer) {
        this.f162779d = taskBarContainer;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = TaskBarContainer.N;
        TaskBarContainer taskBarContainer = this.f162779d;
        taskBarContainer.h();
        if (oj.C()) {
            int color = taskBarContainer.getResources().getColor(R.color.j7);
            TaskBarBottomView taskBarBottomView = taskBarContainer.f162614y;
            if (taskBarBottomView != null) {
                taskBarBottomView.setDrawColor(color);
                return;
            }
            return;
        }
        int color2 = taskBarContainer.getResources().getColor(R.color.a07);
        TaskBarBottomView taskBarBottomView2 = taskBarContainer.f162614y;
        if (taskBarBottomView2 != null) {
            taskBarBottomView2.setDrawColor(color2);
        }
    }
}
