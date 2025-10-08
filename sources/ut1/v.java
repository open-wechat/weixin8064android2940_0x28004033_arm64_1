package ut1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;

/* loaded from: classes3.dex */
public final class v extends x {

    /* renamed from: a, reason: collision with root package name */
    public static final v f375628a = new v();

    public v() {
        super(null);
    }

    @Override // ut1.x
    public void a(EmojiEditorEditableText editText, int i16) {
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setTextBackground(0);
        editText.setTextColor(i16);
        editText.f92099i = 0.0f;
        editText.f92100m = 0;
    }

    @Override // ut1.x
    public int b() {
        return R.raw.icons_filled_text_style_fill;
    }
}
