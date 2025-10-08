package com.tencent.mm.plugin.game.ui.message;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f133098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f133099e;

    public e0(f0 f0Var, List list) {
        this.f133099e = f0Var;
        this.f133098d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f133099e;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = f0Var.f133102f;
        List list = this.f133098d;
        interactiveMsgMRecycleView.f133059g2 = list.size() != 15;
        int size = ((LinkedList) f0Var.f133101e).size();
        ((LinkedList) f0Var.f133101e).addAll(list);
        InteractiveMsgMRecycleView interactiveMsgMRecycleView2 = f0Var.f133102f;
        interactiveMsgMRecycleView2.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new v(interactiveMsgMRecycleView2));
        f0Var.notifyItemRangeInserted(size, list.size());
    }
}
