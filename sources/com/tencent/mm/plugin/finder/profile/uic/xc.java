package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class xc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f117483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc f117484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(View view, zc zcVar) {
        super(1);
        this.f117483d = view;
        this.f117484e = zcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = it.f99557a;
        View view = this.f117483d;
        if (z16) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$5", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$5", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostUIC", "createLiveReddot Finder_PersonalCenter_StartLive expose, time:" + nt0.kc.c(), null);
            com.tencent.mm.plugin.finder.extension.reddot.ra raVar = it.f99559c;
            if (raVar != null) {
                pp2.z8.Q0(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), raVar, "finder.personalcenter.startlive", nt0.kc.c(), false, 8, null);
            }
            zc zcVar = this.f117484e;
            if (!zcVar.f117562n) {
                ((f12.d1) ((dz0.ra) bv4.n0.c(dz0.ra.class))).getClass();
                xc2.e.f422337a.j("finder.personalcenter.startlive", true);
                zcVar.f117562n = true;
                dz0.ra raVar2 = (dz0.ra) bv4.n0.c(dz0.ra.class);
                yc2.a1 a1Var = yc2.a1.f433727e;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                jSONObject.put(oa.b.SOURCE, 2);
                ((f12.d1) raVar2).da("finder.personalcenter.startlive", 60L, jSONObject);
            }
        } else if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$5", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$showPostBtn$5", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
