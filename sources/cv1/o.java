package cv1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EmojiVideoPlayTextureView f206418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(EmojiVideoPlayTextureView emojiVideoPlayTextureView) {
        super(1);
        this.f206418d = emojiVideoPlayTextureView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f206418d;
        m2.j(emojiVideoPlayTextureView.f93080h, "previewCallback: " + surfaceTexture, null);
        Surface surface = new Surface(surfaceTexture);
        emojiVideoPlayTextureView.f93089t = surface;
        h63.j jVar = emojiVideoPlayTextureView.f93084o;
        if (jVar == null || !emojiVideoPlayTextureView.f93087r) {
            emojiVideoPlayTextureView.E();
        } else {
            jVar.b(surface);
            if (emojiVideoPlayTextureView.f93092w) {
                h63.j jVar2 = emojiVideoPlayTextureView.f93084o;
                if (jVar2 != null) {
                    jVar2.n();
                }
            } else {
                emojiVideoPlayTextureView.f93093x = true;
                h63.j jVar3 = emojiVideoPlayTextureView.f93084o;
                if (jVar3 != null) {
                    jVar3.k(true);
                }
                h63.j jVar4 = emojiVideoPlayTextureView.f93084o;
                if (jVar4 != null) {
                    jVar4.n();
                }
            }
            emojiVideoPlayTextureView.f93092w = false;
        }
        return f0.f319900a;
    }
}
