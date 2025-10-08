package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class l4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ m4 f150246d;

    public l4(m4 m4Var) {
        this.f150246d = m4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m4 m4Var = this.f150246d;
        Context context = m4Var.f150255d;
        m4Var.f150258g = tw4.e1.P(context, context.getString(R.string.yv), m4Var.f150255d.getString(R.string.zq), false, true, new k4(this));
        return false;
    }
}
