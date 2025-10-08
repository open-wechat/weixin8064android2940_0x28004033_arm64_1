package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes3.dex */
public final class eg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f106512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f106513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f106514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f106515g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f106516h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106517i;

    public eg(vf vfVar, qb2.fd fdVar, c75.r0 r0Var, View view, View view2, kotlin.jvm.internal.h0 h0Var) {
        this.f106512d = vfVar;
        this.f106513e = fdVar;
        this.f106514f = r0Var;
        this.f106515g = view;
        this.f106516h = view2;
        this.f106517i = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        vf commentPlugin = this.f106512d;
        if (itemId == 163) {
            kotlin.jvm.internal.o.g(commentPlugin, "commentPlugin");
            qb2.fd msg = this.f106513e;
            kotlin.jvm.internal.o.g(msg, "msg");
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_MEMBERS_PROFILE_USERNAME", msg.a());
            bundle.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 2);
            bundle.putString("PARAM_MEMBERS_PROFILE_MESSAGE_ID", msg.t());
            bundle.putLong("PARAM_MEMBERS_PROFILE_MESSAGE_SEQ", msg.l());
            commentPlugin.f108687p.statusChange(aj0.b.f3794p1, bundle);
        } else {
            com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
            Context context = commentPlugin.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            opVar.d(1, context, commentPlugin.S0(), this.f106514f.f20430d, this.f106515g, this.f106512d, menuItem, i16, this.f106513e);
        }
        this.f106516h.setBackground((Drawable) this.f106517i.f292782d);
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}
