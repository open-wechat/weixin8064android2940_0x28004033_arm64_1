package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipFaceBeautyUI f166904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(RepairerVoipFaceBeautyUI repairerVoipFaceBeautyUI) {
        super(0);
        this.f166904d = repairerVoipFaceBeautyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f166904d.findViewById(R.id.kox);
    }
}
