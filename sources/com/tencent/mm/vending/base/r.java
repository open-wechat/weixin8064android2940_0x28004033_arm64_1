package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class r extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f199343a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, Looper looper) {
        super(looper);
        this.f199343a = uVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.f199343a.f199350c.get()) {
            Vending vending = ((k) this.f199343a.f199349b).f199339a;
            vending.loaderClear();
            vending.deadlock();
            return;
        }
        Object obj = message.obj;
        Vending vending2 = ((k) this.f199343a.f199349b).f199339a;
        x lock = vending2.getLock(obj);
        boolean zLoadFromVending = vending2.loadFromVending(lock, obj);
        if (!lock.f199361g && !zLoadFromVending) {
            vending2.notifyDataLoadedIfNeed(lock);
        }
        synchronized (this.f199343a.f199351d) {
            this.f199343a.f199348a.put(obj, t.FILLED);
        }
    }
}
