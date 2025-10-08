package com.tencent.mm.plugin.exdevice.ui;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n3 f94009d;

    public l3(n3 n3Var) {
        this.f94009d = n3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n3 n3Var = this.f94009d;
        ((LinkedList) n3Var.f94036d).remove(n3Var.f94042m);
        this.f94009d.notifyDataSetChanged();
        this.f94009d.f94042m = -1;
    }
}
