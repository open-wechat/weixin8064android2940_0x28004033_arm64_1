package com.tencent.mm.plugin.finder.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qs2;

/* loaded from: classes9.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qs2 f121297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f121298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f121299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f121300g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(qs2 qs2Var, String str, int i16, FinderCreateContactUI finderCreateContactUI, Continuation continuation) {
        super(2, continuation);
        this.f121297d = qs2Var;
        this.f121298e = str;
        this.f121299f = i16;
        this.f121300g = finderCreateContactUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c3(this.f121297d, this.f121298e, this.f121299f, this.f121300g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c3 c3Var = (c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String string = this.f121297d.getString(3);
        if (string != null) {
            String strA = FinderCreateContactUI.f120842x1.a(this.f121298e, this.f121299f);
            if (strA.length() > 0) {
                FinderCreateContactUI.K1.put(strA, string);
            }
        }
        a3 a3Var = FinderCreateContactUI.f120842x1;
        this.f121300g.X6(string);
        return oh5.f0.f319900a;
    }
}
