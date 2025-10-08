package av1;

import android.content.res.Resources;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import oh5.f0;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v vVar) {
        super(0);
        this.f9581d = vVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        v vVar = this.f9581d;
        if (vVar.f9598h && vVar.f9599i) {
            vu1.d dVar = vVar.f9592b;
            EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
            if (f93155h != null) {
                f93155h.setRemoveBackground(vVar.f9601k);
            }
            EmojiVideoPlayTextureView f93155h2 = dVar.getF93155h();
            if (f93155h2 != null) {
                f93155h2.setSticker(vVar.f9603m.f439724e);
            }
            CaptureEditorContainer captureEditorContainer = (CaptureEditorContainer) dVar;
            EmojiVideoPlayTextureView emojiVideoPlayTextureView = captureEditorContainer.f93155h;
            if (emojiVideoPlayTextureView != null) {
                emojiVideoPlayTextureView.setAlpha(1.0f);
            }
            EmojiCaptureReporter emojiCaptureReporter = captureEditorContainer.f93153f;
            if (emojiCaptureReporter == null) {
                kotlin.jvm.internal.o.o("reporter");
                throw null;
            }
            emojiCaptureReporter.f93044g = System.currentTimeMillis();
            cv1.m mVar = (cv1.m) vVar.f9593c;
            EmojiCaptureUI emojiCaptureUI = mVar.f206415b;
            m2.j(emojiCaptureUI.f93064e, "onEditorPrepared", null);
            if (emojiCaptureUI.f93069m == 2) {
                CaptureEditorContainer captureEditorContainer2 = emojiCaptureUI.f93066g;
                if (captureEditorContainer2 != null) {
                    captureEditorContainer2.setAlpha(1.0f);
                }
                CaptureContainer captureContainer = emojiCaptureUI.f93065f;
                if (captureContainer != null) {
                    captureContainer.setVisibility(8);
                }
                mVar.b();
                emojiCaptureUI.f93069m = 1;
            }
            v.a(vVar, vVar.f9596f, vVar.f9597g, true);
            yu1.b bVar = vVar.f9603m;
            EmojiInfo emojiInfo = bVar.f439728i;
            if (emojiInfo != null) {
                vVar.b(emojiInfo, bVar.f439729j);
            }
            vVar.f9599i = false;
            vVar.f9598h = false;
        }
        return f0.f319900a;
    }
}
