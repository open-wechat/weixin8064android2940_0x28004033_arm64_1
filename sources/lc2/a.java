package lc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.z3;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import nz.r;
import oh5.n;
import wq4.ew1;
import wq4.ic2;
import zp2.v0;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public void a(ic2 response) {
        o.g(response, "response");
        this.f297457e = response;
        ew1 ew1Var = (ew1) response.getCustom(31);
        if (ew1Var != null) {
            boolean z16 = ew1Var.getBoolean(4);
            ViewGroup viewGroup = this.f297456d;
            if (!z16) {
                viewGroup.setVisibility(8);
                return;
            }
            if (!this.f297446f) {
                this.f297446f = true;
                z3 z3Var = z3.f97244a;
                String strB = b();
                ((mz.m) ((r) n0.c(r.class))).getClass();
                z3Var.a(strB, "", fx1.b.c(), "person_page_lottery_his", "");
            }
            viewGroup.setVisibility(0);
        }
    }

    @Override // lc2.g
    public int c() {
        return 8;
    }

    @Override // lc2.g
    public void d() {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_lottery_his", "");
        bv4.m mVarC = n0.c(pa.class);
        o.f(mVarC, "getService(...)");
        Context context = this.f297456d.getContext();
        o.f(context, "getContext(...)");
        ((j0) n0.c(j0.class)).getClass();
        Intent intent = new Intent();
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, (Class) ((n) v0.f446742w).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveSelfLotteryHistoryResultUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveSelfLotteryHistoryResultUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
