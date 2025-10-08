package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ab extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111231d;

    /* renamed from: e, reason: collision with root package name */
    public int f111232e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f111233f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jb f111234g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(jb jbVar, Continuation continuation) {
        super(2, continuation);
        this.f111234g = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ab abVar = new ab(this.f111234g, continuation);
        abVar.f111233f = obj;
        return abVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ab) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ab.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
