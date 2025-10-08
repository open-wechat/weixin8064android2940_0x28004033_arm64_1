package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class vh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di f128113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f128114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh(di diVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f128113d = diVar;
        this.f128114e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        di diVar = this.f128113d;
        diVar.f126107d = true;
        return new sh(diVar, this.f128114e);
    }
}
