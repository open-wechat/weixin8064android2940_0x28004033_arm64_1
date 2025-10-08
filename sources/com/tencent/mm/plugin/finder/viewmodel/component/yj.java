package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class yj implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f128398a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fl f128399b;

    public yj(View view, fl flVar) {
        this.f128398a = view;
        this.f128399b = flVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Context context = this.f128398a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        fl flVar = this.f128399b;
        c75.c cVarMc = ((dz0.w6) f5Var).Mc(flVar.getActivity());
        long itemId = cVarMc != null ? cVarMc.getItemId() : 0L;
        Activity context2 = flVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(itemId, integer);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "[personalCenter] refFeedId:" + ah0.v.t(itemId) + " refCommentScene:" + integer, null);
        return ph5.c1.j(new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("behaviour_session_id", al2VarJ3.getString(0)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("extra_info", al2VarJ3.getString(11)), new oh5.l("enter_source_info", al2VarJ3.getString(12)), new oh5.l("source_feedid", ah0.v.t(itemId)), new oh5.l("source_feed_commentScene", Integer.valueOf(integer)), new oh5.l("source_feed_sessionbuffer", strMd));
    }
}
