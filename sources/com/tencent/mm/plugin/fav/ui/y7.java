package com.tencent.mm.plugin.fav.ui;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f95945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a02.a f95947f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f95948g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f95949h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(p8 p8Var, int i16, a02.a aVar, String str, int i17, Continuation continuation) {
        super(2, continuation);
        this.f95945d = p8Var;
        this.f95946e = i16;
        this.f95947f = aVar;
        this.f95948g = str;
        this.f95949h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y7(this.f95945d, this.f95946e, this.f95947f, this.f95948g, this.f95949h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y7 y7Var = (y7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p8 p8Var = this.f95945d;
        List list = p8Var.f95654e;
        a02.a aVar2 = this.f95947f;
        int i16 = this.f95946e;
        list.set(i16, aVar2);
        StringBuilder sb6 = new StringBuilder("[editTag] newName = ");
        sb6.append(this.f95948g);
        sb6.append(", position = ");
        int i17 = this.f95949h;
        sb6.append(i17);
        sb6.append(", index = ");
        sb6.append(i16);
        String string = sb6.toString();
        int i18 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", string, null);
        p8Var.notifyItemChanged(i17);
        return oh5.f0.f319900a;
    }
}
