package com.tencent.mm.ui.chatting.component.biz;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.w3;

/* loaded from: classes7.dex */
public class k implements f0 {

    /* renamed from: a */
    public final /* synthetic */ a f187111a;

    public k(a aVar) {
        this.f187111a = aVar;
    }

    public boolean a() {
        a aVar = this.f187111a;
        if (aVar.f187080w == null) {
            w3.d(aVar.f186947d.f315264l, R.id.p2d);
            aVar.f187080w = (RelativeLayout) aVar.f186947d.c(R.id.asl);
            aVar.f187081x = (TextView) aVar.f186947d.c(R.id.asm);
            aVar.f187081x.setText(R.string.azd);
        }
        aVar.f187080w.setVisibility(0);
        aVar.f186947d.p().postDelayed(new b(this), 5000L);
        return true;
    }
}
