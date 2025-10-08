package qz3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import ia0.f1;
import ja0.k0;
import r53.i3;
import rg0.j1;
import vr.v1;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class t extends q1 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mv5 f341250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f341251f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(mv5 mv5Var, Context context) {
        super(null, 0, null);
        this.f341250e = mv5Var;
        this.f341251f = context;
    }

    @Override // com.tencent.mm.plugin.sns.ui.q1, com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$packageCommentContent$1");
        Intent intent = new Intent();
        String str = obj instanceof String ? (String) obj : null;
        if (x8.K0(str)) {
            str = this.f341250e.f405204d;
        }
        d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(str);
        Context context = this.f341251f;
        if (d3VarQ == null || !d3VarQ.o2()) {
            intent.putExtra("Contact_User", str);
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 14);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(intent, context);
            ((f1) ((k0) n0.c(k0.class))).Ka(str, 8L);
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$packageCommentContent$1");
            return;
        }
        intent.putExtra("Contact_User", str);
        intent.putExtra("Contact_Scene", 37);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 14);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(intent, context);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$packageCommentContent$1");
    }
}
