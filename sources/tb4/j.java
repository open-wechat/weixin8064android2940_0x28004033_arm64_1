package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f363139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar) {
        super(0);
        this.f363139d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f363139d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(nVar.f363200g.getContext());
        EditorPanelHolder editorPanelHolder = nVar.f363200g;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.bnz, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return (ViewGroup) viewInflate;
    }
}
