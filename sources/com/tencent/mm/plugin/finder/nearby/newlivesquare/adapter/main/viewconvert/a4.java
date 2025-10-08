package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes9.dex */
public final class a4 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.q f114652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f114653e;

    public a4(ug2.q qVar, h4 h4Var) {
        this.f114652d = qVar;
        this.f114653e = h4Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        String str;
        Class cls;
        String str2;
        sf2.j5 j5Var;
        String str3;
        int i17;
        String string;
        String string2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i18 = i16 - iX;
        ug2.q qVar = this.f114652d;
        Object obj = qVar.f372871e.get(i18);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var2 = (sf2.j5) obj;
        h4 h4Var = this.f114653e;
        al2 al2Var = h4Var.f114781i;
        String str4 = (al2Var == null || (string2 = al2Var.getString(2)) == null) ? "" : string2;
        sg2.e eVar = h4Var.f114780h;
        if (eVar != null) {
            ArrayList arrayList = qVar.f372871e;
            Bundle bundle = new Bundle();
            bundle.putString("main_page_position", "5");
            bundle.putInt("card_index", i18);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            qh2.w wVar = (qh2.w) zVar.a((AppCompatActivity) context).a(qh2.w.class);
            if (wVar != null) {
                bundle.putLong("pull_liveid", wVar.f337122o);
                bundle.putString("pull_commentsence", wVar.f337123p);
            }
            str = "main_page_position";
            cls = qh2.w.class;
            str2 = "pull_liveid";
            j5Var = j5Var2;
            str3 = "pull_commentsence";
            i17 = i18;
            sg2.e.d(eVar, j5Var2, i16, i18, view, arrayList, str4, 0, bundle, this.f114652d, null, 0L, wb.CTRL_INDEX, null);
        } else {
            str = "main_page_position";
            cls = qh2.w.class;
            str2 = "pull_liveid";
            j5Var = j5Var2;
            str3 = "pull_commentsence";
            i17 = i18;
        }
        Context context2 = view.getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity != null) {
            d05.z zVar2 = d05.z.f207384a;
            boolean z16 = activity instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            qh2.w wVar2 = (qh2.w) zVar2.a(appCompatActivity).a(cls);
            if (wVar2 != null) {
                sf2.j5 j5Var3 = j5Var;
                BaseFinderFeed baseFinderFeed = j5Var3 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var3 : null;
                if (baseFinderFeed != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt(str2, Long.valueOf(wVar2.f337122o));
                    jSONObject.putOpt(str3, wVar2.f337123p);
                    jSONObject.putOpt(str, 5);
                    yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                    long j16 = i17;
                    yc2.u1 u1Var = yc2.u1.f434591n;
                    if (!z16) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    jz jzVar = (jz) zVar2.a(appCompatActivity).a(jz.class);
                    String str5 = (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string;
                    String string3 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string3, "toString(...)");
                    h0Var.ob(baseFinderFeed, j16, u1Var, str5, "", "", string3);
                }
            }
        }
    }
}
