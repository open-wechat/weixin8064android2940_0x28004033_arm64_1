package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(EditorInputView editorInputView) {
        super(1);
        this.f262229d = editorInputView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        EditorInputView editorInputView = this.f262229d;
        editorInputView.setSelectedIndex(iIntValue);
        editorInputView.g();
        return oh5.f0.f319900a;
    }
}
