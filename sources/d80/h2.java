package d80;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import wq4.e16;

@cv4.b
/* loaded from: classes13.dex */
public final class h2 extends bv4.w implements e80.b1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f208868d = "MicroMsg.StickerEditorFeatureService";

    public e80.a1 aa(Context context, e16 e16Var, e80.i1 i1Var) {
        if (context == null || e16Var == null || i1Var == null) {
            return null;
        }
        StickerEditorContainer stickerEditorContainer = new StickerEditorContainer(context, null);
        stickerEditorContainer.k(e16Var, i1Var);
        return stickerEditorContainer;
    }
}
