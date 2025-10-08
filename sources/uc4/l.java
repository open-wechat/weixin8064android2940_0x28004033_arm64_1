package uc4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f372128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f372128d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f372128d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(nVar.f372131a.getContext());
        EditorPanelHolder editorPanelHolder = nVar.f372131a;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.a5q, (ViewGroup) editorPanelHolder, false);
        kotlin.jvm.internal.o.d(viewInflate);
        EditorPanelHolder.k(editorPanelHolder, viewInflate, null, 2, null);
        return viewInflate;
    }
}
