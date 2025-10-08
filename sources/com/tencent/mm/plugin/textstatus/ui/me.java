package com.tencent.mm.plugin.textstatus.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes9.dex */
public final class me extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qe f164183d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f164184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(qe qeVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f164183d = qeVar;
        this.f164184e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentManager supportFragmentManager = this.f164184e.getSupportFragmentManager();
        kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        return new be(this.f164183d, supportFragmentManager);
    }
}
