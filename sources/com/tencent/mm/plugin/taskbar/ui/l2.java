package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f162740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f162741e;

    public l2(LinkedList linkedList, o2 o2Var) {
        this.f162740d = linkedList;
        this.f162741e = o2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "async remove timeout taskbar item", null);
        for (MultiTaskInfo multiTaskInfo : this.f162740d) {
            this.f162741e.g(multiTaskInfo, 0, 2, 5);
            ((x34.e0) bv4.n0.c(x34.e0.class)).ma(multiTaskInfo);
            ((x34.e0) ((x34.s) bv4.n0.c(x34.s.class))).ya(multiTaskInfo.field_id, false, 5);
        }
    }
}
