package com.tencent.mm.ui;

import android.os.Looper;
import android.os.Message;
import java.util.List;

/* loaded from: classes10.dex */
public class k3 {

    /* renamed from: a, reason: collision with root package name */
    public i3 f195853a;

    /* renamed from: b, reason: collision with root package name */
    public j3 f195854b;

    /* renamed from: c, reason: collision with root package name */
    public List f195855c;

    /* renamed from: d, reason: collision with root package name */
    public int f195856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f195857e;

    public k3(l3 l3Var) {
        this.f195857e = l3Var;
        c();
    }

    public static void a(k3 k3Var) {
        int iD;
        synchronized (k3Var) {
            iD = k3Var.d();
            k3Var.f195855c.clear();
        }
        if (iD != 2) {
            k3Var.f195853a.sendEmptyMessage(1);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        yu4.e eVarF = k3Var.f195857e.f();
        l3 l3Var = k3Var.f195857e;
        g3 g3VarH = l3Var.h(eVarF);
        com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor fillCursor last : %d  count %d ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(g3VarH.a()));
        i3 i3Var = k3Var.f195853a;
        i3Var.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.obj = g3VarH;
        messageObtain.what = 2;
        i3Var.sendMessage(messageObtain);
    }

    public final void b() {
        j3 j3Var = this.f195854b;
        j3Var.removeMessages(j3Var.f195814d);
        j3Var.removeMessages(j3Var.f195815e);
        i3 i3Var = this.f195853a;
        i3Var.f195731a = true;
        i3Var.removeMessages(1);
        i3Var.removeMessages(2);
        this.f195855c.clear();
        this.f195856d = 0;
    }

    public final void c() {
        this.f195853a = new i3(this, Looper.getMainLooper());
        if (!(qy1.d.g().i("clicfg_cursor_data_adater_work_handler", 0, true, true) == 1)) {
            this.f195854b = new j3(this, rg0.j1.e().a());
            return;
        }
        this.f195854b = new j3(this, this.f195857e.f195893d + "#WorkerHandler");
    }

    public final int d() {
        if (this.f195855c.size() > 1) {
            return 2;
        }
        if (this.f195855c.size() == 1) {
            return ((Integer) this.f195855c.get(0)).intValue();
        }
        return 0;
    }
}
