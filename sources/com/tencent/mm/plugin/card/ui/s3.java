package com.tencent.mm.plugin.card.ui;

import android.content.res.Resources;
import android.database.Cursor;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import wq4.rr;
import wq4.xq;

/* loaded from: classes13.dex */
public class s3 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public int f89780o;

    /* renamed from: p, reason: collision with root package name */
    public int f89781p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89782q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(CardNewMsgUI cardNewMsgUI) {
        super(cardNewMsgUI, new gm1.k());
        this.f89782q = cardNewMsgUI;
        this.f89780o = 10;
        this.f89781p = 10;
        r(true);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        gm1.k kVar = (gm1.k) obj;
        if (kVar == null) {
            kVar = new gm1.k();
        }
        kVar.convertFrom(cursor);
        return kVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        t3 t3Var;
        View viewInflate;
        Map mapC;
        Map mapC2;
        gm1.k kVar = (gm1.k) getItem(i16);
        CardNewMsgUI cardNewMsgUI = this.f89782q;
        if (view == null) {
            viewInflate = View.inflate(cardNewMsgUI.getContext(), R.layout.f44444qp, null);
            t3Var = new t3(cardNewMsgUI, null);
            t3Var.f89786a = (ImageView) viewInflate.findViewById(R.id.iph);
            t3Var.f89787b = viewInflate.findViewById(R.id.bcn);
            t3Var.f89788c = (ImageView) viewInflate.findViewById(R.id.bcm);
            t3Var.f89789d = (TextView) viewInflate.findViewById(R.id.odf);
            t3Var.f89790e = (TextView) viewInflate.findViewById(R.id.o7z);
            t3Var.f89791f = (TextView) viewInflate.findViewById(R.id.cuz);
            t3Var.f89792g = (TextView) viewInflate.findViewById(R.id.dlk);
            t3Var.f89793h = (TextView) viewInflate.findViewById(R.id.nfg);
            t3Var.f89794i = viewInflate.findViewById(R.id.kjs);
            t3Var.f89795j = (TextView) viewInflate.findViewById(R.id.kjt);
            t3Var.f89796k = (LinearLayout) viewInflate.findViewById(R.id.f39078br);
            t3Var.f89797l = (LinearLayout) viewInflate.findViewById(R.id.f39079bs);
            viewInflate.setTag(t3Var);
        } else {
            t3Var = (t3) view.getTag();
            viewInflate = view;
        }
        t3Var.f89789d.setText(kVar.field_title);
        t3Var.f89790e.setText(qp4.m1.f(cardNewMsgUI, kVar.field_time * 1000, true));
        t3Var.f89791f.setText(kVar.field_description);
        int dimensionPixelSize = cardNewMsgUI.getResources().getDimensionPixelSize(R.dimen.f37009r1);
        if (TextUtils.isEmpty(kVar.field_logo_color)) {
            View view2 = t3Var.f89787b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f89786a.setVisibility(0);
            t3Var.f89786a.setImageResource(R.drawable.cbt);
            um1.g0.b(t3Var.f89786a, kVar.field_logo_url, dimensionPixelSize, R.drawable.cbt, true);
        } else {
            View view3 = t3Var.f89787b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f89786a.setVisibility(8);
            if (TextUtils.isEmpty(kVar.field_logo_url)) {
                um1.g0.d(cardNewMsgUI, t3Var.f89788c, R.drawable.bz6, um1.a0.d(kVar.field_logo_color));
            } else {
                um1.g0.c(this.f89782q, t3Var.f89788c, kVar.field_logo_url, dimensionPixelSize, R.drawable.bz6, false, um1.a0.d(kVar.field_logo_color));
            }
        }
        xq xqVarY0 = kVar.y0();
        if (xqVarY0 == null || TextUtils.isEmpty(xqVarY0.f414546e)) {
            t3Var.f89792g.setVisibility(8);
        } else {
            t3Var.f89792g.setText(xqVarY0.f414546e);
            t3Var.f89792g.setTag(kVar);
            t3Var.f89792g.setVisibility(0);
            t3Var.f89792g.setOnClickListener(cardNewMsgUI.f89523n);
        }
        rr rrVarD0 = kVar.D0();
        if (rrVarD0 == null || TextUtils.isEmpty(rrVarD0.f409230e)) {
            View view4 = t3Var.f89794i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f89793h.setVisibility(8);
        } else {
            t3Var.f89795j.setText(rrVarD0.f409230e);
            View view5 = t3Var.f89794i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f89794i.setOnClickListener(cardNewMsgUI.f89523n);
            t3Var.f89794i.setTag(kVar);
            t3Var.f89793h.setVisibility(0);
        }
        if (kVar.f254452x1 == null) {
            kVar.f254452x1 = new ArrayList();
            if (!x8.K0(kVar.field_accept_buttons) && (mapC2 = da.c(kVar.field_accept_buttons, "accept_buttons_list", null)) != null) {
                int i17 = 0;
                while (i17 < 100) {
                    StringBuilder sb6 = new StringBuilder(".accept_buttons_list.accept_buttons");
                    sb6.append(i17 > 0 ? Integer.valueOf(i17) : "");
                    String string = sb6.toString();
                    String str = (String) mapC2.get(string + ".card_id");
                    String str2 = (String) mapC2.get(string + ".title");
                    if (x8.K0(str) && x8.K0(str2)) {
                        break;
                    }
                    int iO = x8.O((String) mapC2.get(string + ".end_time"), 0);
                    CardNewMsgUI cardNewMsgUI2 = cardNewMsgUI;
                    if (iO == 0 || iO > x8.i1()) {
                        gm1.h hVar = new gm1.h(kVar);
                        hVar.f254418a = (String) mapC2.get(string + ".title");
                        hVar.f254419b = (String) mapC2.get(string + ".sub_title");
                        hVar.f254421d = (String) mapC2.get(string + ".card_ext");
                        hVar.f254420c = (String) mapC2.get(string + ".card_id");
                        hVar.f254422e = x8.O((String) mapC2.get(string + ".action_type"), 0);
                        ((ArrayList) kVar.f254452x1).add(hVar);
                    }
                    i17++;
                    cardNewMsgUI = cardNewMsgUI2;
                }
            }
        }
        CardNewMsgUI cardNewMsgUI3 = cardNewMsgUI;
        if (kVar.f254453y1 == null) {
            kVar.f254453y1 = new ArrayList();
            if (!x8.K0(kVar.field_jump_buttons) && (mapC = da.c(kVar.field_jump_buttons, "jump_buttons_list", null)) != null) {
                int i18 = 0;
                while (i18 < 100) {
                    StringBuilder sb7 = new StringBuilder(".jump_buttons_list.jump_buttons");
                    sb7.append(i18 > 0 ? Integer.valueOf(i18) : "");
                    String string2 = sb7.toString();
                    if (x8.K0((String) mapC.get(string2 + ".title"))) {
                        break;
                    }
                    gm1.i iVar = new gm1.i(kVar);
                    iVar.f254426a = (String) mapC.get(string2 + ".title");
                    iVar.f254427b = (String) mapC.get(string2 + ".description");
                    iVar.f254428c = (String) mapC.get(string2 + ".button_wording");
                    iVar.f254429d = (String) mapC.get(string2 + ".jump_url");
                    ((ArrayList) kVar.f254453y1).add(iVar);
                    i18++;
                }
            }
        }
        List list = kVar.f254452x1;
        List list2 = kVar.f254453y1;
        t3Var.f89796k.removeAllViews();
        if ((list == null || ((ArrayList) list).size() == 0) && (list2 == null || ((ArrayList) list2).size() == 0)) {
            t3Var.f89797l.setVisibility(8);
        } else {
            boolean zL0 = x8.L0(list);
            int i19 = R.id.b78;
            if (!zL0) {
                int i26 = 0;
                while (true) {
                    ArrayList arrayList5 = (ArrayList) list;
                    if (i26 >= arrayList5.size()) {
                        break;
                    }
                    gm1.h hVar2 = (gm1.h) arrayList5.get(i26);
                    View viewInflate2 = View.inflate(cardNewMsgUI3.getContext(), R.layout.f44371oo, null);
                    if (i26 == 0) {
                        View viewFindViewById = viewInflate2.findViewById(i19);
                        ArrayList arrayList6 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList6.add(8);
                        Collections.reverse(arrayList6);
                        ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "renderAcceptButtonsLayout", "(Ljava/util/List;Ljava/util/List;Lcom/tencent/mm/plugin/card/ui/CardNewMsgUI$ViewHolder;Lcom/tencent/mm/plugin/card/model/CardMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "renderAcceptButtonsLayout", "(Ljava/util/List;Ljava/util/List;Lcom/tencent/mm/plugin/card/ui/CardNewMsgUI$ViewHolder;Lcom/tencent/mm/plugin/card/model/CardMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ((TextView) viewInflate2.findViewById(R.id.b7_)).setText(hVar2.f254418a);
                    ((TextView) viewInflate2.findViewById(R.id.b79)).setText(hVar2.f254419b);
                    Button button = (Button) viewInflate2.findViewById(R.id.b77);
                    button.setOnClickListener(new q3(this, hVar2, kVar));
                    int i27 = hVar2.f254422e;
                    if (i27 == 0) {
                        button.setText(R.string.f46767ar4);
                    } else if (i27 == 1) {
                        button.setText(R.string.ar5);
                    }
                    t3Var.f89796k.addView(viewInflate2);
                    i26++;
                    i19 = R.id.b78;
                }
            }
            if (!x8.L0(list2)) {
                int i28 = 0;
                while (true) {
                    ArrayList arrayList7 = (ArrayList) list2;
                    if (i28 >= arrayList7.size()) {
                        break;
                    }
                    gm1.i iVar2 = (gm1.i) arrayList7.get(i28);
                    View viewInflate3 = View.inflate(cardNewMsgUI3.getContext(), R.layout.f44371oo, null);
                    if (i28 == 0 && x8.L0(list)) {
                        View viewFindViewById2 = viewInflate3.findViewById(R.id.b78);
                        ArrayList arrayList8 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList8.add(8);
                        Collections.reverse(arrayList8);
                        ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "renderAcceptButtonsLayout", "(Ljava/util/List;Ljava/util/List;Lcom/tencent/mm/plugin/card/ui/CardNewMsgUI$ViewHolder;Lcom/tencent/mm/plugin/card/model/CardMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper", "renderAcceptButtonsLayout", "(Ljava/util/List;Ljava/util/List;Lcom/tencent/mm/plugin/card/ui/CardNewMsgUI$ViewHolder;Lcom/tencent/mm/plugin/card/model/CardMsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ((TextView) viewInflate3.findViewById(R.id.b7_)).setText(iVar2.f254426a);
                    ((TextView) viewInflate3.findViewById(R.id.b79)).setText(iVar2.f254427b);
                    Button button2 = (Button) viewInflate3.findViewById(R.id.b77);
                    button2.setOnClickListener(new r3(this, iVar2));
                    button2.setText(iVar2.f254428c);
                    t3Var.f89796k.addView(viewInflate3);
                    i28++;
                }
            }
            t3Var.f89797l.setVisibility(0);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        if (gm1.t0.Ba().x0() > 0) {
            s(gm1.t0.Ba().f254462d.j("select * from CardMsgInfo where read_state = ?  order by time desc", new String[]{"1"}));
        } else {
            this.f89781p = gm1.t0.Ba().getCount();
            gm1.l lVarBa = gm1.t0.Ba();
            int i16 = this.f89780o;
            lVarBa.getClass();
            s(lVarBa.f254462d.j("select * from CardMsgInfo order by time desc LIMIT " + i16, null));
        }
        notifyDataSetChanged();
    }

    public int t() {
        int i16 = this.f89780o;
        int i17 = this.f89781p;
        if (i16 >= i17) {
            CardNewMsgUI cardNewMsgUI = this.f89782q;
            if (cardNewMsgUI.f89521i.getParent() != null) {
                cardNewMsgUI.f89517e.removeFooterView(cardNewMsgUI.f89521i);
            }
            return 0;
        }
        int i18 = i16 + 10;
        this.f89780o = i18;
        if (i18 <= i17) {
            return 10;
        }
        this.f89780o = i17;
        return i17 % 10;
    }
}
