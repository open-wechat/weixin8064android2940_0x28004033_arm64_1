package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class mu implements pp2.x5 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f98358a;

    /* renamed from: b */
    public final /* synthetic */ tu f98359b;

    public mu(c75.s0 s0Var, tu tuVar) {
        this.f98358a = s0Var;
        this.f98359b = tuVar;
    }

    @Override // pp2.x5
    public void a(int i16, View view) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        c75.s0 s0Var = this.f98358a;
        com.tencent.mm.plugin.finder.feed.kr krVar = (com.tencent.mm.plugin.finder.feed.kr) s0Var.f20435i;
        if (krVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", "[onClick] position=" + i16 + ' ' + krVar.f101352d.getLong(14), null);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tu.o(this.f98359b, context, 1, s0Var);
        }
    }
}
