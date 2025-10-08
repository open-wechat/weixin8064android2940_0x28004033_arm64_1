package od2;

import android.content.Context;
import android.content.res.Resources;
import android.text.style.ImageSpan;
import android.text.style.UpdateLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.pj1;
import wq4.ql1;
import wq4.th1;

/* loaded from: classes.dex */
public final class o3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: e */
    public int f318433e;

    /* renamed from: g */
    public ql1 f318435g;

    /* renamed from: h */
    public di5.l f318436h;

    /* renamed from: d */
    public final ArrayList f318432d = new ArrayList();

    /* renamed from: f */
    public int f318434f = 1;

    /* renamed from: i */
    public final int f318437i = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.ch);

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318432d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ((m3) this.f318432d.get(i16)).getClass();
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        FinderContact finderContact;
        FinderContact finderContact2;
        j3 holder = (j3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof k3)) {
            if (holder instanceof l3) {
                l3 l3Var = (l3) holder;
                int i17 = this.f318433e;
                l3Var.f318360d.setText(l3Var.itemView.getContext().getString(R.string.den, Integer.valueOf(i17 > 0 ? i17 : 0)));
                return;
            }
            return;
        }
        k3 k3Var = (k3) holder;
        pj1 pj1Var = ((m3) this.f318432d.get(i16)).f318383a;
        String nickname = null;
        th1 th1Var = pj1Var != null ? (th1) pj1Var.getCustom(0) : null;
        k3Var.f318325d.setText(String.valueOf(i16 + 1));
        int measuredWidth = (k3Var.itemView.getMeasuredWidth() - k3Var.f318325d.getMeasuredWidth()) - com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.dj);
        k3Var.f318327f.setVisibility(th1Var != null && th1Var.getInteger(7) == 3 ? 0 : 8);
        if (k3Var.f318327f.getVisibility() == 0) {
            measuredWidth -= k3Var.f318327f.getMeasuredWidth();
        }
        List<UpdateLayout> listQ = ud2.c1.q(ud2.c1.f372194a, th1Var != null ? th1Var.getList(11) : null, new int[]{12, 4}, ud2.g2.f372234i, null, 0, k3Var.f318328g, null, 0, 0, null, null, 2008, null);
        if (listQ.isEmpty()) {
            zd2.p0 p0Var = zd2.v0.f444116j6;
            LinkedList list = th1Var != null ? th1Var.getList(11) : null;
            StringBuilder sb6 = new StringBuilder();
            sb6.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getNickname());
            sb6.append(",bindFansItem");
            p0Var.b(list, sb6.toString());
        } else {
            for (UpdateLayout updateLayout : listQ) {
                ud2.c2 c2Var = updateLayout instanceof ud2.c2 ? (ud2.c2) updateLayout : null;
                measuredWidth -= c2Var != null ? c2Var.a() : 0;
            }
        }
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(ud2.c1.f372194a.n(listQ).concat(" "));
        Iterator it = listQ.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            int i19 = i18 + 1;
            d0Var.b((ImageSpan) it.next(), i18, i19, 33);
            i18 = i19;
        }
        k3Var.f318328g.setText(d0Var);
        if (this.f318434f == 1) {
            k3Var.f318329h.setText(String.valueOf(th1Var != null ? Long.valueOf(th1Var.getLong(13)) : null));
        } else {
            k3Var.f318329h.setText(String.valueOf(th1Var != null ? Long.valueOf(th1Var.getLong(15)) : null));
        }
        Integer numValueOf = Integer.valueOf(k3Var.f318329h.getMeasuredWidth());
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        int iIntValue = measuredWidth - (numValueOf != null ? numValueOf.intValue() : com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.dj));
        if (iIntValue > 0) {
            k3Var.f318326e.setMaxWidth(iIntValue);
        } else {
            k3Var.f318326e.setMaxWidth(this.f318437i);
        }
        TextView textView = k3Var.f318326e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
            nickname = finderContact.getNickname();
        }
        float textSize = k3Var.f318326e.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, nickname, textSize));
        k3Var.itemView.setOnClickListener(new n3(this, th1Var));
        TextView textView2 = k3Var.f318330i;
        ql1 ql1Var = this.f318435g;
        int integer = ql1Var != null ? ql1Var.getInteger(8) : 0;
        ql1 ql1Var2 = this.f318435g;
        int integer2 = ql1Var2 != null ? ql1Var2.getInteger(6) : -1;
        if (i16 != integer - 1 || integer <= 1 || integer2 < 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(textView2.getContext().getString(R.string.lu_, String.valueOf(integer2)));
        }
        md2.k4.f304092a.M2("FinderLiveFansListAdapter", "bindFansItem nicknameMaxWidth:" + iIntValue);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aqg, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new l3(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.aqf, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new k3(this, viewInflate2);
    }
}
