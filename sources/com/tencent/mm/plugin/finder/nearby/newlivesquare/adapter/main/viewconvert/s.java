package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class s extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114979a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114980b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f114981c;

    public s(c75.s0 s0Var, ug2.c cVar, t tVar) {
        this.f114979a = s0Var;
        this.f114980b = cVar;
        this.f114981c = tVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            c75.s0 s0Var = this.f114979a;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar2.a((AppCompatActivity) context2).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ug2.c cVar = this.f114980b;
            LinkedList product_group = cVar.f372832d.f415838w;
            kotlin.jvm.internal.o.f(product_group, "product_group");
            String strE0 = ph5.n0.e0(product_group, "#", null, null, 0, null, r.f114964d, 30, null);
            com.tencent.mm.sdk.platformtools.m2.j(this.f114981c.f114997h, "on report product aggregation card , productIdList = ".concat(strE0), null);
            String string = al2VarJ3.getString(1);
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("topic_id", cVar.f372832d.f415830o);
            jSONObject.putOpt("product_id_list", strE0);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            ((qh2.w) c1VarA).C3("", string, "main_page_topic_card", wk5.i0.r(string2, ",", ";", false));
        }
    }
}
