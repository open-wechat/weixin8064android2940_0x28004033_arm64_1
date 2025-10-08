package com.tencent.mm.plugin.game.ui.message;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f133094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f133095e;

    public d0(f0 f0Var, List list) {
        this.f133095e = f0Var;
        this.f133094d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f133095e;
        ((LinkedList) f0Var.f133101e).clear();
        ((LinkedList) f0Var.f133101e).addAll(this.f133094d);
        f0Var.notifyDataSetChanged();
    }
}
