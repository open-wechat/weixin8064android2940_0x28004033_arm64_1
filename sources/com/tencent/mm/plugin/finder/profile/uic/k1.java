package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f117014d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(x1 x1Var) {
        super(0);
        this.f117014d = x1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f117014d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((FinderProfileAllLayoutUIC) zVar.a((AppCompatActivity) context).a(FinderProfileAllLayoutUIC.class)).G3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
