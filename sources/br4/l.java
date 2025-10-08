package br4;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelsimple.w0;
import com.tencent.mm.qqlogin.LogoutEmptyUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f17538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f17539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17540g;

    public l(p pVar, n1 n1Var, int i16, int i17) {
        this.f17537d = pVar;
        this.f17538e = n1Var;
        this.f17539f = i16;
        this.f17540g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1VarD = j1.d();
        p pVar = this.f17537d;
        s1VarD.s(255, pVar.f17548c);
        pVar.f17548c = null;
        e4 e4Var = pVar.f17549d;
        if (e4Var != null) {
            if (e4Var != null) {
                e4Var.d();
            }
            pVar.f17549d = null;
        }
        ProgressDialog progressDialog = pVar.f17551f;
        if (progressDialog != null && progressDialog != null) {
            progressDialog.dismiss();
        }
        n1 n1Var = this.f17538e;
        if (n1Var.getType() == 255) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.modelsimple.NetSceneQueryHasPswd");
            if (((w0) n1Var).f67298f == 2) {
                if (this.f17539f != -3 || this.f17540g != 4) {
                    p.a(pVar);
                    return;
                }
                Context context = a3.f181960a;
                Intent intent = new Intent(a3.f181960a, (Class<?>) LogoutEmptyUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/qqlogin/ChangeQQLogoutHelper$queryHasPwdAndLogout$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/qqlogin/ChangeQQLogoutHelper$queryHasPwdAndLogout$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }
}
