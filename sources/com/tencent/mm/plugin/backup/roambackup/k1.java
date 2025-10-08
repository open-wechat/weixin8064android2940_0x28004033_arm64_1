package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f87217d;

    /* renamed from: e, reason: collision with root package name */
    public Object f87218e;

    /* renamed from: f, reason: collision with root package name */
    public Object f87219f;

    /* renamed from: g, reason: collision with root package name */
    public int f87220g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o1 f87221h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f87222i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f87223m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(o1 o1Var, Map map, Context context, Continuation continuation) {
        super(2, continuation);
        this.f87221h = o1Var;
        this.f87222i = map;
        this.f87223m = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f87221h, this.f87222i, this.f87223m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
