package ut1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;

/* loaded from: classes10.dex */
public final class i extends k {

    /* renamed from: b */
    public static final i f375593b = new i();

    public i() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        return a.a(EmojiEditorClipView.H, rect.left, rect.top, i16, i17, i18);
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        rect.set(ji5.p.f(rect.left + i16, view.getPaddingLeft(), rect.right - i18), ji5.p.f(rect.top + i17, view.getPaddingTop(), rect.bottom - i18), rect.right, rect.bottom);
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int iMin = Math.min(rect.right - view.getPaddingLeft(), rect.bottom - view.getPaddingTop());
        int i19 = Math.abs(i16) > Math.abs(i17) ? -i16 : -i17;
        int i26 = rect.left - i19;
        int i27 = rect.right;
        int iF = ji5.p.f(i26, i27 - iMin, i27 - i18);
        int i28 = rect.top - i19;
        int i29 = rect.bottom;
        rect.set(iF, ji5.p.f(i28, i29 - iMin, i29 - i18), rect.right, rect.bottom);
    }
}
