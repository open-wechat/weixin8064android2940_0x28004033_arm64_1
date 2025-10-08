package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes10.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f142980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MusicMVCardChooseView musicMVCardChooseView) {
        super(0);
        this.f142980d = musicMVCardChooseView;
    }

    @Override // di5.a
    public Object invoke() {
        MusicMVCardChooseView musicMVCardChooseView = this.f142980d;
        Context context = musicMVCardChooseView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        mb3.b bVar = (mb3.b) c1VarA;
        Context context2 = musicMVCardChooseView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA2 = zVar.a((AppCompatActivity) context2).a(v4.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        v4 v4Var = (v4) c1VarA2;
        kotlinx.coroutines.q2 q2Var = musicMVCardChooseView.f142824s1;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        LifecycleScope lifecycleScopeB3 = bVar.B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        musicMVCardChooseView.f142824s1 = kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new b1(v4Var, musicMVCardChooseView, null), 2, null);
        return oh5.f0.f319900a;
    }
}
