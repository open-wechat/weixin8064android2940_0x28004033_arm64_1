package ut1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;

/* loaded from: classes3.dex */
public final class u extends x {

    /* renamed from: a, reason: collision with root package name */
    public static final u f375627a = new u();

    public u() {
        super(null);
    }

    @Override // ut1.x
    public void a(EmojiEditorEditableText editText, int i16) {
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setTextBackground(i16);
        if (i16 == -1) {
            editText.setTextColor(-16777216);
        } else {
            editText.setTextColor(-1);
        }
        editText.f92099i = 0.0f;
        editText.f92100m = 0;
    }

    @Override // ut1.x
    public int b() {
        return R.raw.icons_filled_text_style_background;
    }
}
