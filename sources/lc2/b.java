package lc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.ui.FinderManagementUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.pa;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import nz.r;

/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297447f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public int c() {
        if (this.f297447f) {
            return 0;
        }
        this.f297447f = true;
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.a(strB, "", fx1.b.c(), "person_page_privacy", "");
        String strB2 = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        lf0.g gVar = new lf0.g();
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "2");
        z3Var.a(strB2, "", strC, "identity_privacy_enter", gVar.toString());
        return 0;
    }

    @Override // lc2.g
    public void d() {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_privacy", "");
        bv4.m mVarC = n0.c(pa.class);
        o.f(mVarC, "getService(...)");
        Context context = this.f297456d.getContext();
        o.f(context, "getContext(...)");
        Intent intent = new Intent();
        intent.putExtra("intent_status_from_live_square_center", true);
        ((j0) n0.c(j0.class)).getClass();
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.putExtra("KEY_SOURCE", (Serializable) 0);
        intent.setClass(context, FinderManagementUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveManagementUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveManagementUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        String strB2 = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        lf0.g gVar = new lf0.g();
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "2");
        z3Var.b(strB2, strC, "identity_privacy_enter", gVar.toString());
    }
}
