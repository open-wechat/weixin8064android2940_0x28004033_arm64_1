package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusHalfScreenLikeListUI;
import com.tencent.mm.plugin.textstatus.ui.l3;

/* loaded from: classes10.dex */
public final class r implements s44.m0 {

    /* renamed from: a */
    public final /* synthetic */ Context f163444a;

    public r(Context context) {
        this.f163444a = context;
    }

    @Override // s44.m0
    public final void a(int i16, Object obj) {
        if (i16 == 6) {
            l3 l3Var = TextStatusCardFeedsActivity.f163539p;
            String strA = tf1.a.a();
            View view = (View) obj;
            Context context = this.f163444a;
            kotlin.jvm.internal.o.g(context, "context");
            l3.b(l3Var, context, strA, 1002, "SCENE_DEFAULT", null, view, "VALUE_EXIT_CARD_ANIM_CARD_STYLE", null, 128, null);
            b64.f fVarM = r44.f0.f341985a.M(tf1.a.a());
            if (fVarM != null) {
                TextStatusHalfScreenLikeListUI.f163690m.a(context, fVarM.field_StatusID);
            }
        }
    }
}
