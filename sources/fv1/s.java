package fv1;

import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EditorChangeTextView f233829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(EditorChangeTextView editorChangeTextView) {
        super(1);
        this.f233829d = editorChangeTextView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = cv1.n.f206416a[iIntValue];
        EditorChangeTextView editorChangeTextView = this.f233829d;
        editorChangeTextView.f93176r = i16;
        int i17 = cv1.n.f206417b[iIntValue];
        editorChangeTextView.f93173o.setTextColor(i16);
        return oh5.f0.f319900a;
    }
}
