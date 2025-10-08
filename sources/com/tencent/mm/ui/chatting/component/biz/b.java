package com.tencent.mm.ui.chatting.component.biz;

import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.tb;
import hx4.r0;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f187088d;

    public b(k kVar) {
        this.f187088d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        k kVar = this.f187088d;
        RelativeLayout relativeLayout = kVar.f187111a.f187080w;
        if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
            kVar.f187111a.f187080w.setVisibility(8);
        }
        nx4.c cVar = kVar.f187111a.f186947d;
        if (cVar == null) {
            m2.e("MicroMsg.ChattingUI.BizComponent", "[onProcecssClick] mChattingContext is null!", null);
        } else {
            ((tb) ((r0) cVar.f315255c.a(r0.class))).B();
            kVar.f187111a.f186947d.G();
        }
    }
}
