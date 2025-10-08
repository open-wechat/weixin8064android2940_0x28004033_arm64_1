package d80;

import android.content.Context;

@cv4.b
/* loaded from: classes7.dex */
public final class f extends bv4.w implements qc0.r {

    /* renamed from: d, reason: collision with root package name */
    public final e f208858d = new e(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordVideo.CameraEditorReportFeatureService", "onAccountInitialized", null);
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Fa(this.f208858d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordVideo.CameraEditorReportFeatureService", "onAccountReleased", null);
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Sa(this.f208858d);
    }
}
