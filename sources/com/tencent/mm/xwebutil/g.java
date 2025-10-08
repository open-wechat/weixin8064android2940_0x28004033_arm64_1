package com.tencent.mm.xwebutil;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f201454d;

    public g(h hVar) {
        this.f201454d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMActivity mMActivity = this.f201454d.f201461m;
        com.tencent.mm.ui.widget.snackbar.j.b(mMActivity.getString(R.string.lch), null, mMActivity, null, null);
    }
}
