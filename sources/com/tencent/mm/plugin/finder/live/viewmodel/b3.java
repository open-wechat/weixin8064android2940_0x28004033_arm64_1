package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.Button;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class b3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ c3 f110503d;

    public b3(c3 c3Var) {
        this.f110503d = c3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c3 c3Var = this.f110503d;
        int i16 = c3Var.f110529h;
        if (i16 > 0) {
            c3Var.f110529h = i16 - 1;
            TextView textView = c3Var.f110527f;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = c3Var.f110527f;
            if (textView2 != null) {
                textView2.setText(String.valueOf(c3Var.f110529h));
            }
            return true;
        }
        di5.l lVar = c3Var.f110525d;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        qp2.f fVar = c3Var.f110528g;
        if (fVar != null) {
            fVar.a();
        }
        TextView textView3 = c3Var.f110527f;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        Button button = c3Var.f110526e;
        if (button == null) {
            return false;
        }
        button.setVisibility(8);
        return false;
    }
}
