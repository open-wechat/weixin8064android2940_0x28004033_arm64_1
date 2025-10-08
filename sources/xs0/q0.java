package xs0;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import java.util.Map;

/* loaded from: classes6.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(b2 b2Var) {
        super(0);
        this.f427439d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        vs0.a aVar = vs0.a.f385694o;
        b2 b2Var = this.f427439d;
        Integer num = (Integer) ((Map) b2Var.H.getValue()).get(aVar);
        int iIntValue = num != null ? num.intValue() : 0;
        kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
        rj3.d dVar = new rj3.d(b2Var.getContext(), (TemplateClipMusicPickerComponentLayout) ((ks0.e) ((os0.f) b2Var.G.getValue())).f293858j.getValue(), b2.B3(b2Var) + iIntValue);
        fj3.u uVar = dVar.f311869f;
        if (uVar != null) {
            uVar.setAnimDurationMs(300L);
        }
        dVar.f311876m = new p0(iIntValue, e0Var, b2Var);
        return dVar;
    }
}
