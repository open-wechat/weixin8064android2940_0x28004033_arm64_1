package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;
import ox0.i2;
import r53.i3;

/* loaded from: classes7.dex */
public class b0 implements c {

    /* renamed from: a */
    public final /* synthetic */ c0 f193905a;

    public b0(c0 c0Var) {
        this.f193905a = c0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        a0 a0Var = this.f193905a.E;
        a0Var.f193898a = (ImageView) viewInflate.findViewById(R.id.a_4);
        a0Var.f193899b = (TextView) viewInflate.findViewById(R.id.odf);
        TextView textView = (TextView) viewInflate.findViewById(R.id.cut);
        a0Var.f193900c = textView;
        textView.setVisibility(8);
        a0Var.f193901d = (CheckBox) viewInflate.findViewById(R.id.mie);
        a0Var.f193902e = (RelativeLayout) viewInflate.findViewById(R.id.d1g);
        a0Var.f193903f = (LinearLayout) viewInflate.findViewById(R.id.mjc);
        a0Var.f193904g = viewInflate.findViewById(R.id.m38);
        a0Var.f193898a.setImportantForAccessibility(2);
        viewInflate.setTag(a0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        c0 c0Var = (c0) dVar;
        a0 a0Var = (a0) bVar;
        a0Var.f193899b.setCompoundDrawables(null, null, null, null);
        c0 c0Var2 = this.f193905a;
        int i16 = c0Var2.C;
        if (i16 != 0 && c0Var2.B != null) {
            a0Var.f193898a.setImageResource(i16);
            a0Var.f193899b.setText(c0Var2.B);
            return;
        }
        e3.a(c0Var.f193895x, a0Var.f193899b);
        if (d3.d4(c0Var.f193896y) || d3.g4(c0Var.f193896y)) {
            rg0.j1.i();
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(c0Var.f193896y, true);
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ra(context, a0Var.f193899b, c0Var.f193895x, d3VarN.V0(), d3VarN.O0(), (int) a0Var.f193899b.getTextSize());
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(a0Var.f193898a, c0Var.f193896y);
        if (b2.P(c0Var.f193896y)) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            a0Var.f193899b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            a0Var.f193899b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).aa(a0Var.f193899b, c0Var.f193896y, is4.a.h(context, R.dimen.cs));
        if (a0Var.f193904g != null) {
            if (d3.H3(c0Var.f193896y) || d3.f4(c0Var.f193896y)) {
                View view = a0Var.f193904g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/item/ConversationDataItem$ConversationViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/contact/item/ConversationDataItem$ConversationViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = a0Var.f193904g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/item/ConversationDataItem$ConversationViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/contact/item/ConversationDataItem$ConversationViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (TextUtils.isEmpty(c0Var.f193915f)) {
            a0Var.f193900c.setVisibility(8);
        } else {
            a0Var.f193900c.setVisibility(0);
            a0Var.f193900c.setText(c0Var.f193915f);
        }
        if (!c0Var2.f193914e) {
            a0Var.f193901d.setVisibility(8);
        } else if (d3.H3(c0Var.f193896y) || d3.f4(c0Var.f193896y)) {
            a0Var.f193901d.setVisibility(4);
        } else {
            if (z16) {
                a0Var.f193901d.setChecked(true);
                a0Var.f193901d.setEnabled(false);
                a0Var.f193901d.setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else {
                a0Var.f193901d.setChecked(z17);
                a0Var.f193901d.setEnabled(true);
            }
            a0Var.f193901d.setVisibility(0);
        }
        if (c0Var2.f193921l) {
            a0Var.f193902e.setBackground(null);
        }
        if (c0Var2.f193922m) {
            a0Var.f193903f.setBackgroundColor(context.getResources().getColor(R.color.BW_97));
        } else {
            a0Var.f193903f.setBackground(null);
        }
    }
}
