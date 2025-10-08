package com.tencent.mm.wallet_core.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes9.dex */
public class c0 extends tm4.p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        um4.d dVar = um4.d.f374396d;
        MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) activity;
        um4.a aVar = new um4.a(true, true, 300L, null, R.id.keyboard_action, dVar.toString(), mMFragmentActivity, false, 0, 0);
        aVar.f374391b = 500L;
        B3("keyboard_show_1", aVar);
        um4.a aVar2 = new um4.a(true, true, 300L, null, R.id.keyboard_action, dVar.toString(), mMFragmentActivity, false, 0, 0);
        aVar.f374391b = 500L;
        B3("keyboard_show_2", aVar2);
    }

    public final void G3(int i16) {
        um4.d dVar = um4.d.f374396d;
        if (i16 == 1) {
            D3(dVar.toString());
        } else {
            D3(dVar.toString());
            D3(um4.d.f374397e.toString());
        }
    }

    public final void I3(int i16) {
        if (i16 == 1) {
            E3(tm4.n.f365915g, "keyboard_show_1");
        } else {
            if (i16 != 2) {
                return;
            }
            E3(tm4.n.f365915g, "keyboard_show_2");
        }
    }
}
