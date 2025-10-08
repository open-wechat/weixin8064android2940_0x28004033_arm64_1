package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ap extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gl.dd f97386a;

    public ap(gl.dd ddVar) {
        this.f97386a = ddVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        gl.dd ddVar = this.f97386a;
        if (z16) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.dr) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class)).E3(view, "[Firecracker]", ddVar.field_id, true);
            return;
        }
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.dr drVar = (com.tencent.mm.plugin.finder.viewmodel.component.dr) zVar2.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class);
        ph5.h0.A(drVar.f126140e, new com.tencent.mm.plugin.finder.viewmodel.component.cr(drVar, ddVar.field_id));
    }
}
