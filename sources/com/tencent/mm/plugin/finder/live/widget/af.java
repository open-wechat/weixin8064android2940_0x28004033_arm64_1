package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class af extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f111239d;

    /* renamed from: e */
    public Object f111240e;

    /* renamed from: f */
    public Object f111241f;

    /* renamed from: g */
    public Object f111242g;

    /* renamed from: h */
    public int f111243h;

    /* renamed from: i */
    public int f111244i;

    /* renamed from: m */
    public final /* synthetic */ jf f111245m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(jf jfVar, Continuation continuation) {
        super(2, continuation);
        this.f111245m = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new af(this.f111245m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((af) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03d3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.af.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
