package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class z9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u9 f188404d;

    public z9(u9 u9Var) {
        this.f188404d = u9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u9 u9Var = this.f188404d;
        int size = ((ArrayList) u9Var.f188183n).size();
        while (true) {
            size--;
            if (size < 20) {
                u9Var.f188182m.notifyItemRangeRemoved(20, ((ArrayList) u9Var.f188183n).size() - 20);
                return;
            } else {
                rm.c cVar = (rm.c) ((ArrayList) u9Var.f188183n).remove(size);
                if (cVar != null) {
                    u9Var.f188184o.remove(cVar);
                }
            }
        }
    }
}
