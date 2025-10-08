package te2;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.LinkedList;
import md2.k4;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;

/* loaded from: classes.dex */
public final class f3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final boolean f363930d;

    /* renamed from: e */
    public final boolean f363931e;

    /* renamed from: f */
    public final oh5.g f363932f;

    public f3(boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        this.f363930d = z16;
        this.f363931e = z17;
        this.f363932f = oh5.h.a(e3.f363920d);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return v().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        d3 holder = (d3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        String string = ((t2) v().get(i16)).f364072d.getString(2);
        int integer = ((t2) v().get(i16)).f364071c.getInteger(1);
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(string, f40.f119622f));
        ImageView imageView = holder.f363894d;
        kotlin.jvm.internal.o.f(imageView, "<get-giftThumb>(...)");
        ((gj0.b) cVarA).c(imageView);
        Resources resources = holder.itemView.getContext().getResources();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(integer);
        sb6.append(' ');
        String string2 = resources.getString(R.string.lj3, sb6.toString());
        TextView textView = holder.f363895e;
        textView.setText(string2);
        if (this.f363930d) {
            textView.setTextColor(Color.parseColor("#e5000000"));
        }
        k4.f304092a.a3(textView);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        View viewInflate;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        kotlin.jvm.internal.o.g(parent, "parent");
        if (this.f363931e) {
            viewInflate = View.inflate(parent.getContext(), R.layout.e47, null);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(is4.a.a(parent.getContext(), 8.0f));
            }
        } else {
            viewInflate = View.inflate(parent.getContext(), R.layout.dej, null);
            ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(is4.a.a(parent.getContext(), 8.0f));
            }
        }
        return new d3(viewInflate);
    }

    public final LinkedList v() {
        return (LinkedList) ((oh5.n) this.f363932f).getValue();
    }
}
