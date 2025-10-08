package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f196134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f196135e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity appCompatActivity, d dVar) {
        super(0);
        this.f196134d = appCompatActivity;
        this.f196135e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        r25.m mVar = new r25.m(this.f196134d);
        ft4.f fVarD3 = this.f196135e.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            HashSet hashSet = l0Var.f419611p;
            kotlin.jvm.internal.o.g(hashSet, "<set-?>");
            mVar.f341715g = hashSet;
        }
        return mVar;
    }
}
