package xb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f422250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar) {
        super(0);
        this.f422250d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f422250d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(sVar.f422252f.getContext());
        EditorPanelHolder editorPanelHolder = sVar.f422252f;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.d48, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        viewInflate.setOnClickListener(p.f422249d);
        return (ViewGroup) viewInflate;
    }
}
