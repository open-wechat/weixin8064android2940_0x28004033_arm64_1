package lc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import nt0.kc;
import nz.r;
import oh5.f0;
import oh5.n;
import qb2.s8;
import qb2.t8;
import wq4.ew1;
import wq4.ic2;
import wq4.q02;
import zp2.v0;

/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: f, reason: collision with root package name */
    public q02 f297454f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f297455g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public void a(ic2 response) {
        f0 f0Var;
        o.g(response, "response");
        this.f297457e = response;
        ew1 ew1Var = (ew1) response.getCustom(31);
        ViewGroup viewGroup = this.f297456d;
        if (ew1Var != null) {
            this.f297454f = (q02) ew1Var.getCustom(1);
            viewGroup.setVisibility(0);
            if (!this.f297455g) {
                this.f297455g = true;
                z3 z3Var = z3.f97244a;
                String strB = b();
                ((mz.m) ((r) n0.c(r.class))).getClass();
                z3Var.a(strB, "", fx1.b.c(), "person_page_more", "");
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            viewGroup.setVisibility(8);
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
        z3Var.b(strB, fx1.b.c(), "person_page_more", "");
        pa paVar = (pa) n0.c(pa.class);
        Context context = this.f297456d.getContext();
        o.f(context, "getContext(...)");
        Intent intent = new Intent();
        q02 q02Var = this.f297454f;
        if (q02Var != null) {
            s8 s8Var = t8.f334955b;
            t8 t8Var = new t8(q02Var);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(kc.c());
            sb6.append('_');
            sb6.append(t8Var.hashCode());
            String string = sb6.toString();
            t8.f334956c.put(string, t8Var);
            intent.putExtra("KEY_PARAMS_CONFIG_MORE_OPTION_UI_BUBBLE_KEY", string);
            m2.o("Finder.FinderLiveScrollSquareBundle", "saveToIntent " + intent.hashCode() + ", " + t8Var.hashCode() + ", key:" + string, new Object[0]);
        }
        ((d2) paVar).getClass();
        ((j0) n0.c(j0.class)).getClass();
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, (Class) ((n) v0.f446740u).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveMoreOptionSettingUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveMoreOptionSettingUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
