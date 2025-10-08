package com.tencent.mm.ui.chatting.component.biz;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.component.n8;
import hx4.k0;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu0.u f187085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f187086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f187087f;

    public a0(b0 b0Var, bu0.u uVar, d3 d3Var) {
        this.f187087f = b0Var;
        this.f187085d = uVar;
        this.f187086e = d3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        b0 b0Var = this.f187087f;
        b0Var.f187089d.f186947d.Y();
        a aVar = b0Var.f187089d;
        if (aVar.H) {
            bu0.u uVar = this.f187085d;
            if (uVar.f17950b.equals(aVar.f186947d.v())) {
                m2.j("MicroMsg.ChattingUI.BizComponent", "try to refresh footer.", null);
                b0Var.f187089d.f187068h = bu0.z.b(uVar.f17950b);
                a aVar2 = b0Var.f187089d;
                nx4.c cVar = aVar2.f186947d;
                if (cVar == null || !aVar2.I) {
                    return;
                }
                ((n8) ((k0) cVar.f315255c.a(k0.class))).j0(this.f187086e);
            }
        }
    }
}
