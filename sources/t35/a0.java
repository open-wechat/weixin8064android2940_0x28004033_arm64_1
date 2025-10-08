package t35;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import nt0.kc;

/* loaded from: classes7.dex */
public final class a0 extends c {

    /* renamed from: e */
    public final v35.a0 f360648e;

    public a0(nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext, v35.a0 processor) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360648e = processor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.d17;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        u35.l item = (u35.l) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        WeImageView weImageView = (WeImageView) holder.n(R.id.hjz);
        TextView textView = (TextView) holder.n(R.id.olw);
        weImageView.s(item.f369726u, item.f369727v);
        textView.setText(item.f369728w);
        long jMin = Math.min(Math.max(kc.c() - item.f369729x, 0L), 5000L);
        v35.a0 a0Var = this.f360648e;
        q3 q3VarP = a0Var.f186947d.p();
        Runnable runnable = a0Var.f378074g;
        q3VarP.removeCallbacks(runnable);
        a0Var.f186947d.p().postDelayed(runnable, jMin);
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
