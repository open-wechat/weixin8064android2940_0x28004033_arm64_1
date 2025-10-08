package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ea implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f187318d;

    public ea(fa faVar, View view) {
        this.f187318d = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f187318d.setBackgroundResource(R.drawable.f37999mu);
    }
}
