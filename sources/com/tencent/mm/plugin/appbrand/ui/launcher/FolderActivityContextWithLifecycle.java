package com.tencent.mm.plugin.appbrand.ui.launcher;

import android.R;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.ui.MMActivity;
import qc1.a;

/* loaded from: classes6.dex */
public abstract class FolderActivityContextWithLifecycle extends ContextWrapper implements a, x {
    public FolderActivityContextWithLifecycle(MMActivity mMActivity) {
        super(mMActivity);
    }

    public final MMActivity a() {
        return (MMActivity) getBaseContext();
    }

    public void b(Intent intent) {
    }

    @l0(m.ON_CREATE)
    public final void onActivityDidCreateCall() {
        b(a().getIntent());
    }

    @l0(m.ON_RESUME)
    public void onActivityDidResume() {
    }

    @l0(m.ON_DESTROY)
    public void onActivityWillDestroy() {
        View viewFindViewById = a().findViewById(R.id.content);
        if (viewFindViewById instanceof ViewGroup) {
            re1.a.a((ViewGroup) viewFindViewById);
        }
    }

    @l0(m.ON_PAUSE)
    public void onActivityWillPause() {
    }
}
