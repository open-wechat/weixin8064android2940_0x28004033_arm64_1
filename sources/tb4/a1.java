package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f363023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var) {
        super(0);
        this.f363023d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f363023d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(c1Var.f363044d.getContext());
        EditorPanelHolder editorPanelHolder = c1Var.f363044d;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.a5k, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return viewInflate;
    }
}
