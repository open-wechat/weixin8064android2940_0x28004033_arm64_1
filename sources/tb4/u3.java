package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a4 f363332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(a4 a4Var) {
        super(0);
        this.f363332d = a4Var;
    }

    @Override // di5.a
    public Object invoke() {
        a4 a4Var = this.f363332d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(a4Var.f363026f.getContext());
        EditorPanelHolder editorPanelHolder = a4Var.f363026f;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.bpk, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return viewInflate;
    }
}
