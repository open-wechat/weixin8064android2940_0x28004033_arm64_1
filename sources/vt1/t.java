package vt1;

import android.app.Activity;
import android.util.Range;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;

/* loaded from: classes10.dex */
public final class t extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Activity activity, EmojiEditorPreviewLayout previewLayout) {
        super(activity, previewLayout);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(previewLayout, "previewLayout");
    }

    @Override // vt1.s
    public rt1.a d() {
        this.f386021e = this.f386019c < 5000 ? new Range(500, Integer.valueOf(this.f386019c)) : new Range(500, 5000);
        int i16 = this.f386019c;
        this.f386053k = i16 < 5000 ? new Range(0, Integer.valueOf(this.f386019c)) : i16 < 8000 ? i16 - 5000 < 500 ? new Range(Integer.valueOf(this.f386019c - 500), Integer.valueOf(this.f386019c)) : new Range(5000, Integer.valueOf(this.f386019c)) : new Range(5000, 8000);
        g(true);
        return rt1.a.f349409e;
    }
}
