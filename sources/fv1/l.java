package fv1;

import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233822d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CaptureEditorContainer captureEditorContainer) {
        super(0);
        this.f233822d = captureEditorContainer;
    }

    @Override // di5.a
    public Object invoke() {
        CaptureEditorContainer captureEditorContainer = this.f233822d;
        ah0.v.V(new k(captureEditorContainer));
        di5.a aVar = captureEditorContainer.C;
        if (aVar != null) {
            aVar.invoke();
        }
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = captureEditorContainer.f93155h;
        if (emojiVideoPlayTextureView != null) {
            emojiVideoPlayTextureView.setOnDrawCallback(null);
        }
        return oh5.f0.f319900a;
    }
}
