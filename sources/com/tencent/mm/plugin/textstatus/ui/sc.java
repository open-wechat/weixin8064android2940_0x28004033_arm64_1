package com.tencent.mm.plugin.textstatus.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class sc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusNewLabelUI f164319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(TextStatusNewLabelUI textStatusNewLabelUI) {
        super(0);
        this.f164319d = textStatusNewLabelUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusNewLabelUI textStatusNewLabelUI = this.f164319d;
        AppCompatActivity context = textStatusNewLabelUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i16 = TextStatusNewLabelUI.K;
        p04.o oVar = textStatusNewLabelUI.f160819s;
        kotlin.jvm.internal.o.f(oVar, "access$getSelectVisibleR\u2026lector$p$s1446649799(...)");
        return new pb(context, oVar);
    }
}
