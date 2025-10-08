package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.storage.y2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162699e;

    public e1(TaskBarView taskBarView, int i16) {
        this.f162699e = taskBarView;
        this.f162698d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f162698d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onSectionDeleted %d", Integer.valueOf(i16));
        TaskBarView taskBarView = this.f162699e;
        if (i16 == 4 && !((ArrayList) taskBarView.W1.a(4).f19559d).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "showDataList not empty!", null);
            return;
        }
        int i17 = TaskBarView.W2;
        int iIndexOf = taskBarView.Y1.indexOf(Integer.valueOf(i16));
        if (iIndexOf == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "section not found!", null);
            return;
        }
        ArrayList arrayList = taskBarView.Y1;
        arrayList.remove(iIndexOf);
        taskBarView.getAdapter().notifyItemRemoved(iIndexOf);
        int size = arrayList.size();
        boolean zContains = arrayList.contains(5);
        boolean z16 = size - (zContains ? 1 : 0) == 1 && ((Integer) arrayList.get(zContains ? 1 : 0)).intValue() == 3;
        taskBarView.u1();
        if (arrayList.size() > size || z16) {
            if (z16) {
                taskBarView.getAdapter().notifyItemChanged(arrayList.indexOf(3));
                return;
            }
            if (arrayList.size() > (zContains ? 1 : 0) + 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "other tips show[remove section], mark", null);
                rg0.j1.u().d().x(y2.USERINFO_TASKBAR_HAS_SHOWED_EMPTY_OTHER_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            }
            taskBarView.getAdapter().notifyItemInserted(arrayList.size() - 1);
        }
    }
}
