package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class h1 extends a0 {
    public static final String D = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/wacomplain?action=show&appid=%s&msgid=%s&from=%d#wechat_redirect";
    public boolean A;
    public final int[] B = new int[2];
    public com.tencent.mm.ui.widget.dialog.r3 C;

    /* renamed from: s */
    public final int f191174s;

    /* renamed from: t */
    public nx4.c f191175t;

    /* renamed from: u */
    public com.tencent.mm.ui.widget.dialog.r3 f191176u;

    /* renamed from: v */
    public final View.OnClickListener f191177v;

    /* renamed from: w */
    public final View.OnClickListener f191178w;

    /* renamed from: x */
    public final View.OnTouchListener f191179x;

    /* renamed from: y */
    public final wu0.g f191180y;

    /* renamed from: z */
    public final com.tencent.mm.plugin.appbrand.service.k4 f191181z;

    public h1() {
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417294o = R.drawable.bgo;
        this.f191180y = fVar.a();
        this.f191174s = rg0.j1.b().h();
        this.f191181z = (com.tencent.mm.plugin.appbrand.service.k4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.k4.class);
        this.f191177v = new g1(this, null);
        this.f191178w = new v0(this);
        this.f191179x = new w0(this);
    }

    public static int Z(h1 h1Var, int i16) {
        return Math.max(0, ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) h1Var.f191175t.f315255c.a(hx4.w.class))).getCount() - i16);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View viewInflate = layoutInflater.inflate(R.layout.tm, (ViewGroup) null);
        st stVar = new st();
        stVar.a(viewInflate);
        viewInflate.setTag(stVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 100) {
            return false;
        }
        vn0.a aVarA = vn0.a.a(i8Var.j());
        sn0.g0.g7(i8Var.V0(), i8Var.getMsgId());
        String str = aVarA.f384985e;
        String str2 = str == null ? "" : str;
        String str3 = aVarA.f384989i;
        String str4 = str3 == null ? "" : str3;
        String str5 = aVarA.f384983c;
        a0(9, str2, str5 == null ? "" : str5, str4, null, 0);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return false;
        }
        g4Var.c(gtVar.c(), 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public final void a0(int i16, String str, String str2, String str3, String str4, int i17) {
        com.tencent.mm.plugin.appbrand.service.k4 k4Var = this.f191181z;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19724, 1, Integer.valueOf(i16), 0, Integer.valueOf(i17), 0, null, 0, 0, 0, str, str3, str4, str2, 0, null, null, 0, null, null, k4Var != null ? ((com.tencent.mm.plugin.appbrand.app.x) k4Var).f70980d : null);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String str2;
        String str3;
        this.f191175t = cVar;
        st stVar = (st) g0Var;
        vn0.a aVarA = vn0.a.a(i8Var.j());
        if (i8Var.J0() == 2) {
            stVar.f192433b.setVisibility(0);
            stVar.timeTV.setVisibility(8);
        } else {
            stVar.f192433b.setVisibility(8);
        }
        com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f191175t.f315255c.a(hx4.w.class))).getItem(0);
        if (item != null && item.J0() == 2) {
            ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f191175t.f315255c.a(hx4.w.class))).D0(1);
        }
        int iJ0 = i8Var.J0();
        View.OnClickListener onClickListener = this.f191178w;
        if (iJ0 == 2) {
            stVar.f192434c.setVisibility(8);
        } else {
            stVar.f192434c.setVisibility(0);
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(aVarA.f384984d);
            if (b5VarDa == null || com.tencent.mm.sdk.platformtools.x8.K0(b5VarDa.field_brandIconURL) || com.tencent.mm.sdk.platformtools.x8.K0(b5VarDa.field_nickname)) {
                String str4 = aVarA.f384988h;
                str2 = str4 == null ? "" : str4;
                str3 = aVarA.f384982b;
                if (str3 == null) {
                    str3 = "";
                }
            } else {
                str2 = b5VarDa.field_brandIconURL;
                str3 = b5VarDa.field_nickname;
            }
            String str5 = aVarA.f384984d;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str5 == null) {
                str5 = "";
            }
            stVar.f192435d.setTag(null);
            TextView textView = stVar.f192436e;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG = this.f191175t.g();
            float textSize = stVar.f192436e.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, str3, textSize));
            stVar.f192436e.setTag(aVarA);
            vu0.a.b().h(str2, stVar.f192435d, this.f191180y);
            stVar.f192435d.setTag(new gt(i8Var, (String) null));
            stVar.f192435d.setTag(R.id.bhl, stVar);
            stVar.f192435d.setOnClickListener(onClickListener);
            stVar.f192435d.setOnLongClickListener(null);
            ImageView imageView = stVar.f192435d;
            StringBuilder sb6 = new StringBuilder();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            sb6.append(nt0.x1.c(str5));
            sb6.append(this.f191175t.g().getString(R.string.a6x));
            imageView.setContentDescription(sb6.toString());
            com.tencent.mm.plugin.appbrand.service.k4 k4Var = (com.tencent.mm.plugin.appbrand.service.k4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.k4.class);
            String str6 = aVarA.f384985e + "#NotifyMessageStatus";
            ((com.tencent.mm.plugin.appbrand.app.x) k4Var).getClass();
            if (Boolean.valueOf(com.tencent.mm.plugin.appbrand.app.h9.ya().G0(str6, "true")).booleanValue()) {
                stVar.f192437f.setVisibility(8);
                this.A = false;
            } else {
                stVar.f192437f.setVisibility(0);
                this.A = true;
            }
            stVar.f192438g.setTag(i8Var);
            stVar.f192438g.setTag(R.id.bhl, stVar);
            stVar.f192438g.setOnClickListener(this.f191177v);
        }
        if (i8Var.J0() != 2) {
            TextView textView2 = stVar.f192439h;
            String str7 = aVarA.f384981a;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            textView2.setText(str7 != null ? str7 : "");
            stVar.f192434c.setOnClickListener(onClickListener);
            stVar.f192434c.setTag(new gt(i8Var, (String) null));
            stVar.f192434c.setLongClickable(true);
            stVar.f192434c.setTag(R.id.ohu, this.B);
            stVar.f192434c.setTag(R.id.bhl, stVar);
            stVar.f192434c.setOnLongClickListener(q(this.f191175t));
            stVar.f192434c.setOnTouchListener(this.f191179x);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void l(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        if (str == null || g0Var.userTV == null) {
            return;
        }
        CharSequence charSequenceO0 = ((com.tencent.mm.ui.chatting.component.g2) ((hx4.n) cVar.f315255c.a(hx4.n.class))).o0(str);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = cVar.g();
        float textSize = g0Var.userTV.getTextSize();
        ((w90.e) xVar).getClass();
        T(g0Var, com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, charSequenceO0, textSize));
    }
}
