package fv1;

import android.graphics.Matrix;
import com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView;

/* loaded from: classes10.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ TextEditorItemView f233814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(TextEditorItemView textEditorItemView) {
        super(2);
        this.f233814d = textEditorItemView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        TextEditorItemView textEditorItemView = this.f233814d;
        if (textEditorItemView.f93214d) {
            textEditorItemView.G.f270595g.set(m16);
            textEditorItemView.invalidate();
        }
        return oh5.f0.f319900a;
    }
}
