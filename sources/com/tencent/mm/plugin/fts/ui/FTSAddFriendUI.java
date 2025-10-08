package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.widget.FTSLocalPageRelevantView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import vj.s6;
import wq4.uj5;

@tw4.a(3)
/* loaded from: classes9.dex */
public class FTSAddFriendUI extends FTSBaseUI {
    public static final /* synthetic */ int Y = 0;
    public TextView A;
    public TextView B;
    public View C;
    public View D;
    public ImageView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f129554J;
    public FTSLocalPageRelevantView L;
    public j N;
    public long P;
    public uj5 Q;
    public int R;
    public int S;
    public String T;
    public Dialog V;
    public long X;

    /* renamed from: p, reason: collision with root package name */
    public View f129555p;

    /* renamed from: q, reason: collision with root package name */
    public View f129556q;

    /* renamed from: r, reason: collision with root package name */
    public View f129557r;

    /* renamed from: s, reason: collision with root package name */
    public View f129558s;

    /* renamed from: t, reason: collision with root package name */
    public View f129559t;

    /* renamed from: u, reason: collision with root package name */
    public View f129560u;

    /* renamed from: v, reason: collision with root package name */
    public View f129561v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f129562w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f129563x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f129564y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f129565z;
    public int K = 1;
    public String M = "";
    public final com.tencent.mm.modelbase.u0 U = new p(this);
    public int W = -1;

