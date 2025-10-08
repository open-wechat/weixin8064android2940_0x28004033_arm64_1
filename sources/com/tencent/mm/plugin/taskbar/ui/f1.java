package com.tencent.mm.plugin.taskbar.ui;

import android.content.res.Resources;

/* loaded from: classes9.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162707d;

    public f1(TaskBarView taskBarView) {
        this.f162707d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        this.f162707d.m1();
    }
}
