package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class j implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ q f196157d;

    public j(q qVar) {
        this.f196157d = qVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        x25.l0 l0Var;
        HashMap map;
        ft4.f stateCenter;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        q qVar = this.f196157d;
        v8 v8Var = ((u8) qVar.f196177d.get(i16)).f194260d;
        m2.j("MicroMsg.RecentForwardListViewUIC", "onItemClick() called with: adapter = " + adapter + ", view = " + view + ", position = " + i16 + ", holder = " + holder, null);
        if (((u8) qVar.f196177d.get(i16)).f194261e == 1) {
            qVar.M3(!v8Var.f194274e);
            if (v8Var.f194274e) {
                b.h();
            }
            adapter.notifyDataSetChanged();
            return;
        }
        boolean z16 = v8Var.f194274e;
        String str = v8Var.f194270a;
        if (z16) {
            q.I3(qVar, str, i16);
            b.f(i16, str);
            return;
        }
        int i17 = i16 < wu4.b.a() ? 4 : 3;
        if (v8Var.f194273d) {
            BaseMvvmActivity baseMvvmActivityC3 = qVar.C3();
            if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
                return;
            }
            Object obj = qVar.f196181h.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            stateCenter.v(new x25.r0((s25.j) obj, -1, i17));
            return;
        }
        ft4.f fVarD3 = qVar.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null && (map = l0Var.C) != null) {
            x25.j0 j0Var = new x25.j0();
            j0Var.f419600a = i17;
        }
        ft4.f fVarD32 = qVar.D3();
        if (fVarD32 != null) {
            if (str == null) {
                str = "";
            }
            fVarD32.v(new x25.a0(ph5.b0.c(str), -1));
        }
    }
}
