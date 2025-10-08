package ut1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;

/* loaded from: classes10.dex */
public final class d extends k {

    /* renamed from: b */
    public static final d f375580b = new d();

    public d() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        return a.a(EmojiEditorClipView.H, rect.right, rect.bottom, i16, i17, i18);
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int i19 = rect.left;
        rect.set(i19, rect.top, ji5.p.f(rect.right + i16, i19 + i18, view.getWidth() - view.getPaddingRight()), ji5.p.f(rect.bottom + i17, rect.top + i18, view.getHeight() - view.getPaddingBottom()));
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int iMin = Math.min((view.getWidth() - view.getPaddingRight()) - rect.left, (view.getHeight() - view.getPaddingBottom()) - rect.top);
        if (Math.abs(i16) <= Math.abs(i17)) {
            i16 = i17;
        }
        int i19 = rect.left;
        int i26 = rect.top;
        int iF = ji5.p.f(rect.right + i16, i19 + i18, i19 + iMin);
        int i27 = rect.bottom + i16;
        int i28 = rect.top;
        rect.set(i19, i26, iF, ji5.p.f(i27, i18 + i28, i28 + iMin));
    }
}
