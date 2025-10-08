package com.tencent.mm.plugin.finder.live.view;

import android.os.Message;
import wq4.qu1;

/* loaded from: classes3.dex */
public final class u8 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f110313d;

    public u8(w8 w8Var) {
        this.f110313d = w8Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        de5.c cVarP;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 3) {
            w8 w8Var = this.f110313d;
            w8Var.getClass();
            tb2.e eVar = tb2.e.f363001m;
            if (eVar != null) {
                zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
                qu1 qu1Var = (qu1) w8Var.f110360b.get(Long.valueOf(((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0)));
                if (qu1Var == null) {
                    qu1Var = new qu1();
                }
                String string = qu1Var.getString(0);
                boolean z16 = !(string == null || string.length() == 0);
                tb2.e eVar2 = tb2.e.f363001m;
                boolean z17 = eVar2 != null && ((zd2.v0) eVar2.a(zd2.v0.class)).Q4();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMultiTaskManager", "addToHistory: has added = " + z16 + ", is live finished = " + z17 + ", liveId = " + ((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0) + ", objectId = " + ((zd2.x0) v0Var.business(zd2.x0.class)).f444313m, null);
                if (!z16 && !z17) {
                    qu1Var.set(1, Long.valueOf(((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0)));
                    qu1Var.set(2, ((zd2.x0) v0Var.business(zd2.x0.class)).f444321u);
                    qu1Var.set(3, Long.valueOf(((zd2.x0) v0Var.business(zd2.x0.class)).f444313m));
                    qu1Var.set(4, v0Var.f444185n);
                    qu1Var.set(5, v0Var.L1);
                    qu1Var.set(6, ((zd2.x0) v0Var.business(zd2.x0.class)).f444322v);
                    qu1Var.set(7, v0Var.f444180m);
                    w8Var.f110360b.put(Long.valueOf(((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0)), qu1Var);
                    w8Var.b();
                    cVarP = ((rd5.t0) rd5.t0.f344539d).p(new t8(((zd2.v0) v0Var.business(zd2.v0.class)).h4(), w8Var));
                }
            } else {
                cVarP = null;
            }
            if (cVarP == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveMultiTaskManager", "addToHistory: curLiveRoomData is null", null);
            }
        }
        return true;
    }
}
