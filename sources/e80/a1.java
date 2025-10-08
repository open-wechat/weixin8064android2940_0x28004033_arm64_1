package e80;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;

/* loaded from: classes13.dex */
public interface a1 {
    static /* synthetic */ void a(a1 a1Var, i1 i1Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateSticker");
        }
        if ((i16 & 1) != 0) {
            i1Var = null;
        }
        ((StickerEditorContainer) a1Var).f(i1Var);
    }
}
