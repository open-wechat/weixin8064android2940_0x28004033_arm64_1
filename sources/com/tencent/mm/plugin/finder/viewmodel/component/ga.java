package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ga extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDescPanelUIC f126442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(FinderDescPanelUIC finderDescPanelUIC) {
        super(0);
        this.f126442d = finderDescPanelUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126442d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (ad) zVar.a((AppCompatActivity) context).e(ad.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
