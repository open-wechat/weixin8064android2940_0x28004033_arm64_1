package ck1;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactPlainListUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.r9;
import wq4.im;

/* loaded from: classes7.dex */
public class f1 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public rw4.e f24466o;

    /* renamed from: p, reason: collision with root package name */
    public rw4.g f24467p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactPlainListUI f24468q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI, Context context) {
        super(context, new im());
        this.f24468q = enterpriseBizContactPlainListUI;
        this.f24466o = null;
        this.f24467p = new rw4.g(15, new b1(this));
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        im imVar = (im) obj;
        if (imVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseBizListAdapter", "item == null", null);
            imVar = new im();
        }
        if (cursor != null) {
            d3 d3Var = new d3();
            d3Var.convertFrom(cursor);
            vj.o oVar = new vj.o();
            oVar.convertFrom(cursor);
            imVar.f401714d = d3Var.h1();
            imVar.f401715e = d3Var;
            imVar.f401716f = oVar;
        }
        return imVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        e1 e1Var;
        if (this.f24466o == null) {
            this.f24466o = new d1(this);
        }
        rw4.g gVar = this.f24467p;
        if (gVar != null) {
            gVar.b(i16, this.f24466o);
        }
        if (view == null) {
            e1Var = new e1(this);
            viewInflate = View.inflate(this.f196425e, R.layout.f44838a91, null);
            e1Var.f24458a = (ImageView) viewInflate.findViewById(R.id.k5l);
            e1Var.f24459b = (TextView) viewInflate.findViewById(R.id.k5r);
            viewInflate.setTag(e1Var);
        } else {
            viewInflate = view;
            e1Var = (e1) view.getTag();
        }
        im imVar = (im) getItem(i16);
        if (imVar == null) {
            e1Var.a();
            return viewInflate;
        }
        e1Var.a();
        int paddingBottom = viewInflate.getPaddingBottom();
        int paddingTop = viewInflate.getPaddingTop();
        int paddingRight = viewInflate.getPaddingRight();
        int paddingLeft = viewInflate.getPaddingLeft();
        viewInflate.setBackgroundDrawable(is4.a.i(this.f196425e, R.drawable.f38111q2));
        viewInflate.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        String strK2 = imVar.f401715e.k2();
        boolean z16 = x8.f182599a;
        if (strK2 == null) {
            strK2 = "";
        }
        TextView textView = e1Var.f24459b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f196425e;
        float textSize = e1Var.f24459b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strK2, textSize));
        e1Var.f24459b.setVisibility(0);
        e1Var.f24458a.setVisibility(0);
        if (x8.K0(imVar.f401715e.h1())) {
            e1Var.f24458a.setImageDrawable(null);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(e1Var.f24458a, imVar.f401715e.h1());
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseBizListAdapter", "onNotifyChange", null);
        x3.h(new c1(this));
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        Cursor cursorG1 = null;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseBizListAdapter", "accHasReady", null);
            return;
        }
        c();
        EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI = this.f24468q;
        int i16 = enterpriseBizContactPlainListUI.f88588g;
        if (i16 == 1) {
            cursorG1 = x2.Ka().G1(enterpriseBizContactPlainListUI.f88589h, 25);
        } else if (i16 == 2) {
            bu0.x xVarKa = x2.Ka();
            String str = enterpriseBizContactPlainListUI.f88589h;
            StringBuilder sb6 = new StringBuilder();
            xVarKa.o2(sb6);
            xVarKa.e1(sb6);
            xVarKa.S0(sb6, str);
            xVarKa.R0(sb6, false);
            xVarKa.G0(sb6, false);
            sb6.append(" order by ");
            sb6.append("rcontact.type & 2048 desc, rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseDisableChild sql %s", string);
            cursorG1 = rg0.j1.u().f345459f.a(string, null, 0);
        } else if (i16 == 3) {
            cursorG1 = x2.Ka().G1(enterpriseBizContactPlainListUI.f88589h, 128);
        } else if (i16 != 4) {
            cursorG1 = x2.Ka().K1(enterpriseBizContactPlainListUI.f88589h, true);
        } else {
            vj.o oVarB = bu0.z.b(enterpriseBizContactPlainListUI.f88589h);
            if (oVarB != null && oVarB.field_enterpriseFather != null) {
                cursorG1 = x2.Ka().r1(oVarB.field_enterpriseFather);
            }
        }
        s(cursorG1);
    }
}
