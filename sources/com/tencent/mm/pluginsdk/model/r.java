package com.tencent.mm.pluginsdk.model;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f179138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f179139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f179139e = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f179139e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004d A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
