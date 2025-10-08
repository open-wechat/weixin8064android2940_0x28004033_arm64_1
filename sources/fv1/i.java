package fv1;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.sdk.platformtools.m2;
import vj.w9;

/* loaded from: classes10.dex */
public final class i implements w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233819a;

    public i(CaptureEditorContainer captureEditorContainer) {
        this.f233819a = captureEditorContainer;
    }

    @Override // vj.w9
    public void a(IEmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        CaptureEditorContainer captureEditorContainer = this.f233819a;
        m2.j(captureEditorContainer.f93151d, "[onSelectedEmoji] emojiInfo:%s", emojiInfo);
        vu1.c presenter = captureEditorContainer.getPresenter();
        if (presenter != null) {
            ((av1.v) presenter).b(emojiInfo, null);
        }
        onHide();
    }

    @Override // vj.w9
    public void onHide() {
        this.f233819a.a(false);
    }
}
