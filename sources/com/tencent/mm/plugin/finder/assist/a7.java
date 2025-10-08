package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class a7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96520d;

    public a7(MMActivity mMActivity) {
        this.f96520d = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            MMActivity mMActivity = this.f96520d;
            tw4.e1.S(mMActivity, mMActivity.getString(R.string.f46532yi));
        }
    }
}
