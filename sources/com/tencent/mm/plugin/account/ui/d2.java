package com.tencent.mm.plugin.account.ui;

import android.widget.TextView;

/* loaded from: classes7.dex */
public class d2 implements com.tencent.mm.ui.q9 {

    /* renamed from: a */
    public final /* synthetic */ TextView f69468a;

    /* renamed from: b */
    public final /* synthetic */ InviteMMFBFriendsUI f69469b;

    public d2(InviteMMFBFriendsUI inviteMMFBFriendsUI, TextView textView) {
        this.f69469b = inviteMMFBFriendsUI;
        this.f69468a = textView;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        if (nt0.w1.v()) {
            int count = this.f69469b.f69042f.getCount();
            TextView textView = this.f69468a;
            if (count == 0) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
    }
}
