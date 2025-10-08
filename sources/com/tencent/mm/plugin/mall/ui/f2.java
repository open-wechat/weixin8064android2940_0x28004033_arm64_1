package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139604d;

    public f2(MallIndexUIv2 mallIndexUIv2) {
        this.f139604d = mallIndexUIv2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallIndexUIv2 mallIndexUIv2 = this.f139604d;
        int iK = is4.a.k(mallIndexUIv2.getContext());
        int iB = is4.a.b(mallIndexUIv2.getContext(), 53);
        int[] iArr = new int[2];
        mallIndexUIv2.f139484e.getLocationInWindow(iArr);
        int bottom = (mallIndexUIv2.f139496t.getBottom() + iArr[1]) - iK;
        int height = (mallIndexUIv2.f139484e.getHeight() - mallIndexUIv2.f139496t.getHeight()) + iArr[1];
        if (bottom > 0) {
            height += bottom;
        }
        int i16 = (iK - height) - iB;
        int iB2 = is4.a.b(mallIndexUIv2.getContext(), 33);
        mallIndexUIv2.f139496t.getHeight();
        if (i16 > iB2) {
            mallIndexUIv2.f139496t.setPadding(is4.a.f(mallIndexUIv2.getContext(), R.dimen.f36506cn), i16, is4.a.f(mallIndexUIv2.getContext(), R.dimen.f36506cn), iB2);
        } else {
            mallIndexUIv2.f139496t.setPadding(is4.a.f(mallIndexUIv2.getContext(), R.dimen.f36506cn), iB2, is4.a.f(mallIndexUIv2.getContext(), R.dimen.f36506cn), iB2);
        }
    }
}
