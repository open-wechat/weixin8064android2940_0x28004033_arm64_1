package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import java.util.Set;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class x1 extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f115067a;

    public x1(c75.s0 s0Var) {
        this.f115067a = s0Var;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveTabJumpersListConvert", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f115067a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        iVar.c(context, recordsSet, null);
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f115067a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg2.i.e(iVar, context, item, null, null, 12, null);
    }
}
