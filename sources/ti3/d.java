package ti3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ui3.y;

/* loaded from: classes10.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f364766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f364766d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("audioPanel create shouldUseMusicPanelV2=");
        e eVar = this.f364766d;
        sb6.append(eVar.f364769f);
        m2.j("MicroMsg.EditAddMusicPlugin", sb6.toString(), null);
        boolean z16 = eVar.f364769f;
        ViewGroup viewGroup = eVar.f364767d;
        if (!z16) {
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(R.id.pvl);
            viewStub.setLayoutResource(R.layout.ddk);
            View viewFindViewById = viewStub.inflate().findViewById(R.id.pvm);
            o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView");
            EditorAudioView editorAudioView = (EditorAudioView) viewFindViewById;
            editorAudioView.setVisibility(8);
            return editorAudioView;
        }
        int i16 = (nk.b(viewGroup.getContext()).y * 3) / 4;
        e0 e0Var = new e0();
        e0Var.f292774d = -1.0f;
        Context context = viewGroup.getContext();
        o.f(context, "getContext(...)");
        rj3.b bVar = new rj3.b(context, i16);
        bVar.f311876m = new c(e0Var, i16, eVar);
        Bundle bundle = new Bundle();
        bundle.putFloat("PARAM_1_FLOAT", i16);
        eVar.f364768e.l(y.f373265z1, bundle);
        return bVar;
    }
}
