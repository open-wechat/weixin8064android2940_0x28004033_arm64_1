package com.tencent.mm.plugin.ting.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f164835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity appCompatActivity) {
        super(0);
        this.f164835d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f164835d.hashCode());
    }
}
