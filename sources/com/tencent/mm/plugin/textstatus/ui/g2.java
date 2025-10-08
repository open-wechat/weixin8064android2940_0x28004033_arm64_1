package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;

/* loaded from: classes10.dex */
public final class g2 implements s44.m0 {

    /* renamed from: a */
    public final /* synthetic */ h2 f163990a;

    /* renamed from: b */
    public final /* synthetic */ Context f163991b;

    public g2(h2 h2Var, Context context) {
        this.f163990a = h2Var;
        this.f163991b = context;
    }

    @Override // s44.m0
    public void a(int i16, Object obj) {
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        h2 h2Var = this.f163990a;
        h2Var.getClass();
        Context context = this.f163991b;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context).e(j64.e.class);
        if (eVar != null) {
            b64.f fVar = h2Var.f164023n;
            String str = fVar != null ? fVar.field_StatusID : null;
            if (str == null || wk5.n0.K(str)) {
                com.tencent.mm.sdk.platformtools.m2.j(eVar.f277659d, "syncUpdateLike: failed", null);
                return;
            }
            TextStatusCardFeedUIC textStatusCardFeedUICJ3 = eVar.J3();
            if (textStatusCardFeedUICJ3 != null) {
                textStatusCardFeedUICJ3.f163839p.put(str, Boolean.valueOf(zBooleanValue));
            }
            c2 c2VarI3 = eVar.I3();
            if (c2VarI3 != null) {
                ((r54.e1) c2VarI3.C).Y();
            }
        }
    }
}
