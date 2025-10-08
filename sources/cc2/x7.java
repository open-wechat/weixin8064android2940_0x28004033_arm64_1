package cc2;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import wq4.kp1;
import x52.nl;

/* loaded from: classes.dex */
public final class x7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f22786e;

    public x7(e8 e8Var, Activity activity) {
        this.f22785d = e8Var;
        this.f22786e = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        p8 p8Var;
        e8 e8Var = this.f22785d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = e8Var.f22202c;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        Iterator it = ((ArrayList) e8Var.f22216q).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            p8Var = e8Var.f22221v;
            if (!zHasNext) {
                break;
            }
            dc2.g gVar = (dc2.g) it.next();
            gVar.t(g4Var);
            if (gVar.u() == p8Var.f22561x) {
                g4Var.g(p8Var.f22539m, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47587dy4), R.raw.icons_outlined_report_problem);
            }
        }
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        if (md2.j4.f304079a.E()) {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.N).getValue()).p()).intValue() == 1) {
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dx5, "Mb2.0:\u662f");
                kotlin.jvm.internal.o.f(string, "getString(...)");
                g4Var.g(p8Var.f22564z, p8.b(p8Var, string, "Mb2.0:\u662f", 0, 4, null), R.raw.icons_outlined_tag);
            }
        }
        MMActivity activity = p8Var.f22521d;
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            nl nlVar2 = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.N).getValue()).p()).intValue() == 1) {
                g4Var.g(p8Var.f22538l0, "\u63a8\u8350\u4fe1\u606f", R.raw.finder_icons_link);
            }
        }
        kp1 kp1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).E5;
        String string2 = kp1Var != null ? kp1Var.getString(0) : null;
        boolean z16 = !(string2 == null || string2.length() == 0);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "canShowInnerData:" + z16, null);
        if (z16) {
            g4Var.g(p8Var.f22542n0, "\u7edf\u8ba1(\u5185\u90e8)", R.raw.icons_outlined_more2);
        }
        a6.a(p8Var, g4Var);
    }
}
