package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class g0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f194608d;

    public g0(k0 k0Var) {
        this.f194608d = k0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        k0 k0Var = this.f194608d;
        k0Var.f194638y++;
        if (k0Var.f194638y > 99) {
            return false;
        }
        if (k0Var.f194637x == 1) {
            k0Var.f194626m.setText(((Context) k0Var.f438412g.get()).getResources().getString(R.string.h7j, Integer.valueOf(k0Var.f194638y)));
        }
        return true;
    }
}
