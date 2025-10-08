package com.tencent.mm.plugin.finder.live.viewmodel;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f110866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f110867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity appCompatActivity, u uVar) {
        super(0);
        this.f110866d = appCompatActivity;
        this.f110867e = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f110866d;
        u uVar = this.f110867e;
        o oVar = new o(appCompatActivity, uVar);
        oVar.setBuContext(uVar.f110966e);
        return oVar;
    }
}
