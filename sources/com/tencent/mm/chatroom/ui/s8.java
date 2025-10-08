package com.tencent.mm.chatroom.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SeeRoomManagerUI f61520d;

    public s8(SeeRoomManagerUI seeRoomManagerUI) {
        this.f61520d = seeRoomManagerUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SeeRoomManagerUI seeRoomManagerUI = this.f61520d;
        int dimension = (int) (seeRoomManagerUI.getResources().getDimension(R.dimen.j) + seeRoomManagerUI.getResources().getDimension(R.dimen.i3) + seeRoomManagerUI.getResources().getDimension(R.dimen.j9));
        if (seeRoomManagerUI.f60993h.getCount() / 4 > 0) {
            dimension *= (seeRoomManagerUI.f60993h.getCount() / 4) + 1;
        }
        seeRoomManagerUI.f60990e.setLayoutParams(new LinearLayout.LayoutParams(seeRoomManagerUI.f60990e.getWidth(), dimension));
    }
}
