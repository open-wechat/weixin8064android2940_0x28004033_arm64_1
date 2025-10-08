package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f111810d;

    /* renamed from: e, reason: collision with root package name */
    public Object f111811e;

    /* renamed from: f, reason: collision with root package name */
    public Object f111812f;

    /* renamed from: g, reason: collision with root package name */
    public Object f111813g;

    /* renamed from: h, reason: collision with root package name */
    public int f111814h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ LinkedList f111815i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f111816m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f111817n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(LinkedList linkedList, long j16, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f111815i = linkedList;
        this.f111816m = j16;
        this.f111817n = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fj(this.f111815i, this.f111816m, this.f111817n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:16:0x0074). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0071 -> B:16:0x0074). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f111814h
            r2 = 0
            java.lang.String r3 = "FinderLiveGiftPlayPagWidget"
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 != r4) goto L1d
            long r5 = r13.f111810d
            java.lang.Object r1 = r13.f111813g
            wq4.sl6 r1 = (wq4.sl6) r1
            java.lang.Object r7 = r13.f111812f
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r13.f111811e
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r13
            goto L74
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.LinkedList r14 = r13.f111815i
            java.util.Iterator r14 = r14.iterator()
            long r5 = r13.f111816m
            java.lang.Object r1 = r13.f111817n
            r7 = r14
            r8 = r1
            r14 = r13
        L35:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r7.next()
            wq4.sl6 r1 = (wq4.sl6) r1
            r9 = 0
            long r9 = r1.getLong(r9)
            long r11 = nt0.kc.c()
            long r11 = r11 - r5
            long r9 = r9 - r11
            r11 = 0
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 <= 0) goto L74
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "doVibrate delay:"
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r11, r2)
            r14.f111811e = r8
            r14.f111812f = r7
            r14.f111813g = r1
            r14.f111810d = r5
            r14.f111814h = r4
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r9, r14)
            if (r9 != r0) goto L74
            return r0
        L74:
            long r9 = r1.getLong(r4)
            r11 = 10
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L7f
            goto L83
        L7f:
            long r11 = r1.getLong(r4)
        L83:
            boolean r1 = r8 instanceof android.os.Vibrator
            if (r1 == 0) goto L35
            java.lang.String r1 = "doVibrate"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r9 = 26
            if (r1 < r9) goto L9f
            r1 = r8
            android.os.Vibrator r1 = (android.os.Vibrator) r1
            r9 = 255(0xff, float:3.57E-43)
            android.os.VibrationEffect r9 = android.os.VibrationEffect.createOneShot(r11, r9)
            r1.vibrate(r9)
            goto L35
        L9f:
            r1 = r8
            android.os.Vibrator r1 = (android.os.Vibrator) r1
            r1.vibrate(r11)
            goto L35
        La6:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.fj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
