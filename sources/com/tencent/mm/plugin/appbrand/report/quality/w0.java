package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.plugin.appbrand.page.h7;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes8.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f83288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f83289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f83290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h7 f83291g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f83292h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f83293i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(q2 q2Var, b1 b1Var, h7 h7Var, long j16, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f83289e = q2Var;
        this.f83290f = b1Var;
        this.f83291g = h7Var;
        this.f83292h = j16;
        this.f83293i = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f83289e, this.f83290f, this.f83291g, this.f83292h, this.f83293i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:7:0x0016, B:11:0x0023, B:23:0x0062, B:25:0x0066, B:30:0x0074, B:12:0x0029, B:20:0x0046, B:15:0x0030, B:17:0x0034), top: B:47:0x000e }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.quality.w0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
