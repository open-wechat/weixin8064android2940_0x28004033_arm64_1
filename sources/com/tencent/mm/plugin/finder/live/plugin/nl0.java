package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Rect;
import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nl0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107581d;

    /* renamed from: e */
    public final /* synthetic */ ul0 f107582e;

    /* renamed from: f */
    public final /* synthetic */ View f107583f;

    /* renamed from: g */
    public final /* synthetic */ Rect f107584g;

    /* renamed from: h */
    public final /* synthetic */ View f107585h;

    /* renamed from: i */
    public final /* synthetic */ View f107586i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl0(ul0 ul0Var, View view, Rect rect, View view2, View view3, Continuation continuation) {
        super(2, continuation);
        this.f107582e = ul0Var;
        this.f107583f = view;
        this.f107584g = rect;
        this.f107585h = view2;
        this.f107586i = view3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nl0(this.f107582e, this.f107583f, this.f107584g, this.f107585h, this.f107586i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nl0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02ca  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nl0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
