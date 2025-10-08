package dc4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f210021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar) {
        super(0);
        this.f210021d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f210021d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(pVar.f210048g.getContext());
        EditorPanelHolder editorPanelHolder = pVar.f210048g;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.bnz, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return (ViewGroup) viewInflate;
    }
}
