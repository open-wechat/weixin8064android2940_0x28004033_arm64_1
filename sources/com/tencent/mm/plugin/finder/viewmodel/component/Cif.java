package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* renamed from: com.tencent.mm.plugin.finder.viewmodel.component.if, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cif extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f126665d;

    /* renamed from: e, reason: collision with root package name */
    public Object f126666e;

    /* renamed from: f, reason: collision with root package name */
    public int f126667f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f126668g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f126669h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ jf f126670i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(boolean z16, jf jfVar, Continuation continuation) {
        super(2, continuation);
        this.f126669h = z16;
        this.f126670i = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        Cif cif = new Cif(this.f126669h, this.f126670i, continuation);
        cif.f126668g = obj;
        return cif;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((Cif) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0151  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0124 -> B:44:0x0127). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.Cif.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
