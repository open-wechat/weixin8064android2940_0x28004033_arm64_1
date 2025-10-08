package com.tencent.mm.plugin.finder.ui;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class z implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f122294d;

    public z(MMActivity mMActivity) {
        this.f122294d = mMActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.d(3, Color.parseColor("#FA5151"), this.f122294d.getResources().getString(R.string.mag));
        }
    }
}
