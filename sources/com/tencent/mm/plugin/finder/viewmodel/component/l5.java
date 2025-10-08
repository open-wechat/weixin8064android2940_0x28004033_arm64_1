package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.ui.FinderCreateContactUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qs2;

/* loaded from: classes9.dex */
public final class l5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qs2 f126977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f126978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f126979f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s5 f126980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(qs2 qs2Var, String str, int i16, s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f126977d = qs2Var;
        this.f126978e = str;
        this.f126979f = i16;
        this.f126980g = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l5(this.f126977d, this.f126978e, this.f126979f, this.f126980g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l5 l5Var = (l5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String string = this.f126977d.getString(3);
        if (string != null) {
            String strA = FinderCreateContactUI.f120842x1.a(this.f126978e, this.f126979f);
            if (strA.length() > 0) {
                FinderCreateContactUI.K1.put(strA, string);
            }
            this.f126980g.M3(string);
        }
        return oh5.f0.f319900a;
    }
}
