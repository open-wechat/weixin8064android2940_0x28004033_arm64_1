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
import com.tencent.mm.ui.oj;
import nt0.b2;

/* loaded from: classes7.dex */
public class g implements c {

    /* renamed from: a */
    public final /* synthetic */ h f193947a;

    public g(h hVar) {
        this.f193947a = hVar;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        h hVar = this.f193947a;
        f fVar = hVar.F;
        fVar.f193942b = (ImageView) viewInflate.findViewById(R.id.a_4);
        TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
        fVar.f193943c = textView;
        textView.setMaxWidth(is4.a.b(context, 200));
        fVar.f193945e = (TextView) viewInflate.findViewById(R.id.cut);
        fVar.f193944d = (TextView) viewInflate.findViewById(R.id.o_q);
        fVar.f193941a = viewInflate.findViewById(R.id.mjc);
        fVar.f193946f = (CheckBox) viewInflate.findViewById(R.id.mie);
        if (hVar.f193918i) {
            fVar.f193941a.setBackgroundResource(R.drawable.q6);
        }
        viewInflate.setTag(fVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        h hVar = this.f193947a;
        if (hVar.B == null) {
            return false;
        }
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Jb(hVar.f193925p, hVar.B, 1);
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        f fVar = (f) bVar;
        h hVar = (h) dVar;
        String str = hVar.f193896y;
        if (str == null || str.length() <= 0) {
            fVar.f193942b.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(fVar.f193942b, hVar.f193896y, 0.1f);
        }
        e3.a(hVar.f193895x, fVar.f193943c);
        if (b2.P(hVar.f193896y)) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            fVar.f193943c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            fVar.f193943c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        e3.a(hVar.D, fVar.f193945e);
        e3.a(hVar.C, fVar.f193944d);
        if (!this.f193947a.f193914e) {
            fVar.f193946f.setVisibility(8);
            return;
        }
        if (z16) {
            fVar.f193946f.setChecked(true);
            fVar.f193946f.setEnabled(false);
            fVar.f193946f.setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
        } else {
            fVar.f193946f.setChecked(z17);
            fVar.f193946f.setEnabled(true);
        }
        fVar.f193946f.setVisibility(0);
    }
}
