package com.tencent.mm.app;

import android.os.Handler;

/* loaded from: classes11.dex */
public class j implements zq.o {

    /* renamed from: a */
    public final /* synthetic */ k f50866a;

    public j(k kVar) {
        this.f50866a = kVar;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        final r2 r2Var = (r2) nVar;
        Handler handler = r2Var.getHandler();
        k kVar = this.f50866a;
        if (handler == null) {
            r2Var.onAppBackground(kVar.f50892d);
            return false;
        }
        Handler handler2 = r2Var.getHandler();
        final String str = kVar.f50892d;
        handler2.post(new Runnable() { // from class: com.tencent.mm.app.j$$a
            @Override // java.lang.Runnable
            public final void run() {
                r2Var.onAppBackground(str);
            }
        });
        return false;
    }
}
