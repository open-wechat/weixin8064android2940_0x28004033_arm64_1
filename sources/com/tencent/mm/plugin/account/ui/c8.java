package com.tencent.mm.plugin.account.ui;

import android.widget.TextView;

/* loaded from: classes7.dex */
public class c8 implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f69454a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69455b;

    public c8(MMFBFriendUI mMFBFriendUI, TextView textView) {
        this.f69455b = mMFBFriendUI;
        this.f69454a = textView;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        boolean zV = nt0.w1.v();
        MMFBFriendUI mMFBFriendUI = this.f69455b;
        if (zV && mMFBFriendUI.f69156m) {
            int count = mMFBFriendUI.f69152f.getCount();
            TextView textView = this.f69454a;
            if (count == 0) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        mMFBFriendUI.f69156m = false;
    }
}
