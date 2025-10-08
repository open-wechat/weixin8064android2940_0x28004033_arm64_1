package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ug2.i0;
import wq4.al2;
import wq4.cu2;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class f implements x {

    /* renamed from: d */
    public final /* synthetic */ l f115114d;

    public f(l lVar) {
        this.f115114d = lVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        List data;
        cu2 cu2Var;
        cu2 cu2Var2;
        String str;
        String str2;
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        l lVar = this.f115114d;
        c2 adapter2 = lVar.f115142l.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter2 instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter2 : null;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null || i16 > data.size() - 1) {
            return;
        }
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar = (jz) zVar.a((AppCompatActivity) context).a(jz.class);
        String str3 = (jzVar == null || (str2 = jzVar.f126832o) == null) ? "" : str2;
        Context context2 = view.getContext();
        o.f(context2, "getContext(...)");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar2 = (jz) zVar.a((AppCompatActivity) context2).a(jz.class);
        String str4 = (jzVar2 == null || (str = jzVar2.f126836q) == null) ? "" : str;
        p0 p0Var = (p0) n0.c(p0.class);
        long j16 = lVar.f115134d;
        long j17 = lVar.f115135e;
        String str5 = lVar.f115136f;
        al2 al2Var = lVar.f115140j;
        String strValueOf = String.valueOf(al2Var.getInteger(5));
        q3 q3Var = q3.f434349e;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", 2);
        gVar.o("reason_type", 2);
        i0 i0Var = (i0) ph5.n0.Y(data, i16);
        long j18 = 0;
        gVar.p("productid", (i0Var == null || (cu2Var2 = i0Var.f372853e) == null) ? 0L : cu2Var2.getLong(0));
        p0Var.Na(j16, j17, str5, strValueOf, 12, gVar.toString(), "");
        z3 z3Var = z3.f97244a;
        String strValueOf2 = String.valueOf(al2Var.getInteger(5));
        String string = al2Var.getString(1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("liveid_id", Long.valueOf(lVar.f115134d));
        i0 i0Var2 = (i0) ph5.n0.Y(data, i16);
        jSONObject.putOpt("productid", Long.valueOf((i0Var2 == null || (cu2Var = i0Var2.f372853e) == null) ? 0L : cu2Var.getLong(0)));
        z3Var.b(strValueOf2, string, "topic_page_single_commo_card", jSONObject.toString());
        vg2.b bVar = lVar.f115133c;
        if (bVar != null) {
            i0 i0Var3 = (i0) ph5.n0.Y(data, i16);
            if (i0Var3 != null && i0Var3.f372854f) {
                j18 = i0Var3.f372852d;
            }
            sg2.e eVar = lVar.f115141k;
            if (eVar != null) {
                sg2.e.b(eVar, i16, bVar, ((bi2.b) lVar.f115132b).f16308a.f16367q, view, str3, str4, false, 5, null, null, j18, null, SystemClock.elapsedRealtime(), null, null, 27392, null);
            }
        }
    }
}
