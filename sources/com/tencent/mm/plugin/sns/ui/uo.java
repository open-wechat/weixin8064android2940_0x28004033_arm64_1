package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class uo extends com.tencent.mm.pluginsdk.ui.span.b1 {

    /* renamed from: g */
    public final /* synthetic */ wo f160706g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo(wo woVar, Context context, Object obj, com.tencent.mm.pluginsdk.ui.span.a1 a1Var) {
        super(context, obj, a1Var);
        this.f160706g = woVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter$2");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", view.getTag().toString());
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        Activity activity = this.f160706g.f161471p;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        p7Var.i(intent, activity);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter$2");
    }
}
