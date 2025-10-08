package com.tencent.mm.plugin.luckymoney.ui;

import java.util.HashSet;

/* loaded from: classes10.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f138621e;

    public o3(p3 p3Var, String str) {
        this.f138621e = p3Var;
        this.f138620d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        p3 p3Var = this.f138621e;
        ((HashSet) p3Var.f138659c.f138702e.f137381l2).remove(p3Var.f138657a.f136932n);
        if (p3Var.f138658b.getTag() != null) {
            if (this.f138620d.equals((String) p3Var.f138658b.getTag())) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(p3Var.f138659c.f138702e.getContext(), p3Var.f138658b, p3Var.f138657a.f136925d);
            }
        }
    }
}
