package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;
import qb2.r9;
import qb2.t9;
import qb2.x9;
import qb2.y9;

/* loaded from: classes9.dex */
public class l3 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f114862e;

    /* renamed from: f, reason: collision with root package name */
    public final float f114863f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.q f114864g;

    public l3(int i16, float f16, rg2.j jVar, di5.q optionClickHandler) {
        kotlin.jvm.internal.o.g(optionClickHandler, "optionClickHandler");
        this.f114862e = i16;
        this.f114863f = f16;
        this.f114864g = optionClickHandler;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e9p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        x9 x9Var;
        int i18;
        y9 y9Var;
        View view;
        int i19;
        ug2.f0 item = (ug2.f0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        int i26 = 0;
        List listI = ph5.c0.i(holder.itemView.findViewById(R.id.tkx), holder.itemView.findViewById(R.id.tky), holder.itemView.findViewById(R.id.tkz));
        int i27 = this.f114862e;
        int i28 = (int) (this.f114863f * i27);
        k3 k3Var = new k3(this, i28);
        View viewFindViewById = holder.itemView.findViewById(R.id.f42456tj5);
        kotlin.jvm.internal.o.d(viewFindViewById);
        k3Var.invoke(viewFindViewById);
        r9 r9Var = item.f372844e;
        if (r9Var == null || (x9Var = r9Var.f334872c) == null) {
            return;
        }
        ((TextView) holder.itemView.findViewById(R.id.u1_)).setText(x9Var.f335124d);
        y9 y9Var2 = item.f372846g;
        t9 t9Var = item.f372845f;
        if (t9Var != null) {
            t9Var.d(x9Var);
        }
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            ((Button) it.next()).setVisibility(8);
        }
        int i29 = 0;
        for (Object obj : ph5.n0.I0(x9Var.f335125e, 3)) {
            int i36 = i29 + 1;
            if (i29 < 0) {
                ph5.c0.p();
                throw null;
            }
            y9 y9Var3 = (y9) obj;
            Button button = (Button) ph5.n0.Y(listI, i29);
            if (button != null) {
                button.setVisibility(i26);
                button.setText(y9Var3.f335163b);
                y9Var = y9Var2;
                view = viewFindViewById;
                i19 = i28;
                button.setOnClickListener(new j3(item, this, listI, i29, y9Var3, i16, holder));
                button.setSelected(kotlin.jvm.internal.o.b(y9Var3, y9Var));
            } else {
                y9Var = y9Var2;
                view = viewFindViewById;
                i19 = i28;
            }
            y9Var2 = y9Var;
            i29 = i36;
            viewFindViewById = view;
            i28 = i19;
            i26 = 0;
        }
        View view2 = viewFindViewById;
        int i37 = i28;
        Context context = holder.f20431e;
        float fQ = is4.a.q(context);
        int paddingLeft = i27 - (view2.getPaddingLeft() + view2.getPaddingRight());
        View viewFindViewById2 = holder.itemView.findViewById(R.id.nei);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.u1_);
        if (listI.isEmpty()) {
            i18 = 0;
        } else {
            Iterator it5 = listI.iterator();
            i18 = 0;
            while (it5.hasNext()) {
                if ((((Button) it5.next()).getVisibility() == 0) && (i18 = i18 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), 0);
        int measuredHeight = textView.getMeasuredHeight();
        float fB = is4.a.b(context, 34) * fQ;
        Iterator it6 = listI.iterator();
        while (it6.hasNext()) {
            ((Button) it6.next()).getLayoutParams().height = (int) fB;
        }
        viewFindViewById2.getLayoutParams().height = (int) ji5.p.e(((i37 - measuredHeight) - (i18 > 0 ? (fB * i18) + ((fQ * is4.a.h(context, R.dimen.f36506cn)) * (i18 - 1)) : 0.0f)) - (r5 * 2), is4.a.b(context, 4), is4.a.b(context, 32));
        viewFindViewById2.requestLayout();
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }
}
