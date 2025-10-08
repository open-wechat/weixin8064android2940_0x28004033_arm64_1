package fv1;

import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(CaptureEditorContainer captureEditorContainer) {
        super(0);
        this.f233821d = captureEditorContainer;
    }

    @Override // di5.a
    public Object invoke() {
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f233821d.f93155h;
        if (emojiVideoPlayTextureView != null) {
            emojiVideoPlayTextureView.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
