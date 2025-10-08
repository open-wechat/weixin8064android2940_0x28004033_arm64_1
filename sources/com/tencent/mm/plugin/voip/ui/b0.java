package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipFaceBeautyUI f166896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(RepairerVoipFaceBeautyUI repairerVoipFaceBeautyUI) {
        super(0);
        this.f166896d = repairerVoipFaceBeautyUI;
    }

    @Override // di5.a
    public Object invoke() {
        final RepairerVoipFaceBeautyUI repairerVoipFaceBeautyUI = this.f166896d;
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.voip.ui.RepairerVoipFaceBeautyUI$paramsAdapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new d(new a0(repairerVoipFaceBeautyUI));
            }
        };
        int i16 = RepairerVoipFaceBeautyUI.h;
        return new WxRecyclerAdapter(sVar, repairerVoipFaceBeautyUI.L6(), false);
    }
}
