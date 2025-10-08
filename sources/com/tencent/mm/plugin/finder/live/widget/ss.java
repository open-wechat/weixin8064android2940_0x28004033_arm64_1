package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.ur1;

/* loaded from: classes.dex */
public final class ss extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f113155d;

    /* renamed from: e, reason: collision with root package name */
    public Object f113156e;

    /* renamed from: f, reason: collision with root package name */
    public int f113157f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ur1 f113158g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zs f113159h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss(ur1 ur1Var, zs zsVar, Continuation continuation) {
        super(2, continuation);
        this.f113158g = ur1Var;
        this.f113159h = zsVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ss(this.f113158g, this.f113159h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ss) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ss.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
