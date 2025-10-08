package q72;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.m;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.live.view.LiveNeat7extView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import dz0.d2;
import dz0.na;
import dz0.pa;
import java.util.List;
import kotlin.jvm.internal.o;
import o62.u;
import oh5.n;
import pp2.f5;
import pp2.k9;
import pp2.l8;
import v55.c1;
import wk5.i0;
import wq4.a72;
import wq4.kw5;
import x90.x;
import yd2.l0;

/* loaded from: classes3.dex */
public final class e extends r {
    public static final void n(e eVar, Context context, a72 a72Var) {
        eVar.getClass();
        Intent intent = new Intent();
        kw5 kw5Var = new kw5();
        kw5Var.set(1, Float.valueOf(a72Var.getFloat(1)));
        kw5Var.set(0, Float.valueOf(a72Var.getFloat(0)));
        intent.putExtra("key_location", kw5Var.toByteArray());
        intent.putExtra("key_from_type", l8.f329502f);
        k9 k9VarWc = ((d2) ((pa) n0.c(pa.class))).Wc(context);
        if (k9VarWc != null) {
            jz jzVar = (jz) k9VarWc;
            intent.putExtra("key_from_scene", jzVar.f126830m);
            intent.putExtra("key_context_id", jzVar.f126832o);
        }
        g0 g0Var = g0.INSTANCE;
        ((f5) n0.c(f5.class)).getClass();
        g0Var.z(1663L, 8L);
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        if (qy1.d.g().c(repairerConfigLocationPoiDrawer) == 1 || c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1) {
            String string = a72Var.getString(5);
            if (!(string != null && i0.w(string, "foursquare_", false)) && ((Number) a20.f118939a.g0().p()).intValue() != 0) {
                m mVarC = n0.c(na.class);
                o.f(mVarC, "getService(...)");
                na.a9((na) mVarC, context, intent, kw5Var, 0, 8, null);
                return;
            }
        }
        ((j0) ((na) n0.c(na.class))).tg(context, intent);
    }

    @Override // c75.r
    public int e() {
        return R.layout.aov;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        int I;
        l0 item = (l0) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        u uVar = u.f316865a;
        if (uVar.j(holder, item, i16, i17, z16, list)) {
            return;
        }
        LiveNeat7extView liveNeat7extView = (LiveNeat7extView) holder.n(R.id.awi);
        o.d(liveNeat7extView);
        uVar.q(liveNeat7extView);
        Context context = holder.f20431e;
        o.f(context, "getContext(...)");
        TextPaint paint = liveNeat7extView.getPaint();
        o.f(paint, "getPaint(...)");
        String strF = uVar.f(context, paint, item);
        String string = context.getString(R.string.f47405da0, item.i().getString(2));
        o.f(string, "getString(...)");
        String strJ = !(item.j().length() == 0) ? item.j() : string;
        boolean zB = o.b(strJ, string);
        String strC = uVar.c(strF, strJ);
        ((w90.e) ((x) n0.c(x.class))).getClass();
        d0 d0Var = new d0(a0.n(context, strC, 0.0f));
        d0Var.b((ForegroundColorSpan) ((n) u.f316867c).getValue(), 1, strF.length() + 1, 33);
        a72 a72VarI = item.i();
        String string2 = a72VarI.getString(2);
        if (!(string2 == null || string2.length() == 0) && (I = wk5.n0.I(d0Var, string2, 0, false, 6, null)) >= 0 && string2.length() + I <= d0Var.length()) {
            d0Var.b(new c(this, context, a72VarI), I, string2.length() + I, 33);
        }
        if (zB) {
            a72 a72VarI2 = item.i();
            Drawable drawable = context.getResources().getDrawable(R.raw.icons_filled_location);
            gk.f(drawable, context.getResources().getColor(R.color.f35883of));
            drawable.setBounds(0, 0, ((Number) ((n) u.f316870f).getValue()).intValue(), u.f316871g);
            d0Var.b(new y45.n(drawable, 1), d0Var.length() - 1, d0Var.length(), 33);
            d0Var.b(new d(this, context, a72VarI2), d0Var.length() - 1, d0Var.length(), 33);
        }
        liveNeat7extView.b(d0Var);
        uVar.i(liveNeat7extView, item.c(), 0, 1, uVar.e(), d0Var);
        uVar.r(holder, item, null);
        holder.n(R.id.awh).setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        View viewN = holder.n(R.id.awh);
        o.f(viewN, "getView(...)");
        uVar.o("LocationCommentConvert", holder, false, item, viewN);
        uVar.p("LocationCommentConvert", holder, item);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
