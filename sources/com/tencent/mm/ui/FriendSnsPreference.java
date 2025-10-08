package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes9.dex */
public final class FriendSnsPreference extends IconPreference {
    public String Q1;
    public long R1;
    public final Context S1;

    public FriendSnsPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        if (this.Q1 != null && rg0.j1.a()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.R, this.Q1);
        }
        if (this.R1 == 0 || this.R == null) {
            return;
        }
        ((pq3.u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).fa(this.R1, this.R, this.f186180d.hashCode());
    }

    public void m0(String str) {
        this.P = -1;
        this.Q1 = str;
        this.R1 = 0L;
        if (this.R != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.R, str);
        }
    }

    public FriendSnsPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FriendSnsPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q1 = null;
        this.S1 = context;
    }
}
