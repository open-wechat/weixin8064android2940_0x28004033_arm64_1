package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142282d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new LinearLayoutManager(this.f142282d, 0, false);
    }
}
