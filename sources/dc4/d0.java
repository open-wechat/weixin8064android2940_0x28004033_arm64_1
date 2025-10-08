package dc4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f209995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(0);
        this.f209995d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f209995d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(f0Var.f210002f.getContext());
        EditorPanelHolder editorPanelHolder = f0Var.f210002f;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.d48, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        viewInflate.setOnClickListener(c0.f209991d);
        return (ViewGroup) viewInflate;
    }
}
