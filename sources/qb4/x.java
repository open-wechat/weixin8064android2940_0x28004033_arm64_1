package qb4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;

/* loaded from: classes13.dex */
public final class x implements gq.j0 {

    /* renamed from: a */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335405a;

    public x(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        this.f335405a = multiVideoFullScreenPluginLayout;
    }

    @Override // gq.j0
    public void a(View view, Context context, int i16, dq.u0 u0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        ki3.i iVar = this.f335405a.f165783t;
        if (iVar != null) {
            iVar.A().b(false);
        } else {
            kotlin.jvm.internal.o.o("addEmojiPlugin");
            throw null;
        }
    }

    @Override // gq.j0
    public void b(View view, Context context, int i16, dq.u0 u0Var) {
        kotlin.jvm.internal.o.g(context, "context");
    }
}
