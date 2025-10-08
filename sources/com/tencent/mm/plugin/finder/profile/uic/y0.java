package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import kotlin.coroutines.Continuation;
import wq4.d61;

/* loaded from: classes2.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d61 f117497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117498f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, d61 d61Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f117496d = finderProfileAllLayoutUIC;
        this.f117497e = d61Var;
        this.f117498f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f117496d, this.f117497e, this.f117498f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
