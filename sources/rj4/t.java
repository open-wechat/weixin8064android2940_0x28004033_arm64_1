package rj4;

import com.tencent.mm.plugin.report.service.g0;
import sj1.c0;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f346653d;

    public t(u uVar) {
        this.f346653d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[9];
        u uVar = this.f346653d;
        c0 c0Var = uVar.f346656c;
        objArr[0] = c0Var != null ? c0Var.f356770j : null;
        objArr[1] = Integer.valueOf(c0Var != null ? c0Var.f356764d : 0);
        c0 c0Var2 = uVar.f346656c;
        objArr[2] = Integer.valueOf(c0Var2 != null ? c0Var2.f356768h : 0);
        String str = uVar.f346655b;
        objArr[3] = str;
        objArr[4] = com.tencent.mm.plugin.webview.webcompt.a.a(str);
        objArr[5] = Long.valueOf(uVar.f346657d);
        objArr[6] = Long.valueOf(uVar.f346658e);
        objArr[7] = Integer.valueOf(uVar.f346659f);
        objArr[8] = 1;
        g0Var.c(25512, objArr);
    }
}
