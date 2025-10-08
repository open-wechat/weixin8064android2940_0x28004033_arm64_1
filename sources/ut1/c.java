package ut1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;

/* loaded from: classes10.dex */
public final class c extends k {

    /* renamed from: b */
    public static final c f375570b = new c();

    public c() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        return a.a(EmojiEditorClipView.H, rect.left, rect.bottom, i16, i17, i18);
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int iF = ji5.p.f(rect.left + i16, view.getPaddingLeft(), rect.right - i18);
        int i19 = rect.top;
        rect.set(iF, i19, rect.right, ji5.p.f(rect.bottom + i17, i18 + i19, view.getHeight() - view.getPaddingBottom()));
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int iMin = Math.min(rect.right - view.getPaddingLeft(), (view.getHeight() - view.getPaddingBottom()) - rect.top);
        if (Math.abs(i16) > Math.abs(i17)) {
            i17 = -i16;
        }
        int i19 = rect.left - i17;
        int i26 = rect.right;
        int iF = ji5.p.f(i19, i26 - iMin, i26 - i18);
        int i27 = rect.top;
        rect.set(iF, i27, rect.right, ji5.p.f(rect.bottom + i17, i18 + i27, iMin + i27));
    }
}
