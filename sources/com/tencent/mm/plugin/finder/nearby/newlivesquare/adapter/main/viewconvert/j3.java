package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.r9;
import qb2.x9;
import qb2.y9;
import wq4.al2;

/* loaded from: classes9.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ug2.f0 f114817d;

    /* renamed from: e */
    public final /* synthetic */ l3 f114818e;

    /* renamed from: f */
    public final /* synthetic */ List f114819f;

    /* renamed from: g */
    public final /* synthetic */ int f114820g;

    /* renamed from: h */
    public final /* synthetic */ y9 f114821h;

    /* renamed from: i */
    public final /* synthetic */ int f114822i;

    /* renamed from: m */
    public final /* synthetic */ c75.s0 f114823m;

    public j3(ug2.f0 f0Var, l3 l3Var, List list, int i16, y9 y9Var, int i17, c75.s0 s0Var) {
        this.f114817d = f0Var;
        this.f114818e = l3Var;
        this.f114819f = list;
        this.f114820g = i16;
        this.f114821h = y9Var;
        this.f114822i = i17;
        this.f114823m = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        x9 x9Var;
        List list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/NpsSurveyCardConvert$onBindViewHolder$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ug2.f0 f0Var = this.f114817d;
        if (f0Var.f372846g != null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/NpsSurveyCardConvert$onBindViewHolder$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        l3 l3Var = this.f114818e;
        l3Var.getClass();
        Iterator it = this.f114819f.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            y9 y9Var = null;
            boolean z16 = true;
            int i17 = this.f114820g;
            if (!zHasNext) {
                r9 r9Var = f0Var.f372844e;
                if (r9Var != null && (x9Var = r9Var.f334872c) != null && (list = x9Var.f335125e) != null) {
                    y9Var = (y9) ph5.n0.Y(list, i17);
                }
                f0Var.f372846g = y9Var;
                di5.q qVar = l3Var.f114864g;
                int i18 = this.f114822i;
                qVar.invoke(this.f114821h, Integer.valueOf(i18), f0Var);
                f0Var.getClass();
                c75.s0 holder = this.f114823m;
                kotlin.jvm.internal.o.g(holder, "holder");
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                boolean z17 = context instanceof AppCompatActivity;
                if (!z17) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
                if (!z17) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                qh2.w wVar = (qh2.w) zVar.a(appCompatActivity).a(qh2.w.class);
                String string = al2VarJ3.getString(1);
                JSONObject jSONObject = new JSONObject();
                y9 y9Var2 = f0Var.f372846g;
                jSONObject.putOpt("select_options", (y9Var2 == null || (str = y9Var2.f335163b) == null) ? "" : wk5.i0.r(str, ",", ";", false));
                jSONObject.putOpt("card_index", Integer.valueOf(i18));
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                wVar.D3(string, "square_nps_quest_card", wk5.i0.r(string2, ",", ";", false));
                ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/NpsSurveyCardConvert$onBindViewHolder$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object next = it.next();
            int i19 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Button button = (Button) next;
            if (i16 != i17) {
                z16 = false;
            }
            button.setSelected(z16);
            i16 = i19;
        }
    }
}
