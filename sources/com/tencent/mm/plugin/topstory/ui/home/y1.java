package com.tencent.mm.plugin.topstory.ui.home;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.ui.component.UIComponent;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import wq4.ga6;
import wq4.hq2;
import wq4.kr2;
import wq4.lk2;
import wq4.nk2;
import wq4.u96;
import wq4.x96;

/* loaded from: classes9.dex */
public final class y1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public o94.y f165132d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f165133e;

    /* renamed from: f, reason: collision with root package name */
    public int f165134f;

    /* renamed from: g, reason: collision with root package name */
    public ra f165135g;

    /* renamed from: h, reason: collision with root package name */
    public kr2 f165136h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f165137i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f165134f = -1;
    }

    public final void B3(Intent intent) {
        JSONObject jSONObject;
        ra raVar;
        lk2 lk2Var;
        JSONObject jSONObject2;
        u96 u96Var;
        int intExtra = (intent == null ? getIntent() : intent).getIntExtra("key_chosetab", 0);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d dVar = (d) c1VarA;
        lk2 lk2Var2 = dVar.f164969f;
        nk2 nk2Var = dVar.f164970g;
        x96 x96Var = dVar.f164967d;
        ga6 ga6Var = x96Var != null ? x96Var.f414128J : null;
        int i16 = (ga6Var == null || (u96Var = ga6Var.f399750d) == null) ? -1 : u96Var.f411435d;
        boolean z16 = x96Var != null && x96Var.K == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", "onCreate", null);
        boolean zK = com.tencent.mm.sdk.platformtools.m2.k();
        oy0.e eVar = oy0.f.f323081a;
        if (zK) {
            Objects.toString(lk2Var2 != null ? lk2Var2.toJSON() : null);
            Objects.toString(nk2Var != null ? nk2Var.toJSON() : null);
            if (ga6Var != null) {
                jSONObject2 = new JSONObject();
                try {
                    eVar.d(jSONObject2, "contentRedDotModel", ga6Var.f399750d, false);
                } catch (Exception unused) {
                }
            } else {
                jSONObject2 = null;
            }
            Objects.toString(jSONObject2);
        } else {
            StringBuilder sb6 = new StringBuilder("onCreate() called with isEnterLastStrategy:");
            sb6.append(z16);
            sb6.append(" path:NewLife.Entrance chooseCategory:");
            sb6.append(intExtra);
            sb6.append(" contentRedDotCategory:");
            sb6.append(i16);
            sb6.append(" redDotExtInfo:");
            sb6.append(nk2Var != null ? nk2Var.toJSON() : null);
            sb6.append(" \n topStoryRedDotModel:");
            if (ga6Var != null) {
                jSONObject = new JSONObject();
                try {
                    eVar.d(jSONObject, "contentRedDotModel", ga6Var.f399750d, false);
                } catch (Exception unused2) {
                }
            } else {
                jSONObject = null;
            }
            sb6.append(jSONObject);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", sb6.toString(), null);
        }
        if (i16 == -1 || ga6Var == null) {
            return;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA2 = zVar.a(activity2).a(d.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        x96 x96Var2 = ((d) c1VarA2).f164967d;
        boolean z17 = x96Var2 != null && x96Var2.K == 1;
        u96 u96Var2 = ga6Var.f399750d;
        int i17 = u96Var2 != null ? u96Var2.f411435d : -1;
        hq2 hq2Var = u96Var2 != null ? u96Var2.f411436e : null;
        kr2 kr2Var = u96Var2 != null ? u96Var2.f411437f : null;
        if (u96Var2 == null || (lk2Var = u96Var2.f411438g) == null) {
            raVar = null;
        } else {
            raVar = new ra();
            raVar.y0(lk2Var);
        }
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        List<o94.y> list = ((d) zVar.a(activity3).a(d.class)).f164968e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", "tryToShowTips", null);
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStoryTabBubbleUIC", "tryToShowTips return tabItems == null", null);
            return;
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStoryTabBubbleUIC", "tryToShowTips return contentRedDotCategory == -1", null);
            return;
        }
        this.f165135g = raVar;
        this.f165136h = kr2Var;
        this.f165137i = Integer.valueOf(i17);
        if (z17) {
            if (hq2Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStoryTabBubbleUIC", "tryToShowTips return showTipsInfo == null", null);
                return;
            }
            if (i17 == intExtra) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStoryTabBubbleUIC", "tryToShowTips return contentRedDotCategory == chooseCategory", null);
                return;
            }
            for (o94.y yVar : list) {
                if (yVar.f317461b == i17) {
                    View view = yVar.f317473n;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", "contentRedDotCategory match tabViewContainer:" + view, null);
                    if (view != null) {
                        yVar.a(0, "", raVar, kr2Var);
                        view.postDelayed(new x1(this, view, hq2Var, i17, yVar, raVar, kr2Var), 450L);
                        this.f165134f = i17;
                        v94.p pVar = v94.p.f380460a;
                        Activity context = getContext();
                        kotlin.jvm.internal.o.g(context, "context");
                        pVar.b(context, "view_exp", i17);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3(null);
    }
}
