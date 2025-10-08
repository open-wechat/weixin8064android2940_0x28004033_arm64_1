package ib1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.g9;
import wd1.g2;

/* loaded from: classes8.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f269131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g9 f269132e;

    public o1(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, g9 g9Var) {
        this.f269131d = c0Var;
        this.f269132e = g9Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f269131d;
        Context context = c0Var.getContext();
        if (context == null || c0Var.getDialogContainer() == null) {
            return;
        }
        wd1.b bVar = new wd1.b(context);
        g9 g9Var = this.f269132e;
        bVar.setTitle(g9Var.f182100a);
        bVar.s(g9Var.f182101b);
        String str = g9Var.f182103d;
        if (!(str == null || str.length() == 0)) {
            bVar.u(g9Var.f182103d, true, g9Var.f182105f);
        }
        bVar.x(g9Var.f182102c, true, g9Var.f182104e);
        bVar.setOnDismissListener(new n1(g9Var));
        g2 dialogContainer = c0Var.getDialogContainer();
        kotlin.jvm.internal.o.d(dialogContainer);
        dialogContainer.b(bVar);
    }
}
