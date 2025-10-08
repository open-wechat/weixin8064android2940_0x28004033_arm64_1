package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes3.dex */
public final class y implements com.tencent.mm.pluginsdk.model.l0 {

    /* renamed from: a */
    public final /* synthetic */ int f180607a;

    /* renamed from: b */
    public final /* synthetic */ String f180608b;

    /* renamed from: c */
    public final /* synthetic */ Intent f180609c;

    public y(int i16, String str, Intent intent) {
        this.f180607a = i16;
        this.f180608b = str;
        this.f180609c = intent;
    }

    @Override // com.tencent.mm.pluginsdk.model.l0
    public void a(Context context) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(context, "context");
        if (!ph5.c0.i(3, 4, 2, 1).contains(Integer.valueOf(this.f180607a))) {
            Intent intent = this.f180609c;
            if (intent != null) {
                Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.o24));
                ArrayList arrayList = new ArrayList();
                arrayList.add(intentCreateChooser);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/otherway/OpenByOtherAppHelper$getAppList$1$1$1", "onClick", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/otherway/OpenByOtherAppHelper$getAppList$1$1$1", "onClick", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.OpenByOtherAppHelper", "launch chooser but intent is null", null);
                return;
            }
            return;
        }
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198357g = 2;
        b4Var.f198355e = false;
        c4 c4VarC = b4Var.c();
        int i17 = this.f180607a;
        String str = i17 != 1 ? i17 != 2 ? null : "mp4" : "jpg";
        n70.f0 f0Var2 = (n70.f0) bv4.n0.c(n70.f0.class);
        String str2 = this.f180608b;
        o70.a aVar = new o70.a(str2, str);
        x xVar = new x(c4VarC, this.f180609c, context);
        m70.f0 f0Var3 = (m70.f0) f0Var2;
        f0Var3.getClass();
        if (!(str2 == null || str2.length() == 0) && w6.k(str2)) {
            ((t0) t0.f344539d).g(new m70.e0(aVar, f0Var3, xVar));
            return;
        }
        m2.e(f0Var3.f302932d, "getShareFilePath invalid params: " + str2, null);
        xVar.a(-1, "");
    }
}
