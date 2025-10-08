package com.tencent.mm.app;

import android.os.Handler;

/* loaded from: classes11.dex */
public class h implements zq.o {

    /* renamed from: a */
    public final /* synthetic */ i f50825a;

    public h(i iVar) {
        this.f50825a = iVar;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        final r2 r2Var = (r2) nVar;
        Handler handler = r2Var.getHandler();
        i iVar = this.f50825a;
        if (handler == null) {
            r2Var.onAppForeground(iVar.f50858d);
            return false;
        }
        Handler handler2 = r2Var.getHandler();
        final String str = iVar.f50858d;
        handler2.post(new Runnable() { // from class: com.tencent.mm.app.h$$a
            @Override // java.lang.Runnable
            public final void run() {
                r2Var.onAppForeground(str);
            }
        });
        return false;
    }
}
