package q72;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.LiveNeat7extView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import kotlin.jvm.internal.o;
import md2.k4;
import o62.u;
import oh5.n;
import x90.x;

/* loaded from: classes3.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.aov;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        yd2.b item = (yd2.b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        u uVar = u.f316865a;
        if (uVar.j(holder, item, i16, i17, z16, list)) {
            return;
        }
        if (k4.f304092a.A(item)) {
            holder.n(R.id.awh).setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a08));
        } else {
            holder.n(R.id.awh).setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        }
        LiveNeat7extView liveNeat7extView = (LiveNeat7extView) holder.n(R.id.awi);
        o.d(liveNeat7extView);
        uVar.q(liveNeat7extView);
        Context context = holder.f20431e;
        o.f(context, "getContext(...)");
        TextPaint paint = liveNeat7extView.getPaint();
        o.f(paint, "getPaint(...)");
        String strF = uVar.f(context, paint, item);
        String str = item.f434880m;
        if (str == null) {
            o.o("msgContent");
            throw null;
        }
        String strC = uVar.c(strF, str);
        ((w90.e) ((x) n0.c(x.class))).getClass();
        d0 d0Var = new d0(a0.j(context, strC, 0.0f));
        d0Var.b((ForegroundColorSpan) ((n) u.f316867c).getValue(), 1, strF.length() + 1, 33);
        liveNeat7extView.b(d0Var);
        uVar.i(liveNeat7extView, item.c(), 0, 1, uVar.e(), d0Var);
        uVar.r(holder, item, null);
        View viewN = holder.n(R.id.awh);
        o.f(viewN, "getView(...)");
        uVar.o("AtCommentConvert", holder, false, item, viewN);
        uVar.p("AtCommentConvert", holder, item);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
