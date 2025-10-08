package dc4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f210101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var) {
        super(0);
        this.f210101d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        a1 a1Var = this.f210101d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(a1Var.f209972f.getContext());
        EditorPanelHolder editorPanelHolder = a1Var.f209972f;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.d49, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return (ViewGroup) viewInflate;
    }
}
