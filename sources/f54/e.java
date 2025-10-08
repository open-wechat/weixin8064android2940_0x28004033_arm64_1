package f54;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import e64.b2;
import ia0.f1;
import ja0.k0;
import java.util.List;
import kotlin.jvm.internal.o;
import qp4.m1;
import rt.z;
import vx2.q;
import x90.x;

/* loaded from: classes7.dex */
public final class e extends r {
    @Override // c75.r
    public int e() {
        return R.layout.czh;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        z54.b item = (z54.b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        wx2.e eVar = (wx2.e) n0.c(wx2.e.class);
        b2 b2Var = item.f442004e;
        d3 d3VarAa = ((q) eVar).aa(b2Var.f219040f, 1);
        Context context = holder.f20431e;
        if (d3VarAa == null || !d3VarAa.u2()) {
            ((TextView) holder.n(R.id.oog)).setText(b2Var.f219038d);
            vu0.a.b().g(b2Var.f219039e, (ImageView) holder.n(R.id.hke));
            holder.itemView.setOnClickListener(null);
        } else {
            ((TextView) holder.n(R.id.oog)).setText(((f1) ((k0) n0.c(k0.class))).da((TextView) holder.n(R.id.oog), d3VarAa.h1(), ((w90.e) ((x) n0.c(x.class))).Ia(context, d3VarAa.l2(), is4.a.h(context, R.dimen.f36708ia)), s44.c.CONVERSATION_LIST, is4.a.h(context, R.dimen.f36708ia)));
            ((w) ((z) n0.c(z.class))).aa((ImageView) holder.n(R.id.hke), d3VarAa.h1());
            holder.itemView.setOnClickListener(new d(d3VarAa, holder));
        }
        ImageView imageView = (ImageView) holder.n(R.id.haq);
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.icons_outlined_like);
        gk.f(drawable, a3.f181960a.getResources().getColor(R.color.f35552f5));
        imageView.setImageDrawable(drawable);
        ((TextView) holder.n(R.id.oqb)).setText(m1.f(context, b2Var.f219042h * 1000, true));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
