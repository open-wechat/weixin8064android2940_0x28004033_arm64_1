package com.tencent.mm.plugin.taskbar.ui;

import android.content.res.Resources;

/* loaded from: classes9.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162722d;

    public i1(TaskBarView taskBarView) {
        this.f162722d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        TaskBarView.g1(this.f162722d);
    }
}
