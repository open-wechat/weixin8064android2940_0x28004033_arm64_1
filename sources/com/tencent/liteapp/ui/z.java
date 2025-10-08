package com.tencent.liteapp.ui;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f27772d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppFragment f27773e;

    public z(WxaLiteAppFragment wxaLiteAppFragment, boolean z16) {
        this.f27773e = wxaLiteAppFragment;
        this.f27772d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f27772d;
        WxaLiteAppFragment wxaLiteAppFragment = this.f27773e;
        if (z16) {
            wxaLiteAppFragment.getActivity().getWindow().clearFlags(8192);
        } else {
            wxaLiteAppFragment.getActivity().getWindow().addFlags(8192);
        }
    }
}
