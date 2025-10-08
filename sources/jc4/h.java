package jc4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import com.tencent.mm.ui.widget.dialog.o3;
import hj3.g2;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.m implements di5.l {
    public h(Object obj) {
        super(1, obj, EditorVideoCompositionPluginLayout.class, "createHalfBottomShowDialog", "createHalfBottomShowDialog(Lkotlinx/coroutines/CoroutineScope;)Lcom/tencent/mm/ui/widget/dialog/MMHalfBottomDialog;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x0 p06 = (x0) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = (EditorVideoCompositionPluginLayout) this.receiver;
        int i16 = EditorVideoCompositionPluginLayout.Q;
        o3 o3Var = new o3(editorVideoCompositionPluginLayout.getContext(), 2, 1, true);
        o3Var.w(is4.a.r(editorVideoCompositionPluginLayout.getContext(), R.string.n2o));
        o3Var.v(0);
        o3Var.F = new o(editorVideoCompositionPluginLayout, p06);
        Context context = editorVideoCompositionPluginLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        o3Var.j(new g2(context));
        return o3Var;
    }
}
