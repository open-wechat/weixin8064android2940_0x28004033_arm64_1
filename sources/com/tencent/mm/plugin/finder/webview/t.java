package com.tencent.mm.plugin.finder.webview;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.li;
import com.tencent.mm.plugin.finder.viewmodel.component.mi;
import com.tencent.mm.plugin.finder.viewmodel.component.ni;
import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class t {
    public static final void a(Context context, String url, y42.l0 infoEx, w65.d dVar, ep2.p scConfig, int i16, String str, Map map) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(scConfig, "scConfig");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ni niVar = (ni) zVar.a((AppCompatActivity) context).a(ni.class);
        niVar.getClass();
        if (l0.f128681n) {
            return;
        }
        mi miVar = new mi(context, infoEx);
        ep2.l lVar = new ep2.l(context, scConfig);
        lVar.setListener(dVar);
        l0 l0Var = new l0(context, url, lVar, i16, str, scConfig, map);
        l0Var.f128691j = miVar;
        l0Var.f128688g = false;
        li liVar = new li(context, infoEx);
        ScrollFrameLayout scrollFrameLayout = l0Var.f128692k.f222948l;
        ExpandableScrollFrameLayout expandableScrollFrameLayout = scrollFrameLayout instanceof ExpandableScrollFrameLayout ? (ExpandableScrollFrameLayout) scrollFrameLayout : null;
        if (expandableScrollFrameLayout != null) {
            expandableScrollFrameLayout.setScrollToTopListener(liVar);
        }
        l0Var.c();
        niVar.f127203d = l0Var;
    }
}
