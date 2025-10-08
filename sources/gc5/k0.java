package gc5;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import com.tencent.mm.plugin.scanner.model.t2;

/* loaded from: classes13.dex */
public final class k0 implements hc5.a {

    /* renamed from: a */
    public static final k0 f237390a = new k0();

    /* renamed from: b */
    public static final oh5.g f237391b = oh5.h.a(j0.f237388d);

    /* renamed from: c */
    public static final oh5.g f237392c = oh5.h.a(i0.f237385d);

    @Override // hc5.a
    public void a(long j16, com.tencent.wechat.aff.iam_scan.h0 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        h().a(j16, reason);
    }

    @Override // hc5.a
    public void b(long j16, int i16, t2 sessionInfo, hc5.b decodeCallBack) {
        kotlin.jvm.internal.o.g(sessionInfo, "sessionInfo");
        kotlin.jvm.internal.o.g(decodeCallBack, "decodeCallBack");
        h().b(j16, i16, sessionInfo, decodeCallBack);
    }

    @Override // hc5.a
    public void c(lc5.e reporter) {
        kotlin.jvm.internal.o.g(reporter, "reporter");
        h().c(reporter);
    }

    @Override // hc5.a
    public int d() {
        return h().d();
    }

    @Override // hc5.a
    public void e(Context context, b0 decoderConfig) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(decoderConfig, "decoderConfig");
        h().e(context, decoderConfig);
    }

    @Override // hc5.a
    public void f(byte[] previewData, Point resolution, int i16, int i17, Rect cameraRect, Rect cameraRotateRect) {
        kotlin.jvm.internal.o.g(previewData, "previewData");
        kotlin.jvm.internal.o.g(resolution, "resolution");
        kotlin.jvm.internal.o.g(cameraRect, "cameraRect");
        kotlin.jvm.internal.o.g(cameraRotateRect, "cameraRotateRect");
        h().f(previewData, resolution, i16, i17, cameraRect, cameraRotateRect);
    }

    @Override // hc5.a
    public void g(wn3.e eVar) {
        h().g(eVar);
    }

    public final hc5.a h() {
        return (hc5.a) ((oh5.n) f237392c).getValue();
    }

    @Override // hc5.a
    public void release() {
        h().release();
    }
}
