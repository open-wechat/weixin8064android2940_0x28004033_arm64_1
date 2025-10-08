package com.tencent.mm.ui.chatting.component.biz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.w1;
import rd5.t0;

/* loaded from: classes7.dex */
public class v implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f187127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f187128b;

    public v(w wVar, r3 r3Var) {
        this.f187128b = wVar;
        this.f187127a = r3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.ChattingUI.BizComponent", "request usebizmuteflag from server errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        if (i16 == 0 || i17 == 0) {
            ((t0) t0.f344539d).q(new t(this), "process_biz_mute_contact");
            return null;
        }
        w1.S(false);
        ((t0) t0.f344539d).B(new u(this));
        return null;
    }
}
