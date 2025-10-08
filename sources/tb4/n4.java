package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p4 f363232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(p4 p4Var) {
        super(0);
        this.f363232d = p4Var;
    }

    @Override // di5.a
    public Object invoke() {
        p4 p4Var = this.f363232d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(p4Var.f363261f.getContext());
        EditorPanelHolder editorPanelHolder = p4Var.f363261f;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.d49, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return (ViewGroup) viewInflate;
    }
}
