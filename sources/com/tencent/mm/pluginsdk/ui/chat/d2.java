package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179968d;

    public d2(ChatFooter chatFooter) {
        this.f179968d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById = this.f179968d.f179691g.findViewById(R.id.f43746p71);
        viewFindViewById.setFocusable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        viewFindViewById.requestFocus();
        viewFindViewById.sendAccessibilityEvent(128);
    }
}
