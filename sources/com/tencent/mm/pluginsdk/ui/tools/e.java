package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public class e implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f181134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f181135e;

    public e(MMActivity mMActivity, int i16) {
        this.f181134d = mMActivity;
        this.f181135e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        f.h(this.f181134d, i16, i17, intent, true, R.string.brq, R.string.brr, this.f181135e);
    }
}
