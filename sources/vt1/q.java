package vt1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import oh5.f0;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f386047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar) {
        super(2);
        this.f386047d = sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        s sVar = this.f386047d;
        EmojiEditorTrimView emojiEditorTrimView = sVar.f386050h;
        if (emojiEditorTrimView != null) {
            emojiEditorTrimView.post(new p(sVar, jLongValue, bitmap));
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("trimView");
        throw null;
    }
}
