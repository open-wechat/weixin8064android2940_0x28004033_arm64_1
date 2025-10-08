package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ig extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f191493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191494e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f191493d = context;
        this.f191494e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ig(this.f191493d, this.f191494e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ig igVar = (ig) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        igVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_tab", 6);
        intent.putExtra("finder_username", this.f191494e);
        a1Var.t(this.f191493d, intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true));
        return oh5.f0.f319900a;
    }
}
