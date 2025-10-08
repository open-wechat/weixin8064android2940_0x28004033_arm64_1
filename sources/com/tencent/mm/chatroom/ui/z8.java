package com.tencent.mm.chatroom.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f61654d;

    public z8(b9 b9Var) {
        this.f61654d = b9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b9 b9Var = this.f61654d;
        int dimension = (int) (b9Var.f61121f.getResources().getDimension(R.dimen.f36384j) + b9Var.f61121f.getResources().getDimension(R.dimen.f36701i3) + b9Var.f61121f.getResources().getDimension(R.dimen.f36741j9));
        if (b9Var.f61121f.f60993h.getCount() / 4 > 0) {
            dimension *= (b9Var.f61121f.f60993h.getCount() / 4) + 1;
        }
        b9Var.f61121f.f60990e.setLayoutParams(new LinearLayout.LayoutParams(b9Var.f61121f.f60990e.getWidth(), dimension));
    }
}
