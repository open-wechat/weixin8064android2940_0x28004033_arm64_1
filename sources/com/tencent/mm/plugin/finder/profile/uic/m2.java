package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f117114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f117114d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f117114d.getIntent().getStringExtra("finder_username");
        return stringExtra == null ? "" : stringExtra;
    }
}
