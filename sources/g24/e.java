package g24;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public final class e extends h {

    /* renamed from: e */
    public String f235250e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235259d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c holder = (c) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f235259d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        if (kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = holder.itemView.getContext();
        String strL2 = d3VarN.l2();
        TextView textView = holder.f235240e;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize));
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class));
        ImageView imageView = holder.f235239d;
        wVar.ma(imageView, str, 0.5f);
        imageView.setOnClickListener(new d(str, this, holder));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cwk, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c(this, viewInflate);
    }
}
