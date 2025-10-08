package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TaskBarView f162780d;

    public p1(TaskBarView taskBarView) {
        this.f162780d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        g44.e eVar;
        Object next;
        TaskBarView taskBarView = this.f162780d;
        if (!taskBarView.Y1.contains(4) || (eVar = taskBarView.f162625h2) == null) {
            return;
        }
        Iterator it = ((ArrayList) eVar.getViewModel().f19559d).iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((MultiTaskInfo) it.next()).field_type == 21) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 != -1) {
            Iterator it5 = eVar.getViewModel().f19558c.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (((MultiTaskInfo) next).field_type == 21) {
                        break;
                    }
                }
            }
            MultiTaskInfo multiTaskInfo = (MultiTaskInfo) next;
            if (multiTaskInfo != null) {
                ((ArrayList) eVar.getViewModel().f19559d).set(i16, multiTaskInfo);
            }
            eVar.f236056n.notifyItemChanged(i16);
        }
    }
}
