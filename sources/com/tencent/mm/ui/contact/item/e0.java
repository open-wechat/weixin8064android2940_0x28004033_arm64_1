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
public class e0 implements c {

    /* renamed from: a */
    public final /* synthetic */ f0 f193940a;

    public e0(f0 f0Var) {
        this.f193940a = f0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        d0 d0Var = this.f193940a.C;
        d0Var.f193933a = (ImageView) viewInflate.findViewById(R.id.a_4);
        d0Var.f193934b = (TextView) viewInflate.findViewById(R.id.odf);
        TextView textView = (TextView) viewInflate.findViewById(R.id.cut);
        d0Var.f193935c = textView;
        textView.setVisibility(8);
        d0Var.f193936d = (CheckBox) viewInflate.findViewById(R.id.mie);
        d0Var.f193937e = (RelativeLayout) viewInflate.findViewById(R.id.d1g);
        d0Var.f193938f = (LinearLayout) viewInflate.findViewById(R.id.mjc);
        d0Var.f193939g = viewInflate.findViewById(R.id.m38);
        d0Var.f193933a.setImportantForAccessibility(2);
        viewInflate.setTag(d0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        f0 f0Var = (f0) dVar;
        d0 d0Var = (d0) bVar;
        d0Var.f193934b.setCompoundDrawables(null, null, null, null);
        f0 f0Var2 = this.f193940a;
        f0Var2.getClass();
        e3.a(f0Var.f193895x, d0Var.f193934b);
        if (d3.d4(f0Var.f193896y)) {
            rg0.j1.i();
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(f0Var.f193896y, true);
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ra(context, d0Var.f193934b, f0Var.f193895x, d3VarN.V0(), d3VarN.O0(), (int) d0Var.f193934b.getTextSize());
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(d0Var.f193933a, f0Var.f193896y);
        if (b2.P(f0Var.f193896y)) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            d0Var.f193934b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            d0Var.f193934b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (TextUtils.isEmpty(f0Var.f193915f)) {
            d0Var.f193935c.setVisibility(8);
        } else {
            d0Var.f193935c.setVisibility(0);
            d0Var.f193935c.setText(f0Var.f193915f);
        }
        if (d3.E4(f0Var.f193896y) || d3.H3(f0Var.f193896y)) {
            d0Var.f193936d.setVisibility(4);
            View view = d0Var.f193939g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/item/ConversationMemberDataItem$ConversationMemberViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/item/ConversationMemberDataItem$ConversationMemberViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = d0Var.f193939g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/item/ConversationMemberDataItem$ConversationMemberViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/contact/item/ConversationMemberDataItem$ConversationMemberViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                d0Var.f193936d.setChecked(true);
                d0Var.f193936d.setEnabled(false);
                d0Var.f193936d.setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else {
                d0Var.f193936d.setChecked(z17);
                d0Var.f193936d.setEnabled(true);
            }
            d0Var.f193936d.setVisibility(0);
        }
        if (f0Var2.f193921l) {
            d0Var.f193937e.setBackground(null);
        }
        if (f0Var2.f193922m) {
            d0Var.f193938f.setBackgroundColor(context.getResources().getColor(R.color.BW_97));
        } else {
            d0Var.f193938f.setBackground(null);
        }
    }
}
