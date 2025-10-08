package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107878d;

    /* renamed from: e, reason: collision with root package name */
    public int f107879e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f107880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nr f107881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f107882h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f107883i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f107884m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f107885n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq(nr nrVar, String str, String str2, boolean z16, long j16, Continuation continuation) {
        super(2, continuation);
        this.f107881g = nrVar;
        this.f107882h = str;
        this.f107883i = str2;
        this.f107884m = z16;
        this.f107885n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        pq pqVar = new pq(this.f107881g, this.f107882h, this.f107883i, this.f107884m, this.f107885n, continuation);
        pqVar.f107880f = obj;
        return pqVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0b00  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0b04  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0b1b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0b1f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0c25  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0e0c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r66) throws org.json.JSONException, android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 3628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.pq.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
