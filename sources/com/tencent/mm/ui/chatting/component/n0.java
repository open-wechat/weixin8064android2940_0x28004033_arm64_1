package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.os.Message;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f187802a;

    public n0(m0 m0Var) {
        this.f187802a = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatBotComponent", "msg.what = %s", Integer.valueOf(message.what));
        int i16 = message.what;
        m0 m0Var = this.f187802a;
        if (i16 == 1) {
            m0Var.i0(true);
            return;
        }
        if (i16 == 2) {
            m0Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            m0Var.f187754f = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatBotComponent", "setTypingChattingTitle, tick = %s", Long.valueOf(jCurrentTimeMillis));
            ((tb) ((hx4.r0) m0Var.f186947d.f315255c.a(hx4.r0.class))).w0(R.string.b67);
            tb tbVar = (tb) ((hx4.r0) m0Var.f186947d.f315255c.a(hx4.r0.class));
            tbVar.getClass();
            if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(tbVar.f186947d.v())) {
                ImageView imageView = (ImageView) tbVar.f186947d.f315264l.findViewById(R.id.u1f);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                tbVar.f186947d.f315264l.setMMSubTitle("");
            }
        }
    }
}
