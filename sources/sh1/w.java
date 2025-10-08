package sh1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class w extends androidx.recyclerview.widget.c2 {

    /* renamed from: f */
    public int f356421f;

    /* renamed from: g */
    public di5.a f356422g;

    /* renamed from: d */
    public final yg1.h f356419d = new yg1.h();

    /* renamed from: e */
    public List f356420e = ph5.p0.f327427d;

    /* renamed from: h */
    public final HashMap f356423h = new HashMap();

    /* renamed from: i */
    public final HashMap f356424i = new HashMap();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f356420e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        CharSequence charSequenceC;
        ph1.a1 holder = (ph1.a1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        s sVar = (s) this.f356420e.get(i16);
        CheckBox checkBox = holder.f327155d;
        checkBox.setVisibility(0);
        checkBox.setChecked(sVar.f356380c);
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class));
        ImageView imageView = holder.f327156e;
        String str = sVar.f356378a;
        wVar.aa(imageView, str);
        TextView textView = holder.f327157f;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        yg1.h hVar = this.f356419d;
        boolean zC = hVar.c(str);
        hh1.i iVar = hh1.i.f261624a;
        if (zC) {
            HashMap map = this.f356424i;
            charSequenceC = (CharSequence) map.get(str);
            if (charSequenceC == null) {
                charSequenceC = iVar.c(context, str);
                map.put(str, charSequenceC);
            }
            kotlin.jvm.internal.o.d(charSequenceC);
        } else {
            hVar.b(str, new t(this, str, context));
            charSequenceC = iVar.c(context, str);
        }
        textView.setText(charSequenceC);
        holder.f327158g.setText(x8.S1(sVar.f356379b));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.eb7, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        ph1.a1 a1Var = new ph1.a1(viewInflate);
        WeImageView weImageView = a1Var.f327159h;
        weImageView.setVisibility(8);
        a1Var.f327158g.setVisibility(0);
        a1Var.itemView.setOnClickListener(new u(a1Var, this));
        weImageView.setOnClickListener(v.f356404d);
        return a1Var;
    }

    public final boolean v() {
        return this.f356421f == this.f356420e.size();
    }
}
