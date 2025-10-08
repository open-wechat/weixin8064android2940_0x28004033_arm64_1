package ev1;

import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(CaptureContainer captureContainer) {
        super(1);
        this.f224192d = captureContainer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CaptureContainer captureContainer = this.f224192d;
        captureContainer.f93117y.getClass();
        ah0.v.V(new u(ln0.c.a(), captureContainer));
        EditorStickerView editorStickerView = captureContainer.f93106n;
        editorStickerView.getClass();
        ah0.v.T(200L, new e0(editorStickerView));
        if (!zBooleanValue) {
            EmojiCaptureReporter.c(9, 1);
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markCameraOpenFailed", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1012L, 3L, 1L);
            if (captureContainer.c()) {
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markCpuCropPreviewFailed", null);
                g0Var.B(1012L, 9L, 1L);
            } else {
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markGpuCropPreviewFailed", null);
                g0Var.B(1012L, 8L, 1L);
            }
        }
        if (captureContainer.c()) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markCpuCropPreview", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1012L, 7L, 1L);
        } else {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markGpuCropPreview", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1012L, 6L, 1L);
        }
        return oh5.f0.f319900a;
    }
}
