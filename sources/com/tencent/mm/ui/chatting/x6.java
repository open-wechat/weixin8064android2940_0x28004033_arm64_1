package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.rg;
import com.tencent.wcdb.core.Database;

/* loaded from: classes7.dex */
public class x6 extends com.tencent.mm.ui.r9 {

    /* renamed from: o */
    public String f193290o;

    /* renamed from: p */
    public final String f193291p;

    /* renamed from: q */
    public String f193292q;

    /* renamed from: r */
    public final boolean f193293r;

    /* renamed from: s */
    public v6 f193294s;

    public x6(Context context, com.tencent.mm.storage.i8 i8Var, String str, String str2, boolean z16) {
        super(context, i8Var);
        this.f193290o = str;
        this.f193291p = str2;
        this.f193293r = z16;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) obj;
        if (i8Var == null) {
            i8Var = new com.tencent.mm.storage.i8();
        }
        i8Var.convertFrom(cursor);
        return i8Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        w6 w6Var;
        if (view == null) {
            view = View.inflate(this.f196425e, R.layout.cit, null);
            w6Var = new w6(null);
            w6Var.f193265a = (ImageView) view.findViewById(R.id.a_4);
            w6Var.f193266b = (TextView) view.findViewById(R.id.kbq);
            w6Var.f193267c = (TextView) view.findViewById(R.id.otg);
            w6Var.f193268d = (TextView) view.findViewById(R.id.jue);
            view.setTag(w6Var);
        } else {
            w6Var = (w6) view.getTag();
        }
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) getItem(i16);
        if (i8Var != null) {
            if (this.f193293r && i8Var.J0() == 0) {
                String strJ = i8Var.j();
                String strS = nt0.g9.s(strJ);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strS)) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(w6Var.f193265a, strS);
                    TextView textView = w6Var.f193266b;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context = this.f196425e;
                    ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                    String strC = nt0.x1.c(strS);
                    float textSize = w6Var.f193266b.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize));
                }
                w6Var.f193267c.setText(i8Var.getCreateTime() != Database.DictDefaultMatchValue ? qp4.m1.f(this.f196425e, i8Var.getCreateTime(), true) : "");
                String strU = nt0.g9.u(strJ);
                TextView textView2 = w6Var.f193268d;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = this.f196425e;
                float textSize2 = w6Var.f193268d.getTextSize();
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strU, textSize2));
            } else {
                ImageView imageView = w6Var.f193265a;
                int iJ0 = i8Var.J0();
                String str = this.f193291p;
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, iJ0 == 1 ? str : this.f193290o);
                TextView textView3 = w6Var.f193266b;
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                Context context3 = this.f196425e;
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                if (i8Var.J0() != 1) {
                    str = this.f193290o;
                }
                ((o53.a) u0Var).getClass();
                String strC2 = nt0.x1.c(str);
                float textSize3 = w6Var.f193266b.getTextSize();
                ((w90.e) xVar3).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, strC2, textSize3));
                w6Var.f193267c.setText(i8Var.getCreateTime() != Database.DictDefaultMatchValue ? qp4.m1.f(this.f196425e, i8Var.getCreateTime(), true) : "");
                TextView textView4 = w6Var.f193268d;
                x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                Context context4 = this.f196425e;
                String strJ2 = i8Var.j();
                float textSize4 = w6Var.f193268d.getTextSize();
                ((w90.e) xVar4).getClass();
                textView4.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context4, strJ2, textSize4));
            }
        }
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s53.e0 e0VarV = nt0.n8.b().v();
        String str = this.f193290o;
        com.tencent.mm.storage.k8 k8Var = (com.tencent.mm.storage.k8) e0VarV;
        s(k8Var.f183579r.a(("SELECT * FROM " + k8Var.ya(str) + " WHERE" + k8Var.Ba(str) + "AND content LIKE '%" + this.f193292q + "%' AND type = 1") + " ORDER BY createTime DESC", null, 0));
        if (this.f193294s != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f193292q)) {
            ((rg) this.f193294s).a(getCount());
        }
        notifyDataSetChanged();
    }
}
