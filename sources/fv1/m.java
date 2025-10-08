package fv1;

import android.os.SystemClock;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class m implements r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233823d;

    public m(CaptureEditorContainer captureEditorContainer) {
        this.f233823d = captureEditorContainer;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        CaptureEditorContainer captureEditorContainer = this.f233823d;
        String str = captureEditorContainer.f93151d;
        StringBuilder sb6 = new StringBuilder("onCompletion cost ");
        long startTick = captureEditorContainer.getStartTick();
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - startTick);
        sb6.append("ms");
        m2.j(str, sb6.toString(), null);
        captureEditorContainer.setStartTick(SystemClock.elapsedRealtime());
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = captureEditorContainer.f93155h;
        if (emojiVideoPlayTextureView != null) {
            emojiVideoPlayTextureView.f93088s = true;
            h63.j jVar = emojiVideoPlayTextureView.f93084o;
            if (jVar != null) {
                jVar.i((int) 0.0d, true);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        CaptureEditorContainer captureEditorContainer = this.f233823d;
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = captureEditorContainer.f93155h;
        if (emojiVideoPlayTextureView != null) {
            emojiVideoPlayTextureView.setOnDrawCallback(new l(captureEditorContainer));
        }
        boolean z16 = x8.f182599a;
        captureEditorContainer.setStartTick(SystemClock.elapsedRealtime());
        EmojiVideoPlayTextureView emojiVideoPlayTextureView2 = captureEditorContainer.f93155h;
        if (emojiVideoPlayTextureView2 != null) {
            emojiVideoPlayTextureView2.start();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
