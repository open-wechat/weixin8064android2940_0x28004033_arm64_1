package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class ab extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97363b;

    public ab(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f97362a = baseFinderFeed;
        this.f97363b = s0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16 && ((Number) x52.nl.f420402a.e().p()).intValue() == 1) {
            sf2.i2 i2Var = sf2.m2.f355463f;
            sf2.m2 m2VarA = i2Var.a();
            sf2.m2 m2VarA2 = i2Var.a();
            long id6 = this.f97362a.getFeedObject().getId();
            Context context = this.f97363b.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            m2VarA.h(0, m2VarA2.c(id6, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m), null, null, view);
        }
    }
}
