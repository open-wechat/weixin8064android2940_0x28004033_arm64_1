package p93;

import android.content.Context;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import java.util.List;
import oh5.f0;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class k extends i {
    public k(n93.a aVar) {
        super(R.layout.bxn, aVar);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.itemView.findViewById(R.id.jvb);
        f0 f0Var = null;
        roundCornerImageView.setImageDrawable(null);
        eg4 eg4VarE0 = item.f303648d.E0();
        if (eg4VarE0 != null && (string = eg4VarE0.getString(5)) != null) {
            fj0.e.f229622b.c(string, roundCornerImageView, this.f325856g);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            RoundCornerImageView roundCornerImageView2 = (RoundCornerImageView) holder.itemView.findViewById(R.id.crp);
            roundCornerImageView2.setVisibility(0);
            roundCornerImageView2.setImageResource(R.raw.float_ball_icon_search_default);
        }
    }

    @Override // p93.i
    public String n(Context context, m93.a item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        String string = item.f303648d.E0().getString(0);
        return string == null ? context.getResources().getString(R.string.o0a) : string;
    }
}
