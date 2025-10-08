package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.AggregationCardLinearLayoutManager;
import com.tencent.mm.plugin.finder.nearby.ui.FinderLivePlayTogetherFlowUI;
import com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.p7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.xc;
import wq4.al2;
import wq4.ar2;
import wq4.h91;
import wq4.i91;
import wq4.p22;
import wq4.z81;
import wq4.zq2;

/* loaded from: classes2.dex */
public class t extends c75.r {

    /* renamed from: e */
    public final int f114994e;

    /* renamed from: f */
    public final float f114995f;

    /* renamed from: g */
    public final rg2.j f114996g;

    /* renamed from: h */
    public final String f114997h;

    public t(int i16, float f16, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        this.f114994e = i16;
        this.f114995f = f16;
        this.f114996g = outsideOperator;
        this.f114997h = "AggregationCardConvert_" + hashCode();
    }

    public static final void n(t tVar, c75.s0 s0Var, ug2.c cVar, com.tencent.mm.protobuf.g gVar) throws JSONException {
        zq2 zq2Var;
        String str;
        tVar.getClass();
        z81 z81Var = cVar.f372832d;
        Intent intent = new Intent();
        String str2 = z81Var.f415830o;
        String str3 = str2 == null ? "" : str2;
        p22 p22Var = cVar.f372833e;
        String str4 = (p22Var == null || (zq2Var = p22Var.f407006q) == null || (str = zq2Var.f416335e) == null) ? "" : str;
        String str5 = z81Var.f415822d;
        String str6 = str5 == null ? "" : str5;
        ar2 ar2Var = z81Var.f415833r;
        com.tencent.mm.protobuf.g gVar2 = z81Var.f415836u;
        boolean zI = tVar.f114996g.i();
        z81 z81Var2 = cVar.f372832d;
        int i16 = z81Var2.f415840y;
        xc.f335132j.b(intent, new xc(str3, str4, str6, ar2Var, gVar2, gVar, zI, i16, z81Var2.B, i16 == 1));
        if (z81Var.f415823e == 6) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Intent intent2 = !(context instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClass(context, FinderLivePlayTogetherFlowUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterLivePlayTogetherThemeUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterLivePlayTogetherThemeUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((v00.s) nVar).getClass();
            vf2.i.f381328a.a(context2, intent);
        }
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context3).a(jz.class)).J3();
        Context context4 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qh2.w wVar = (qh2.w) zVar.a((AppCompatActivity) context4).a(qh2.w.class);
        if (wVar != null) {
            if (z81Var2.B != 2) {
                String string = al2VarJ3.getString(1);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("topic_id", z81Var.f415830o);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                wVar.D3(string, "main_page_topic_card", wk5.i0.r(string2, ",", ";", false));
                return;
            }
            String string3 = al2VarJ3.getString(1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("topic_id", z81Var.f415830o);
            jSONObject2.put("card_index", s0Var.getAdapterPosition() - wVar.f337116f);
            String string4 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            wVar.D3(string3, "main_page_chatroom_card", wk5.i0.r(string4, ",", ";", false));
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6g;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0465 A[PHI: r7 r10 r12
  0x0465: PHI (r7v33 float) = (r7v4 float), (r7v36 float) binds: [B:219:0x0462, B:213:0x042c] A[DONT_GENERATE, DONT_INLINE]
  0x0465: PHI (r10v15 float) = (r10v4 float), (r10v20 float) binds: [B:219:0x0462, B:213:0x042c] A[DONT_GENERATE, DONT_INLINE]
  0x0465: PHI (r12v22 float) = (r12v18 float), (r12v24 float) binds: [B:219:0x0462, B:213:0x042c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r34, c75.c r35, int r36, int r37, boolean r38, java.util.List r39) {
        /*
            Method dump skipped, instructions count: 2044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        PlayTogetherBulletView playTogetherBulletView = (PlayTogetherBulletView) holder.n(R.id.s0l);
        if (playTogetherBulletView != null) {
            playTogetherBulletView.a("onViewRecycled");
        }
    }

    public final void o(c75.s0 s0Var, z81 z81Var) {
        ld2.t2 t2Var = ld2.t2.f297801a;
        View viewFindViewById = s0Var.itemView.findViewById(R.id.hkh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        t2Var.d(viewFindViewById, z81Var.f415828m);
    }

    public final void p(c75.s0 s0Var, WxRecyclerView wxRecyclerView, ug2.c cVar, tg2.e eVar, boolean z16) {
        wxRecyclerView.setOnTouchListener(l.f114850d);
        wxRecyclerView.suppressLayout(false);
        Context context = wxRecyclerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        wxRecyclerView.setLayoutManager(new AggregationCardLinearLayoutManager(context, 0, false));
        wxRecyclerView.setAdapter(eVar);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        o oVar = new o(wxRecyclerView, this, cVar, null);
        wxRecyclerView.setTag(cVar.f372832d.f415822d);
        s65.a1.h(wxRecyclerView, new n(this, wxRecyclerView, cVar, z16, h0Var, s0Var, oVar));
    }

    public final void q(TextView textView, z81 z81Var) {
        String str = z81Var.f415834s;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(z81Var.f415834s);
        ld2.t2 t2Var = ld2.t2.f297801a;
        LinkedList theme_sub_text_color = z81Var.f415835t;
        kotlin.jvm.internal.o.f(theme_sub_text_color, "theme_sub_text_color");
        ld2.t2.e(t2Var, textView, theme_sub_text_color, null, null, 6, null);
    }

    public final void r(TextView textView, z81 z81Var) {
        textView.setText(z81Var.f415827i);
        ld2.t2 t2Var = ld2.t2.f297801a;
        LinkedList theme_text_color = z81Var.f415829n;
        kotlin.jvm.internal.o.f(theme_text_color, "theme_text_color");
        ld2.t2.e(t2Var, textView, theme_text_color, ld2.n2.f297721d, null, 4, null);
    }

    public final void s(ImageView imageView, FinderContact finderContact) {
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        String headUrl = finderContact.getHeadUrl();
        boolean z16 = x8.f182599a;
        if (headUrl == null) {
            headUrl = "";
        }
        dVarA.c(new oe2.w(headUrl, f40.X), imageView, p1Var.h(oe2.o1.f319029h));
    }

    public final void t(c75.s0 s0Var, View view, z81 z81Var) {
        o(s0Var, z81Var);
        View viewFindViewById = view.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        r((TextView) viewFindViewById, z81Var);
        View viewFindViewById2 = view.findViewById(R.id.qlp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        q((TextView) viewFindViewById2, z81Var);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()), textView.getTextSize(), new int[]{Color.parseColor("#F5D4C2"), Color.parseColor("#C9A693")}, (float[]) null, Shader.TileMode.CLAMP));
        View viewFindViewById3 = view.findViewById(R.id.qnr);
        View viewFindViewById4 = view.findViewById(R.id.qns);
        View viewFindViewById5 = view.findViewById(R.id.qnt);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        u(viewFindViewById3, z81Var, 0);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        u(viewFindViewById4, z81Var, 1);
        kotlin.jvm.internal.o.d(viewFindViewById5);
        u(viewFindViewById5, z81Var, 2);
    }

    public final void u(View view, z81 z81Var, int i16) {
        LinkedList linkedList;
        LinkedList product_group = z81Var.f415838w;
        kotlin.jvm.internal.o.f(product_group, "product_group");
        i91 i91Var = (i91) ph5.n0.X(product_group);
        h91 h91Var = (i91Var == null || (linkedList = i91Var.f401417f) == null) ? null : (h91) ph5.n0.Y(linkedList, i16);
        StringBuilder sb6 = new StringBuilder("bind product ");
        sb6.append(h91Var != null ? h91Var.f400623e : null);
        sb6.append(" at index ");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f114997h, sb6.toString(), null);
        ImageView imageView = (ImageView) view.findViewById(R.id.l74);
        TextView textView = (TextView) view.findViewById(R.id.l7a);
        TextView textView2 = (TextView) view.findViewById(R.id.mu5);
        if (h91Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert", "bindProductItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCard;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert", "bindProductItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCard;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert", "bindProductItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCard;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert", "bindProductItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCard;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str = h91Var.f400623e;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
        String str2 = h91Var.f400622d;
        gj0.c cVarA = m1Var.a(((p7) d5Var).aa(str2 != null ? str2 : "", f40.f119622f));
        kotlin.jvm.internal.o.d(imageView);
        cVarA.c(imageView);
        FinderContact finderContact = h91Var.f400624f;
        if (finderContact != null) {
            textView2.setText(finderContact.getNickname());
        }
    }
}
