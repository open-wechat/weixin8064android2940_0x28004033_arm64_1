package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes3.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f121775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(FinderCropAvatarUI finderCropAvatarUI) {
        super(0);
        this.f121775d = finderCropAvatarUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f121775d.getIntent().getIntExtra("key_crop_type", 0));
    }
}
