package com.tencent.mm.chatroom.ui;

import android.content.res.Resources;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SeeAccessVerifyInfoUI f61322d;

    public j8(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI) {
        this.f61322d = seeAccessVerifyInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int count;
        float height;
        float dimension;
        SeeAccessVerifyInfoUI seeAccessVerifyInfoUI = this.f61322d;
        if (seeAccessVerifyInfoUI.B != null) {
            if (seeAccessVerifyInfoUI.G) {
                height = (r1.getHeight() * 2) + seeAccessVerifyInfoUI.getResources().getDimension(R.dimen.j);
                dimension = seeAccessVerifyInfoUI.getResources().getDimension(R.dimen.i3);
            } else {
                height = r1.getHeight() + seeAccessVerifyInfoUI.getResources().getDimension(R.dimen.j);
                dimension = seeAccessVerifyInfoUI.getResources().getDimension(R.dimen.i3);
            }
            count = (int) (height + dimension);
        } else {
            count = 0;
        }
        if (seeAccessVerifyInfoUI.f60971f.getCount() / 4 > 0) {
            count *= (seeAccessVerifyInfoUI.f60971f.getCount() / 4) + 1;
        }
        seeAccessVerifyInfoUI.E.setLayoutParams(new LinearLayout.LayoutParams(seeAccessVerifyInfoUI.E.getWidth(), count));
    }
}
