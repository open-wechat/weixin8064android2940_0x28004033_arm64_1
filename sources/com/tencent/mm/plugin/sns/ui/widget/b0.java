package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f161230d;

    /* renamed from: e, reason: collision with root package name */
    public Object f161231e;

    /* renamed from: f, reason: collision with root package name */
    public int f161232f;

    /* renamed from: g, reason: collision with root package name */
    public int f161233g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161234h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f161235i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f161236m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, long j16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f161234h = snsAdBreakFrameVideoView;
        this.f161235i = j16;
        this.f161236m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        b0 b0Var = new b0(this.f161234h, this.f161235i, this.f161236m, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        return b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        Object objInvokeSuspend = ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2");
        return objInvokeSuspend;
    }

    /* JADX WARN: Path cross not found for [B:43:0x00ca, B:46:0x00d5], limit reached: 88 */
    /* JADX WARN: Path cross not found for [B:60:0x0103, B:63:0x010e], limit reached: 88 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2 A[PHI: r0 r5
  0x00c2: PHI (r0v11 int) = (r0v10 int), (r0v13 int) binds: [B:40:0x00c0, B:55:0x00f1] A[DONT_GENERATE, DONT_INLINE]
  0x00c2: PHI (r5v10 com.tencent.mm.plugin.sns.ui.widget.b0) = (r5v9 com.tencent.mm.plugin.sns.ui.widget.b0), (r5v11 com.tencent.mm.plugin.sns.ui.widget.b0) binds: [B:40:0x00c0, B:55:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb A[PHI: r0 r5
  0x00fb: PHI (r0v21 int) = (r0v9 int), (r0v23 int) binds: [B:57:0x00f9, B:72:0x012a] A[DONT_GENERATE, DONT_INLINE]
  0x00fb: PHI (r5v13 com.tencent.mm.plugin.sns.ui.widget.b0) = (r5v8 com.tencent.mm.plugin.sns.ui.widget.b0), (r5v14 com.tencent.mm.plugin.sns.ui.widget.b0) binds: [B:57:0x00f9, B:72:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0135  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ef -> B:54:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0128 -> B:71:0x0129). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
