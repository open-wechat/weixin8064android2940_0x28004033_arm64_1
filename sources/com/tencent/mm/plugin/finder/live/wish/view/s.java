package com.tencent.mm.plugin.finder.live.wish.view;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f113871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f113872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m82.h hVar, Continuation continuation, w wVar) {
        super(2, continuation);
        this.f113871d = hVar;
        this.f113872e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f113871d, continuation, this.f113872e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f113871d).f303333b).f303331a;
        if (jVar != null) {
            m2.j("GiftWallViewHelper", "[refreshData] errCode = " + jVar.f23798f, null);
        }
        this.f113872e.i();
        return f0.f319900a;
    }
}
