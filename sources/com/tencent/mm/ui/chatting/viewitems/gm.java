package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class gm implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ View f191126d;

    /* renamed from: e */
    public final /* synthetic */ hm f191127e;

    public gm(hm hmVar, View view) {
        this.f191127e = hmVar;
        this.f191126d = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        View view = this.f191126d;
        if (view.findViewById(R.id.i2h) != null) {
            view.findViewById(R.id.i2h).setBackgroundResource(R.drawable.n7);
        } else if (view.findViewById(R.id.d03) != null) {
            view.findViewById(R.id.d03).setBackgroundResource(R.drawable.n7);
        }
        this.f191127e.f191422d.L(true);
    }
}
