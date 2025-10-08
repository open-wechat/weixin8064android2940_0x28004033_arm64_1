package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipQoSUI f166932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(RepairerVoipQoSUI repairerVoipQoSUI) {
        super(0);
        this.f166932d = repairerVoipQoSUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f166932d.findViewById(R.id.kox);
    }
}
