package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.emoji.ui.EmoticonCustomCreateDirectFinderUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class rf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f127663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ag f127664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f127665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127666g;

    public rf(int i16, ag agVar, String str, FinderItem finderItem) {
        this.f127663d = i16;
        this.f127664e = agVar;
        this.f127665f = str;
        this.f127666g = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showPostOkTipsBubble$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ag agVar = this.f127664e;
        int i16 = this.f127663d;
        if (i16 == 1) {
            agVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "[gotoMakeRedPacketCoverUI] exportId:exportId", null);
            String str = "pages/index/index.html?channel=202401&exportId=" + this.f127665f;
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = "wxb8f2d39684e3fe62";
            w0Var.f275960f = str;
            w0Var.f275954c = 0;
            w0Var.f275967k = 1000;
            w0Var.L = true;
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "appId: " + w0Var.f275952b + ", enterPath: " + w0Var.f275960f, null);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(agVar.getContext(), w0Var);
        } else if (i16 == 2) {
            agVar.getClass();
            FinderItem finderItem = this.f127666g;
            long id6 = finderItem.getId();
            String nonceId = finderItem.getObjectNonceId();
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "[gotoMakeEmotionUI] feedId:" + ah0.v.t(id6) + " nonceId:" + nonceId, null);
            if (((com.tencent.mm.feature.emoji.api.l6) bv4.n0.c(com.tencent.mm.feature.emoji.api.l6.class)) != null) {
                Activity context = agVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(nonceId, "nonceId");
                Intent intent = new Intent(context, (Class<?>) EmoticonCustomCreateDirectFinderUI.class);
                intent.putExtra("feedId", id6);
                intent.putExtra("nonceId", nonceId);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/emoji/EmoticonCustomCreateFeatureService", "openCustomCreateEmoticonDirectFromFinder", "(Landroid/content/Context;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/feature/emoji/EmoticonCustomCreateFeatureService", "openCustomCreateEmoticonDirectFromFinder", "(Landroid/content/Context;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderFeedShareDescToCommentUIC", "unable to get emoticon custom create service for starting editing", null);
            }
        }
        agVar.B3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showPostOkTipsBubble$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
