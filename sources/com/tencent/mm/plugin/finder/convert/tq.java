package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

/* loaded from: classes.dex */
public final class tq implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98931a;

    public tq(c75.s0 s0Var) {
        this.f98931a = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Intent intent;
        c75.s0 s0Var = this.f98931a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Map mapK = ph5.c1.k(new oh5.l("finder_usnername", ((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).getUsername()));
        Context context2 = s0Var.f20431e;
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        long longExtra = (activity == null || (intent = activity.getIntent()) == null) ? 0L : intent.getLongExtra("finder_from_feed_id", 0L);
        if (longExtra != 0) {
            mapK.put("source_feedid", ah0.v.t(longExtra));
        }
        return mapK;
    }
}
