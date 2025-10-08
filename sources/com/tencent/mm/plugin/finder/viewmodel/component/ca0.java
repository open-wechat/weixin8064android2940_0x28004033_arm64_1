package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ca0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ha0 f125972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca0(ha0 ha0Var) {
        super(0);
        this.f125972d = ha0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f125972d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
