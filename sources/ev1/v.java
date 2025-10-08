package ev1;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureDecoration;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EmojiEditorItemView;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CaptureDecoration f224198d;

    /* renamed from: e */
    public final /* synthetic */ EmojiInfo f224199e;

    public v(CaptureDecoration captureDecoration, EmojiInfo emojiInfo) {
        this.f224198d = captureDecoration;
        this.f224199e = emojiInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f16;
        float f17;
        CaptureDecoration captureDecoration = this.f224198d;
        if (captureDecoration.f93123z != null) {
            return;
        }
        EditorItemContainer editorItemContainer = captureDecoration.f93119v;
        RectF validRect = editorItemContainer.getValidRect();
        Context context = captureDecoration.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EmojiEditorItemView emojiEditorItemView = new EmojiEditorItemView(context);
        emojiEditorItemView.setEmojiInfo(this.f224199e);
        emojiEditorItemView.resume();
        captureDecoration.f93123z = emojiEditorItemView;
        editorItemContainer.getClass();
        editorItemContainer.c(new fv1.y(editorItemContainer, emojiEditorItemView, null));
        Drawable drawable = emojiEditorItemView.getDrawable();
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float fWidth = validRect.width();
            float fHeight = validRect.height();
            if (intrinsicWidth > intrinsicHeight) {
                f17 = fWidth / 3;
                f16 = (intrinsicHeight * f17) / intrinsicWidth;
            } else {
                f16 = fHeight / 3;
                f17 = (intrinsicWidth * f16) / intrinsicHeight;
            }
            float f18 = validRect.right;
            float f19 = validRect.bottom;
            emojiEditorItemView.getTouchMatrix().setPolyToPoly(new float[]{0.0f, 0.0f, intrinsicWidth, intrinsicHeight}, 0, new float[]{f18 - f17, f19 - f16, f18, f19}, 0, 2);
            float f26 = (-captureDecoration.getContext().getResources().getDimension(R.dimen.vc)) / 2;
            emojiEditorItemView.getTouchMatrix().postTranslate(f26, f26);
        }
    }
}
