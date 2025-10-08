package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f196149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f196150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity, h hVar) {
        super(0);
        this.f196149d = appCompatActivity;
        this.f196150e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        r25.s sVar = new r25.s(this.f196149d);
        ft4.f fVarD3 = this.f196150e.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            HashSet hashSet = l0Var.f419611p;
            kotlin.jvm.internal.o.g(hashSet, "<set-?>");
            sVar.f341726g = hashSet;
        }
        return sVar;
    }
}
