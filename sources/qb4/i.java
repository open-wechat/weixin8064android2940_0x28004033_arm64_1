package qb4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f335304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(0);
        this.f335304d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("audioPanel create shouldUseMusicPanelV2=");
        k kVar = this.f335304d;
        sb6.append(kVar.f335313g);
        m2.j("MicroMsg.EditAddMusicPlugin", sb6.toString(), null);
        boolean z16 = kVar.f335313g;
        ViewGroup viewGroup = kVar.f335312f;
        if (z16) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            return new wj3.a(context, 0, 2, null);
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(R.id.pvl);
        viewStub.setLayoutResource(R.layout.ddk);
        View viewFindViewById = viewStub.inflate().findViewById(R.id.pvm);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView");
        EditorAudioView editorAudioView = (EditorAudioView) viewFindViewById;
        editorAudioView.setVisibility(8);
        return editorAudioView;
    }
}
