package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import xp4.l3;

/* loaded from: classes4.dex */
public final class c0 extends com.tencent.mm.pluginsdk.ui.span.y {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f89919e;

    public c0(View.OnClickListener onClickListener) {
        this.f89919e = onClickListener;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.y
    public void a(View view, l3 l3Var) {
        this.f89919e.onClick(view);
    }
}
