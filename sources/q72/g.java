package q72;

import android.content.Context;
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
import o62.u;
import oh5.n;
import ud2.i1;
import x90.x;

/* loaded from: classes3.dex */
public final class g extends r {
    @Override // c75.r
    public int e() {
        return R.layout.aov;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        yd2.c item = (yd2.c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        LiveNeat7extView liveNeat7extView = (LiveNeat7extView) holder.n(R.id.awi);
        u uVar = u.f316865a;
        o.d(liveNeat7extView);
        uVar.q(liveNeat7extView);
        x xVar = (x) n0.c(x.class);
        Object[] objArr = {item.j()};
        Context context = holder.f20431e;
        String string = context.getString(R.string.d5t, objArr);
        ((w90.e) xVar).getClass();
        d0 d0Var = new d0(a0.i(context, string));
        d0Var.b((i1) ((n) u.f316869e).getValue(), 0, ((String) ((n) u.f316868d).getValue()).length() + 0, 33);
        liveNeat7extView.b(d0Var);
        uVar.r(holder, item, null);
        holder.n(R.id.awh).setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        holder.n(R.id.awh).setOnTouchListener(null);
        holder.n(R.id.c7g).setOnClickListener(null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