    public static void W6(final FTSAddFriendUI fTSAddFriendUI, int i16) {
        if (fTSAddFriendUI.R == 0 || fTSAddFriendUI.S == 0) {
            return;
        }
        x3.h(new s(fTSAddFriendUI));
        if ((i16 > 0) && "yuanbao".equals(fTSAddFriendUI.f129597n) && com.tencent.mm.storage.d3.G3(yy0.j1.g(fTSAddFriendUI.Q.f411670d))) {
            uj5 uj5Var = fTSAddFriendUI.Q;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSAddFriendUI", "[+] setYuanBaoGuardianPage: user search yuanbao account, show guardian page first.", null);
            fTSAddFriendUI.Y6();
            View view = fTSAddFriendUI.f129558s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = fTSAddFriendUI.f129556q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = fTSAddFriendUI.C;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setYuanBaoGuardianPage", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            final String strG = yy0.j1.g(uj5Var.f411670d);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("search_yuanbao_ai_suc", v55.z.a(new HashMap(16), new f4.d("chat_name", strG)), 34004);
            fTSAddFriendUI.D.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.fts.ui.FTSAddFriendUI$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    String str = strG;
                    int i17 = FTSAddFriendUI.Y;
                    FTSAddFriendUI fTSAddFriendUI2 = this.f129566d;
                    fTSAddFriendUI2.getClass();
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(str);
                    arrayList4.add(view4);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fTSAddFriendUI2, array);
                    if (!x8.K0(fTSAddFriendUI2.f129597n)) {
                        fTSAddFriendUI2.f129554J = true;
                        mh4.e3.c(fTSAddFriendUI2.f129597n, fTSAddFriendUI2.K, 1, 16);
                    }
                    ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).Ca(fTSAddFriendUI2, 16, str, false, null, null);
                    ie0.a.h(fTSAddFriendUI2, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            String strG2 = yy0.j1.g(uj5Var.f411671e);
            String str = uj5Var.f411678o;
            fTSAddFriendUI.F.setText(strG2);
            if (TextUtils.isEmpty(str)) {
                fTSAddFriendUI.G.setVisibility(8);
                fTSAddFriendUI.G.setText("");
            } else {
                fTSAddFriendUI.G.setVisibility(0);
                fTSAddFriendUI.G.setText(str);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(fTSAddFriendUI.E, strG);
            fTSAddFriendUI.H.setVisibility(0);
            fTSAddFriendUI.H.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.fts.ui.FTSAddFriendUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i17 = FTSAddFriendUI.Y;
                    FTSAddFriendUI fTSAddFriendUI2 = this.f129568d;
                    fTSAddFriendUI2.getClass();
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(view4);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fTSAddFriendUI2, array);
                    fTSAddFriendUI2.X6(fTSAddFriendUI2.f129597n, 0);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbao_search_wx_account", "view_clk", Collections.emptyMap(), 34004);
                    ie0.a.h(fTSAddFriendUI2, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            return;
        }
        int i17 = fTSAddFriendUI.R;
        if (i17 > 0 && fTSAddFriendUI.S < 0) {
            fTSAddFriendUI.f129554J = true;
            fTSAddFriendUI.a7();
            return;
        }
        if (i17 > 0) {
            uj5 uj5Var2 = fTSAddFriendUI.Q;
            fTSAddFriendUI.Z6();
            if ("yuanbao".equals(fTSAddFriendUI.T)) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("search_yuanbao_real_suc", Collections.emptyMap(), 34004);
            }
            String strG3 = yy0.j1.g(uj5Var2.f411670d);
            String strG4 = yy0.j1.g(uj5Var2.f411671e);
            String str2 = uj5Var2.f411678o;
            fTSAddFriendUI.f129591e.setVisibility(8);
            View view4 = fTSAddFriendUI.f129556q;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = fTSAddFriendUI.f129557r;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSAddFriendUI.f129561v.setOnClickListener(new o(fTSAddFriendUI));
            fTSAddFriendUI.f129563x.setText(strG4);
            fTSAddFriendUI.f129564y.setText(str2);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(fTSAddFriendUI.f129562w, strG3);
            View view6 = fTSAddFriendUI.f129558s;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = fTSAddFriendUI.f129559t;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = fTSAddFriendUI.f129560u;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchContactResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSAddFriendUI.L.setVisibility(8);
        } else {
            fTSAddFriendUI.Y6();
        }
        if (fTSAddFriendUI.S <= 0) {
            fTSAddFriendUI.Z6();
            View view9 = fTSAddFriendUI.f129559t;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = fTSAddFriendUI.f129560u;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSAddFriendUI.L.setVisibility(8);
            return;
        }
        fTSAddFriendUI.Z6();
        if (mh4.l2.l()) {
            return;
        }
        View view11 = fTSAddFriendUI.f129559t;
        ArrayList arrayList11 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList11.add(0);
        Collections.reverse(arrayList11);
        ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view12 = fTSAddFriendUI.f129560u;
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(0);
        Collections.reverse(arrayList12);
        ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(view12, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = fTSAddFriendUI.f129565z;
        String string = fTSAddFriendUI.getString(R.string.f48015fh0);
        String str3 = fTSAddFriendUI.f129597n;
        textView.setText(es2.q.e(string, "", fs2.i.e(str3, str3, false, false)).f233078a);
        fTSAddFriendUI.K = 2;
        fTSAddFriendUI.f129560u.setOnClickListener(new n(fTSAddFriendUI));
        View view13 = fTSAddFriendUI.C;
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(8);
        Collections.reverse(arrayList13);
        ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
        ie0.a.f(view13, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setHasSearchContentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public boolean G0() {
        X6(this.f129597n, 1);
        hideVKB();
        return true;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.N == null) {
            this.N = new j(t0Var);
        }
        return this.N;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
        if (!(gVar instanceof rs2.c) || System.currentTimeMillis() - this.P <= 1000) {
            return;
        }
        this.P = System.currentTimeMillis();
        X6(gVar.g(), 1);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void U6() {
        super.U6();
        View view = this.f129556q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "startSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "startSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void V6() {
        super.V6();
        View view = this.f129556q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "stopSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "stopSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void X6(String str, int i16) {
        this.I = true;
        this.f129554J = false;
        this.K = 1;
        if (str == null || str.length() == 0 || str.trim().length() == 0) {
            return;
        }
        this.W = Character.isDigit(str.charAt(0)) ? 15 : 3;
        this.R = 0;
        this.S = 0;
        rg0.j1.d().a(106, this.U);
        p53.q1 q1Var = new p53.q1(str, 1, 3, false, i16);
        rg0.j1.d().g(q1Var);
        this.V = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.icm), true, true, new q(this, q1Var));
        HashMap map = new HashMap();
        map.put("add_friends_sessionid", this.M);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("search_trigger", map, 33926);
    }

    public final void Y6() {
        Z6();
        this.f129591e.setVisibility(8);
        View view = this.f129556q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f129557r;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f129558s;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f129559t;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f129560u;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.L.setVisibility(8);
    }

    public final void Z6() {
        View view = this.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoYuanBaoGuardianPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI", "setNoYuanBaoGuardianPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.H.setVisibility(8);
    }

    public final void a7() {
        String strG = yy0.j1.g(this.Q.f411670d);
        boolean z16 = x8.f182599a;
        if (strG == null) {
            strG = "";
        }
        if (strG.length() > 0) {
            int i16 = this.Q.K;
            if (2 == i16) {
                this.W = 15;
            } else if (1 == i16) {
                this.W = 1;
            }
            Intent intent = new Intent();
            ((nt0.h0) ((s6) bv4.n0.c(s6.class))).da(intent, this.Q, this.W);
            if (this.W == 15 && 2 == this.Q.K) {
                intent.putExtra("Contact_Search_Mobile", this.T);
            }
            intent.putExtra("add_more_friend_search_scene", 2);
            oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbs;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(ms2.a.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public void onClickClearTextBtn(View view) {
        super.onClickClearTextBtn(view);
        if (this.f129595i.getFtsEditText().k()) {
            return;
        }
        this.f129595i.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        es2.p.f223687c = es2.n.g(16);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.f39176ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        this.f129596m = getContext().getResources().getString(R.string.bka);
        this.f129595i.getFtsEditText().setHint(N6());
        this.f129555p = findViewById(R.id.ago);
        this.f129556q = findViewById(R.id.cag);
        this.f129557r = findViewById(R.id.f41686gx3);
        this.f129561v = findViewById(R.id.cah);
        this.f129558s = findViewById(R.id.f42492kc2);
        this.f129559t = findViewById(R.id.ji8);
        this.f129560u = findViewById(R.id.mdu);
        this.L = (FTSLocalPageRelevantView) findViewById(R.id.lts);
        this.f129562w = (ImageView) findViewById(R.id.ca7);
        this.f129563x = (TextView) findViewById(R.id.cfq);
        this.f129564y = (TextView) findViewById(R.id.cal);
        this.f129565z = (TextView) findViewById(R.id.mfm);
        this.A = (TextView) findViewById(R.id.cam);
        this.B = (TextView) findViewById(R.id.mdw);
        View viewFindViewById = findViewById(R.id.siz);
        this.C = viewFindViewById;
        this.D = viewFindViewById.findViewById(R.id.six);
        this.E = (ImageView) this.C.findViewById(R.id.siw);
        this.F = (TextView) this.C.findViewById(R.id.f40301sj0);
        this.G = (TextView) this.C.findViewById(R.id.siy);
        this.H = (TextView) findViewById(R.id.ttf);
        try {
            String strOptString = mh4.i2.d("webSearchBar").optString("wording");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSAddFriendUI", "set searchNetworkTips %s", strOptString);
            this.B.setText(strOptString);
        } catch (Exception unused) {
        }
        getContentView().postDelayed(new k(this), 128L);
        this.f129555p.setOnClickListener(new l(this));
        this.f129556q.setOnClickListener(new m(this));
        this.M = getIntent().getStringExtra("report_add_friends_sessionid");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(106, this.U);
        if (!this.I || this.f129554J) {
            return;
        }
        mh4.e3.c(this.f129597n, this.K, 3, 16);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mh4.l2.o();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str, str2, list, nVar);
        this.I = false;
    }
}
