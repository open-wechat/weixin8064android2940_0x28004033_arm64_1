package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import wq4.al2;
import wq4.o15;

/* loaded from: classes2.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f97343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f97345f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f97346g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f97347h;

    public a5(w5 w5Var, c75.s0 s0Var, sf2.z0 z0Var, String str, al2 al2Var) {
        this.f97343d = w5Var;
        this.f97344e = s0Var;
        this.f97345f = z0Var;
        this.f97346g = str;
        this.f97347h = al2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g42.d dVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshLink$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.z0 z0Var = this.f97345f;
        FinderItem finderItem = z0Var.E;
        w5 w5Var = this.f97343d;
        w5Var.getClass();
        c75.s0 s0Var = this.f97344e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        Intent intent = new Intent();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String str = this.f97346g;
        String strA = w5.f99145h.a(str, 156, i16 + 10000, iCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "click linkLayout, url:" + str + ", urlWithReportParams:" + strA, null);
        intent.putExtra("rawUrl", strA);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
        pp2.s8 s8Var = (pp2.s8) zVar.a(appCompatActivity).c(pp2.s8.class);
        long id6 = finderItem.getId();
        com.tencent.mm.plugin.finder.live.viewmodel.q9 q9Var = (com.tencent.mm.plugin.finder.live.viewmodel.q9) s8Var;
        o15 o15Var = q9Var.f110898e;
        if ((o15Var != null && o15Var.getLong(0) == id6) || q9Var.f110899f) {
            String str2 = q9Var.f110897d;
            intent.putExtra("KShareTraceLastGMsgId", str2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "fillTraceInfoToH5 lastGMsgId:" + str2, null);
        }
        oq4.l.j(context2, "webview", ".ui.tools.WebViewUI", intent, null);
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) zVar.a(appCompatActivity).a(jz.class) : null;
        if (jzVar2 != null && (dVarR = pp2.k9.R(jzVar2, 0, 1, null)) != null) {
            dVarR.a(new g42.a(19, finderItem.getId()));
        }
        w5.n(w5Var, this.f97347h, z0Var.E, 2L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshLink$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
