package com.tencent.mm.plugin.webview.model;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rt.e0 f172846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f172847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172848f;

    public g0(rt.e0 e0Var, h0 h0Var, String str) {
        this.f172846d = e0Var;
        this.f172847e = h0Var;
        this.f172848f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewShrotcutManager", "expired", null);
        List list = j0.f172918a;
        rt.e0 e0Var = this.f172846d;
        if (((LinkedList) list).contains(e0Var)) {
            ((LinkedList) list).remove(e0Var);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().n(e0Var);
            h0 h0Var = this.f172847e;
            if (h0Var != null) {
                h0Var.a(this.f172848f, false);
            }
        }
    }
}
