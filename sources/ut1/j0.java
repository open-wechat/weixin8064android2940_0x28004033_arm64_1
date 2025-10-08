package ut1;

import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;

/* loaded from: classes10.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorTrimView f375596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f375597e;

    public j0(EmojiEditorTrimView emojiEditorTrimView, int i16) {
        this.f375596d = emojiEditorTrimView;
        this.f375597e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f375596d.H.a1(this.f375597e, 0, null);
    }
}
