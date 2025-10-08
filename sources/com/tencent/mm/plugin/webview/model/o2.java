package com.tencent.mm.plugin.webview.model;

import java.util.ArrayList;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f172972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f172973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f172974f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f172975g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vi5 f172976h;

    public o2(int i16, int i17, u2 u2Var, ArrayList arrayList, vi5 vi5Var) {
        this.f172972d = i16;
        this.f172973e = i17;
        this.f172974f = u2Var;
        this.f172975g = arrayList;
        this.f172976h = vi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f172972d != 0 || this.f172973e != 0) {
            u2 u2Var = this.f172974f;
            u2Var.a(this.f172976h, u2Var.f173066c, u2Var.f173069f, u2Var.f173070g, u2Var.f173071h);
        } else {
            u2 u2Var2 = this.f172974f;
            u2Var2.f173069f.clear();
            u2Var2.f173069f.addAll(this.f172975g);
        }
    }
}
