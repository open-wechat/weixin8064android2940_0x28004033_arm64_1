package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f117015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f117015d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f117015d.getIntent().getStringExtra("key_export_username");
        return stringExtra == null ? "" : stringExtra;
    }
}
