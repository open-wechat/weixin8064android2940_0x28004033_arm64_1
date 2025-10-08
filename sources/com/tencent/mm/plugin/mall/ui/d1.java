package com.tencent.mm.plugin.mall.ui;

/* loaded from: classes10.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139577d;

    public d1(MallIndexUI mallIndexUI) {
        this.f139577d = mallIndexUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallIndexUI mallIndexUI = this.f139577d;
        int iK = is4.a.k(mallIndexUI.getContext());
        int iB = is4.a.b(mallIndexUI.getContext(), 53);
        int[] iArr = new int[2];
        mallIndexUI.f139469e.getLocationInWindow(iArr);
        int bottom = (mallIndexUI.f139481t.getBottom() + iArr[1]) - iK;
        int height = (mallIndexUI.f139469e.getHeight() - mallIndexUI.f139481t.getHeight()) + iArr[1];
        if (bottom > 0) {
            height += bottom;
        }
        int i16 = (iK - height) - iB;
        int iB2 = is4.a.b(mallIndexUI.getContext(), 33);
        mallIndexUI.f139481t.getHeight();
        if (i16 > iB2) {
            mallIndexUI.f139481t.setPadding(0, i16, 0, iB2);
        } else {
            mallIndexUI.f139481t.setPadding(0, iB2, 0, iB2);
        }
    }
}
