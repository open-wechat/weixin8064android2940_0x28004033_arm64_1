package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f76314d;

    public j2(k2 k2Var, Activity activity) {
        this.f76314d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity = this.f76314d;
        com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.cbq), null, activity, null, null);
    }
}
