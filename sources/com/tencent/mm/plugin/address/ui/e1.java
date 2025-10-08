package com.tencent.mm.plugin.address.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class e1 implements o20.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f70166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f70167b;

    public e1(m1 m1Var, TextView textView) {
        this.f70166a = m1Var;
        this.f70167b = textView;
    }

    @Override // o20.e
    public final void onLocationAddr(Addr addr) {
        Objects.toString(addr);
        String str = addr.f66777h;
        if (x8.K0(str)) {
            str = addr.f66776g;
        }
        m1 m1Var = this.f70166a;
        RcptItem rcptItemH = m1Var.f70211t.h(addr.f66775f, str, addr.f66778i, addr.f66782p);
        if (rcptItemH != null) {
            String str2 = rcptItemH.f70006d;
            RcptItem rcptItemC = rcptItemH;
            while (true) {
                rcptItemC = m1Var.f70211t.c(rcptItemC.f70010h);
                if (rcptItemC == null) {
                    break;
                }
                str2 = rcptItemC.f70006d + ' ' + str2;
            }
            this.f70167b.setText(str2);
            TextView textView = (TextView) m1Var.findViewById(R.id.f43063mj0);
            if (textView != null) {
                textView.setVisibility(0);
                textView.setOnClickListener(new d1(m1Var, rcptItemH));
            }
        }
    }
}
