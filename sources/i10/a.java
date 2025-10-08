package i10;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewFragment;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.rc;
import d05.j0;
import java.util.List;
import kotlin.jvm.internal.o;
import n10.i0;
import ph5.n0;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, cn.a model, List usernameList, Class previewUICClz, boolean z16, Bundle bundle, com.tencent.mm.ui.widget.dialog.f fVar, rc rcVar) {
        o.g(context, "context");
        o.g(model, "model");
        o.g(usernameList, "usernameList");
        o.g(previewUICClz, "previewUICClz");
        m2.j("MicroMsg.BaseForwardUIC", "showHalfScreenForwardView, toUser:" + n0.e0(usernameList, ",", null, null, 0, null, null, 62, null) + ", model:" + model.toXml(), null);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_User", x8.c1(usernameList, ","));
        intent.putExtra("Retr_ForwardXmlContent", model.toXml());
        j0.a(intent, previewUICClz);
        j0.a(intent, k10.k.class);
        if (!z16) {
            intent.putExtra("ForwardParams_EnableContentClick", false);
        } else if (fVar != null) {
            m45.d.b(intent, "ForwardParams_ContentClick", fVar, new m45.f());
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        int i16 = ForwardMsgPreviewUI.f63183f;
        j0.a(intent, n10.g.class);
        j0.a(intent, i0.class);
        boolean z17 = ((model instanceof ky4.b) || (model instanceof ky4.a)) ? false : true;
        j15.c cVar = new j15.c();
        cVar.d(intent);
        j15.d dVar = cVar.f276078a;
        dVar.f276079a = context;
        cVar.b(ForwardMsgPreviewFragment.class);
        cVar.c(false);
        dVar.f276082d.D(z17);
        dVar.f276082d.y(1);
        cVar.a(ForwardMsgPreviewUI.class.getName());
        cVar.h(rcVar);
        if (context instanceof MMActivity) {
            ((MMActivity) context).hideVKB();
        }
    }
}
