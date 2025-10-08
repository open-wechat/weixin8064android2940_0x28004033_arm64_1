package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;

/* loaded from: classes7.dex */
public class o implements c {

    /* renamed from: a */
    public final /* synthetic */ p f193986a;

    public o(p pVar) {
        this.f193986a = pVar;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        p pVar = this.f193986a;
        n nVar = pVar.F;
        nVar.f193974b = (ImageView) viewInflate.findViewById(R.id.a_4);
        TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
        nVar.f193975c = textView;
        textView.setMaxWidth(is4.a.b(context, 200));
        nVar.f193977e = (TextView) viewInflate.findViewById(R.id.cut);
        nVar.f193976d = (TextView) viewInflate.findViewById(R.id.o_q);
        nVar.f193973a = viewInflate.findViewById(R.id.mjc);
        nVar.f193978f = (CheckBox) viewInflate.findViewById(R.id.mie);
        nVar.f193979g = viewInflate.findViewById(R.id.m38);
        if (pVar.f193918i) {
            nVar.f193973a.setBackgroundResource(R.drawable.q6);
        }
        viewInflate.setTag(nVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        p pVar = this.f193986a;
        if (pVar.B == null) {
            return false;
        }
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Jb(pVar.f193925p, pVar.B, 1);
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        n nVar = (n) bVar;
        p pVar = (p) dVar;
        String str = pVar.f193896y;
        if (str == null || str.length() <= 0) {
            nVar.f193974b.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(nVar.f193974b, pVar.f193896y, 0.1f);
        }
        e3.a(pVar.f193895x, nVar.f193975c);
        if (b2.P(pVar.f193896y)) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            nVar.f193975c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            nVar.f193975c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        e3.a(pVar.D, nVar.f193977e);
        e3.a(pVar.C, nVar.f193976d);
        nVar.f193978f.setVisibility(4);
        View view = nVar.f193979g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/item/ChatroomMemberDetailDataItem$ChatroomViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/item/ChatroomMemberDetailDataItem$ChatroomViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem$BaseContactViewHolder;Lcom/tencent/mm/ui/contact/item/BaseContactDataItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
