package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i6 f188567d;

    public g6(i6 i6Var) {
        this.f188567d = i6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingQQAssistantFooterHandler$onClickListenerMobileQQ$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i6 i6Var = this.f188567d;
        boolean zF = com.tencent.mm.pluginsdk.model.app.k1.f(i6Var.f189608b, "com.tencent.mobileqq");
        Context context = i6Var.f189608b;
        if (zF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQAssistantFooterHandler", "starting mobile qq", null);
            iv4.a.a(new e6(i6Var, context.getPackageManager().getLaunchIntentForPackage("com.tencent.mobileqq")));
        } else if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
            tw4.e1.x(context, is4.a.r(context, R.string.n69), "", is4.a.r(context, R.string.n65), null);
        } else if (!com.tencent.mm.sdk.platformtools.w4.y(context)) {
            tw4.e1.j(i6Var.f189608b, R.string.n66, 0, R.string.n64, R.string.n63, new f6(i6Var), null);
        } else if (context != null) {
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_tx3SGbyHv8FJrTQDWR";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingQQAssistantFooterHandler$onClickListenerMobileQQ$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
