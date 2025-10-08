package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class b4 extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h4 f114666b;

    public b4(c75.s0 s0Var, h4 h4Var) {
        this.f114665a = s0Var;
        this.f114666b = h4Var;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        Context context;
        String string;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RecentWatchListConvert", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.j jVar = (c75.j) it.next();
            h4 h4Var = this.f114666b;
            h4Var.getClass();
            View view = jVar.f20386f;
            if (view != null && (context = view.getContext()) != null) {
                d05.z zVar = d05.z.f207384a;
                boolean z16 = context instanceof AppCompatActivity;
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                qh2.w wVar = (qh2.w) zVar.a(appCompatActivity).a(qh2.w.class);
                if (wVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("pull_liveid", Long.valueOf(wVar.f337122o));
                    jSONObject.putOpt("pull_commentsence", wVar.f337123p);
                    jSONObject.putOpt("main_page_position", 5);
                    c75.c cVar = jVar.f20381a;
                    BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
                    if (baseFinderFeed != null) {
                        yc2.d dVar = h4Var.f114782m;
                        int i16 = jVar.f20385e;
                        yc2.u1 u1Var = yc2.u1.f434586f;
                        if (!z16) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        jz jzVar = (jz) zVar.a(appCompatActivity).a(jz.class);
                        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                            string = "";
                        }
                        String str = string;
                        String string2 = jSONObject.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        dVar.g(baseFinderFeed, i16, u1Var, str, "", string2);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        rg2.i iVar = rg2.i.f345709a;
        Context context2 = this.f114665a.itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        iVar.c(context2, recordsSet, null);
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f114665a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg2.i.e(iVar, context, item, null, null, 12, null);
    }
}
