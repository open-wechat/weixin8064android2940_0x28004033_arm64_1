package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCropAvatarUI f121874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(FinderCropAvatarUI finderCropAvatarUI) {
        super(0);
        this.f121874d = finderCropAvatarUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderCropAvatarUI.E;
        FinderCropAvatarUI finderCropAvatarUI = this.f121874d;
        int iIntValue = ((Number) ((oh5.n) finderCropAvatarUI.f120873v).getValue()).intValue();
        if (iIntValue == 0) {
            tw4.e1.i(finderCropAvatarUI, R.string.csl, 0);
        } else if (iIntValue == 1) {
            tw4.e1.i(finderCropAvatarUI, R.string.csk, 0);
        }
        return oh5.f0.f319900a;
    }
}
