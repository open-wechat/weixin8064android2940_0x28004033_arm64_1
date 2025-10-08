package com.tencent.mm.ui.conversation;

import android.text.TextUtils;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f194877e;

    public j2(o2 o2Var, String str, String str2) {
        this.f194876d = str;
        this.f194877e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(0L, this.f194876d).f347349i;
        if (linkedList.size() == 0) {
            return;
        }
        rn0.q0 q0Var = (rn0.q0) linkedList.getFirst();
        if (TextUtils.isEmpty(q0Var.f347509e)) {
            return;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).c(q0Var.f347509e, q0Var.f347516o, 92, this.f194877e, new Object[0]);
    }
}
