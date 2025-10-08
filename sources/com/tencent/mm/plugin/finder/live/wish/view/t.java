package com.tencent.mm.plugin.finder.live.wish.view;

import android.content.res.Resources;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f113873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f113874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaxHeightWxRecyclerView f113875f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xb5.t f113876g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m82.h hVar, Continuation continuation, w wVar, MaxHeightWxRecyclerView maxHeightWxRecyclerView, xb5.t tVar) {
        super(2, continuation);
        this.f113873d = hVar;
        this.f113874e = wVar;
        this.f113875f = maxHeightWxRecyclerView;
        this.f113876g = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f113873d, continuation, this.f113874e, this.f113875f, this.f113876g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.wish.view.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
