package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f127063d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        z22.u uVar = z22.u.f441242d;
        Intent intent = this.f127063d.getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        uVar.getClass();
        return Boolean.valueOf(intent.hasExtra("key_anim_intent_id"));
    }
}
