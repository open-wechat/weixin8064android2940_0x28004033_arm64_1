package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zb extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f109256d;

    /* renamed from: e */
    public final /* synthetic */ dc f109257e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f109258f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(dc dcVar, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.f109257e = dcVar;
        this.f109258f = bundle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zb(this.f109257e, this.f109258f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0106 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.zb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
