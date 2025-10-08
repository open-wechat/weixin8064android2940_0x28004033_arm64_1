package th1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes7.dex */
public final class y extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public List f364559d;

    /* renamed from: e */
    public final boolean f364560e;

    /* renamed from: f */
    public final u2 f364561f;

    /* renamed from: g */
    public final /* synthetic */ h0 f364562g;

    public y(h0 h0Var, List items, boolean z16) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f364562g = h0Var;
        this.f364559d = items;
        this.f364560e = z16;
        this.f364561f = new u2(128);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f364559d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b2 b2Var;
        a0 holder = (a0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        z zVar = (z) this.f364559d.get(i16);
        h0 h0Var = this.f364562g;
        ft4.f fVarJ3 = h0Var.J3();
        holder.f364403d.setChecked((fVarJ3 == null || (b2Var = (b2) fVarJ3.getState()) == null) ? false : b2Var.d(zVar.f364565a));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(holder.f364404e, zVar.f364565a);
        TextView textView = holder.f364405f;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u2 u2Var = this.f364561f;
        String str = zVar.f364565a;
        CharSequence charSequenceC = (CharSequence) u2Var.get(str);
        if (charSequenceC == null) {
            charSequenceC = hh1.i.f261624a.c(context, str);
            u2Var.put(str, charSequenceC);
        }
        textView.setText(charSequenceC);
        if (this.f364560e) {
            holder.f364406g.setText(x8.S1(zVar.f364567c));
        }
        h0Var.L3(zVar, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.eb7, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        a0 a0Var = new a0(viewInflate);
        a0Var.f364406g.setVisibility(this.f364560e ? 0 : 8);
        WeImageView weImageView = a0Var.f364407h;
        weImageView.setVisibility(8);
        View view = a0Var.itemView;
        h0 h0Var = this.f364562g;
        view.setOnClickListener(new w(a0Var, h0Var, this));
        weImageView.setOnClickListener(new x(h0Var));
        return a0Var;
    }
}
