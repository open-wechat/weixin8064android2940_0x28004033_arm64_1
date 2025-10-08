package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112910d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112911e;

    /* renamed from: f, reason: collision with root package name */
    public Object f112912f;

    /* renamed from: g, reason: collision with root package name */
    public Object f112913g;

    /* renamed from: h, reason: collision with root package name */
    public int f112914h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f112915i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ re f112916m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(Context context, re reVar, Continuation continuation) {
        super(2, continuation);
        this.f112915i = context;
        this.f112916m = reVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qe(this.f112915i, this.f112916m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.qe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
