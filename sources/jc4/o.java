package jc4;

import bv4.n0;
import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import com.tencent.mm.ui.widget.dialog.l3;
import java.util.ArrayList;
import java.util.Map;
import kk3.o0;
import kotlinx.coroutines.x0;
import ph5.c1;
import q90.t4;
import r90.p4;

/* loaded from: classes4.dex */
public final class o implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f279216b;

    public o(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, x0 x0Var) {
        this.f279215a = editorVideoCompositionPluginLayout;
        this.f279216b = x0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        Map mapJ = c1.j(new oh5.l("view_id", "video_edit_other_miaojian_jump_ack"), new oh5.l("post_session_id", ((t4) ((p4) n0.c(p4.class))).fa()));
        kq1.a aVar = (kq1.a) vVar;
        if (aVar.Ta()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(32337);
            if (aVar.Ta()) {
                aVar.ic("view_clk", null, mapJ, 0, arrayList, true, false, false);
            }
        }
        n nVar = n.f279214d;
        kk3.n0 n0Var = o0.f290963e;
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = this.f279215a;
        o0 o0VarA = n0Var.a(editorVideoCompositionPluginLayout.L, editorVideoCompositionPluginLayout.D());
        Integer num = editorVideoCompositionPluginLayout.L;
        String str = (num != null && num.intValue() == 1) ? "session" : "moments";
        Integer num2 = editorVideoCompositionPluginLayout.L;
        kotlinx.coroutines.l.d(this.f279216b, null, null, new m(this.f279215a, str, o0VarA, (num2 != null && num2.intValue() == 1) ? 0 : null, nVar, null), 3, null);
    }
}
