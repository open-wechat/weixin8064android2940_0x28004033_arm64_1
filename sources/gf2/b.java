package gf2;

import ah0.v;
import androidx.appcompat.app.AppCompatActivity;
import b32.h;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class b implements o4 {

    /* renamed from: d */
    public final /* synthetic */ e f237973d;

    /* renamed from: e */
    public final /* synthetic */ i1 f237974e;

    public b(e eVar, i1 i1Var) {
        this.f237973d = eVar;
        this.f237974e = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            e eVar = this.f237973d;
            boolean zW = eVar.w();
            AppCompatActivity context = eVar.f441035d;
            if (zW) {
                g4Var.l(20008, context.getResources().getString(R.string.m43), R.raw.vip_filled_new, false);
            }
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((g) ((n) a20.X9).getValue()).p()).intValue();
            String str = eVar.f237977f;
            if (iIntValue == 1 && h.f11556a.b(str) != null) {
                g4Var.l(20002, context.getString(R.string.ezy), R.raw.finder_icons_filled_share, false);
            }
            if (!eVar.l()) {
                g4Var.l(20005, context.getResources().getString(R.string.dy4), R.raw.icons_outlined_report_problem, false);
            }
            if (eVar.x()) {
                o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
                v.S(new if2.c(jzVar != null ? jzVar.J3() : null, str, 1).j(), new a(this.f237974e, g4Var, eVar));
            }
        }
    }
}
