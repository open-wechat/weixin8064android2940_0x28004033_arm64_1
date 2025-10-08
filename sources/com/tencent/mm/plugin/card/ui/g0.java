package com.tencent.mm.plugin.card.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class g0 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f89630a;

    public g0(b0 b0Var) {
        this.f89630a = b0Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), is4.a.h(this.f89630a.f89558e, R.dimen.f36462bl));
    }
}
