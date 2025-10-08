package ut1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;

/* loaded from: classes10.dex */
public final class j extends k {

    /* renamed from: b */
    public static final j f375595b = new j();

    public j() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        return a.a(EmojiEditorClipView.H, rect.right, rect.top, i16, i17, i18);
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        rect.set(rect.left, ji5.p.f(rect.top + i17, view.getPaddingTop(), rect.bottom - i18), ji5.p.f(rect.right + i16, rect.left + i18, view.getWidth() - view.getPaddingRight()), rect.bottom);
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int iMin = Math.min((view.getWidth() - view.getPaddingRight()) - rect.left, rect.bottom - view.getPaddingTop());
        if (Math.abs(i16) <= Math.abs(i17)) {
            i16 = -i17;
        }
        int i19 = rect.left;
        int i26 = rect.top - i16;
        int i27 = rect.bottom;
        int iF = ji5.p.f(i26, i27 - iMin, i27 - i18);
        int i28 = rect.right + i16;
        int i29 = rect.left;
        rect.set(i19, iF, ji5.p.f(i28, i18 + i29, i29 + iMin), rect.bottom);
    }
}
