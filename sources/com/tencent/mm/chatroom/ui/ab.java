package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.EllipsizeTextView;
import com.tencent.mm.ui.base.MaskLayout;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class ab extends BaseAdapter {

    /* renamed from: e */
    public final com.tencent.mm.storage.e2 f61098e;

    /* renamed from: f */
    public final Context f61099f;

    /* renamed from: g */
    public final String f61100g;

    /* renamed from: o */
    public final /* synthetic */ SelectMemberUI f61105o;

    /* renamed from: d */
    public final String f61097d = new String(Character.toChars(91));

    /* renamed from: h */
    public List f61101h = new ArrayList(0);

    /* renamed from: i */
    public List f61102i = new ArrayList();

    /* renamed from: m */
    public volatile boolean f61103m = false;

    /* renamed from: n */
    public final HashMap f61104n = new HashMap();

    public ab(SelectMemberUI selectMemberUI, Context context, com.tencent.mm.storage.e2 e2Var, String str, String str2) {
        this.f61105o = selectMemberUI;
        this.f61100g = null;
        this.f61098e = e2Var;
        this.f61100g = str2;
        this.f61099f = context;
    }

    public final String a(com.tencent.mm.storage.d3 d3Var) {
        String strI0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0())) {
            String strH1 = d3Var.h1();
            this.f61105o.getClass();
            com.tencent.mm.storage.e2 e2Var = this.f61098e;
            strI0 = e2Var == null ? null : e2Var.I0(strH1);
        } else {
            strI0 = d3Var.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3Var.k2();
        }
        if (d3Var.u2()) {
            return strI0;
        }
        com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
        return (v9VarG0 == null || com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_conRemark)) ? strI0 : v9VarG0.field_conRemark;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public ra getItem(int i16) {
        if (this.f61102i.size() > i16) {
            return (ra) this.f61102i.get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f61102i == null || this.f61103m) {
            return 0;
        }
        return this.f61102i.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        bb bbVar;
        View viewInflate;
        Context context = this.f61099f;
        SelectMemberUI selectMemberUI = this.f61105o;
        if (view == null) {
            viewInflate = View.inflate(context, R.layout.cjw, null);
            bbVar = new bb();
            bbVar.f61129g = (LinearLayout) viewInflate.findViewById(R.id.hh0);
            bbVar.f61124b = (MaskLayout) viewInflate.findViewById(R.id.mjo);
            bbVar.f61125c = (EllipsizeTextView) viewInflate.findViewById(R.id.mjq);
            bbVar.f61125c = (TextView) viewInflate.findViewById(R.id.mjq);
            bbVar.f61127e = (ImageButton) viewInflate.findViewById(R.id.b16);
            bbVar.f61128f = (LinearLayout) viewInflate.findViewById(R.id.b17);
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            bbVar.f61125c.setMaxWidth((windowManager.getDefaultDisplay().getWidth() * 2) / 3);
            TextView textView = (TextView) viewInflate.findViewById(R.id.mjp);
            bbVar.f61126d = textView;
            textView.setMaxWidth((windowManager.getDefaultDisplay().getWidth() * 2) / 3);
            bbVar.f61130h = (WeImageView) viewInflate.findViewById(R.id.si2);
            viewInflate.setTag(bbVar);
            ra item = getItem(i16);
            if (item != null) {
                if (selectMemberUI.f61041r.contains(item.f61503a.h1())) {
                    bbVar.f61127e.setImageResource(R.drawable.oo);
                    bbVar.f61129g.setTag(R.id.cec, Boolean.FALSE);
                } else {
                    bbVar.f61127e.setImageResource(R.raw.checkbox_selected);
                    bbVar.f61129g.setTag(R.id.cec, Boolean.TRUE);
                }
            }
            selectMemberUI.getClass();
            if (selectMemberUI instanceof SelectDelMemberUI) {
                bbVar.f61130h.setVisibility(0);
                bbVar.f61130h.setClickable(true);
            } else {
                bbVar.f61130h.setVisibility(8);
                bbVar.f61130h.setClickable(false);
            }
            bbVar.f61127e.setOnClickListener(new va(this, bbVar));
            bbVar.f61128f.setOnClickListener(new wa(this, viewInflate, bbVar));
            bbVar.f61130h.setOnClickListener(new xa(this));
            viewInflate.setOnClickListener(new ya(this));
        } else {
            bbVar = (bb) view.getTag();
            viewInflate = view;
        }
        ra item2 = getItem(i16);
        bbVar.f61128f.setTag(Integer.valueOf(i16));
        bbVar.f61130h.setTag(Integer.valueOf(i16));
        if (item2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectMemberAdapter", "null == item! position:%s, count:%s", Integer.valueOf(i16), Integer.valueOf(getCount()));
            return viewInflate;
        }
        com.tencent.mm.storage.d3 d3Var = item2.f61503a;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) bbVar.f61124b.getContentView(), d3Var.h1());
        if (d3Var.l1() == 0 || nt0.x7.b() == null) {
            bbVar.f61124b.setMaskDrawable(null);
        } else {
            String strB = ((o24.d) nt0.x7.b()).b(d3Var.l1(), false);
            if (strB != null) {
                ((xt.y) ((yt.b3) bv4.n0.c(yt.b3.class))).getClass();
                bbVar.f61124b.b(bu0.j1.b(strB, 1.5f), tw4.s8.SUBSCRIPT_DRAWABLE_DIRECTION_BOTTOM_RIGHT);
            } else {
                bbVar.f61124b.setMaskDrawable(null);
            }
        }
        String strA = a(d3Var);
        viewInflate.setTag(R.id.tz5, strA);
        String str = d3Var.u2() ? d3Var.f248410r1 : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            bbVar.f61126d.setVisibility(8);
            bbVar.f61126d.setText("");
        } else {
            bbVar.f61126d.setVisibility(0);
            TextView textView2 = bbVar.f61126d;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = bbVar.f61126d.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        }
        if (com.tencent.mm.storage.d3.d4(d3Var.h1())) {
            ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ra(this.f61099f, bbVar.f61125c, strA, d3Var.V0(), d3Var.O0(), (int) bbVar.f61125c.getTextSize());
        } else {
            TextView textView3 = bbVar.f61125c;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            float textSize2 = bbVar.f61125c.getTextSize();
            ((w90.e) xVar2).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strA, textSize2));
        }
        if (selectMemberUI.O6()) {
            bbVar.f61127e.setVisibility(0);
            bbVar.f61128f.setVisibility(0);
            if (selectMemberUI.M6().contains(d3Var.h1())) {
                bbVar.f61128f.setEnabled(false);
                bbVar.f61127e.setEnabled(false);
                bbVar.f61127e.setImageResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else {
                bbVar.f61128f.setEnabled(true);
                bbVar.f61127e.setEnabled(true);
                if (selectMemberUI.f61041r.contains(item2.f61503a.h1())) {
                    bbVar.f61127e.setImageResource(R.raw.checkbox_selected);
                    bbVar.f61129g.setTag(R.id.cec, Boolean.TRUE);
                } else {
                    bbVar.f61127e.setImageResource(R.drawable.oo);
                    bbVar.f61129g.setTag(R.id.cec, Boolean.FALSE);
                }
            }
        } else {
            bbVar.f61127e.setVisibility(8);
            bbVar.f61128f.setVisibility(8);
        }
        bbVar.f61123a = item2;
        bbVar.f61131i = i16;
        return viewInflate;
    }
}
