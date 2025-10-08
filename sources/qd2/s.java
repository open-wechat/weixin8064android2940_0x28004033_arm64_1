package qd2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class s extends c75.r {

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.live.plugin.i f335621e;

    /* renamed from: f */
    public final aj0.c f335622f;

    public s(com.tencent.mm.plugin.finder.live.plugin.i basePlugin, aj0.c statusMonitor) {
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f335621e = basePlugin;
        this.f335622f = statusMonitor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b0w;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        CharSequence text;
        String string;
        String string2;
        String string3;
        p item = (p) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.nz_);
        TextView textView2 = (TextView) holder.n(R.id.nzg);
        TextView textView3 = (TextView) holder.n(R.id.nza);
        TextView textView4 = (TextView) holder.n(R.id.kvq);
        ok1 ok1Var = item.f335615h;
        String str = "";
        boolean z17 = true;
        if (textView != null) {
            if (ok1Var == null || (string3 = ok1Var.getString(1)) == null) {
                string3 = "";
            }
            textView.setText(string3);
        }
        if (textView2 != null) {
            if (ok1Var == null || (string2 = ok1Var.getString(2)) == null) {
                string2 = "";
            }
            textView2.setText(string2);
        }
        if (textView3 != null) {
            if (ok1Var != null && (string = ok1Var.getString(3)) != null) {
                str = string;
            }
            textView3.setText(str);
        }
        Integer numValueOf = ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null;
        int iB = is4.a.b(holder.f20431e, 6);
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) {
            text = null;
            textView4.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.ab0));
            textView4.setText(holder.itemView.getContext().getResources().getString(R.string.cz2));
            textView4.setBackgroundResource(R.drawable.a0x);
            int i18 = iB * 2;
            textView4.setPadding(i18, iB, i18, iB);
        } else if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 4)) {
            textView4.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.a5));
            textView4.setText(holder.itemView.getContext().getResources().getString(R.string.e4x));
            text = null;
            textView4.setBackground(null);
            textView4.setPadding(0, 0, 0, 0);
        } else {
            textView4.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.ab0));
            textView4.setText(holder.itemView.getContext().getResources().getString(R.string.cz2));
            textView4.setBackgroundResource(R.drawable.a0x);
            int i19 = iB * 2;
            textView4.setPadding(i19, iB, i19, iB);
            text = null;
        }
        textView4.setOnClickListener(new r(ok1Var, holder, item, this));
        CharSequence text2 = textView2 != null ? textView2.getText() : text;
        if (text2 == null || text2.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
        }
        CharSequence text3 = textView3 != null ? textView3.getText() : text;
        if (text3 == null || text3.length() == 0) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
        }
        if (textView != null) {
            text = textView.getText();
        }
        if (text != null && text.length() != 0) {
            z17 = false;
        }
        if (z17) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
