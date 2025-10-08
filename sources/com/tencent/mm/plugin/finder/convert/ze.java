package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ze implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f99395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99396f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pf f99397g;

    public ze(kotlin.jvm.internal.c0 c0Var, Activity activity, kotlin.jvm.internal.h0 h0Var, pf pfVar) {
        this.f99394d = c0Var;
        this.f99395e = activity;
        this.f99396f = h0Var;
        this.f99397g = pfVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        boolean z16 = FinderHomeTabRedDotTipsBubbleView.f123359i;
        StringBuilder sb6 = new StringBuilder("[observeWithNotify] isShow=");
        sb6.append(j9Var.f99557a);
        sb6.append(" isFollowShow=");
        kotlin.jvm.internal.c0 c0Var = this.f99394d;
        sb6.append(c0Var.f292771d);
        sb6.append(" isClickBubble=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullMergedHeaderConvert", sb6.toString(), null);
        fk2.p5 p5Var = fk2.p5.f230556a;
        Activity context = this.f99395e;
        kotlin.jvm.internal.h0 h0Var = this.f99396f;
        boolean z17 = j9Var.f99557a;
        if (z17 && !c0Var.f292771d) {
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarK3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).K3(4);
            c0Var.f292771d = true;
            JSONObject jSONObjectN = pf.n(this.f99397g, "TLFollow");
            h0Var.f292782d = jSONObjectN;
            fk2.p5.e(p5Var, al2VarK3, "followtab_tl_reddot_withouthead", 0, jSONObjectN, false, 16, null);
            return;
        }
        if (z17 || !c0Var.f292771d) {
            return;
        }
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarK32 = ((jz) zVar2.a((AppCompatActivity) context).a(jz.class)).K3(3);
        c0Var.f292771d = false;
        if (!z16) {
            fk2.p5.e(p5Var, al2VarK32, "followtab_tl_reddot_withouthead", 1, (JSONObject) h0Var.f292782d, false, 16, null);
        }
        FinderHomeTabRedDotTipsBubbleView.f123359i = false;
    }
}
