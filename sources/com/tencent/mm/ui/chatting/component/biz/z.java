package com.tencent.mm.ui.chatting.component.biz;

import android.content.res.Resources;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.tb;
import hx4.r0;

/* loaded from: classes7.dex */
public class z implements cu0.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f187134a;

    public z(a aVar) {
        this.f187134a = aVar;
    }

    @Override // cu0.l
    public void a(cu0.k kVar) throws Resources.NotFoundException {
        a aVar = this.f187134a;
        if (aVar.f187075r && kVar != null && kVar.f206053b == aVar.o0()) {
            nx4.c cVar = aVar.f186947d;
            if (!cVar.f315261i) {
                m2.j("MicroMsg.ChattingUI.BizComponent", "onNotifyChange fragment not foreground, return", null);
                return;
            }
            if (kVar.f206052a == cu0.j.DELETE) {
                if (aVar.f187076s) {
                    co.a.makeText(a3.f181960a, cVar.q().getString(R.string.i4s), 1).show();
                    aVar.f186947d.d();
                    return;
                }
                return;
            }
            m2.j("MicroMsg.ChattingUI.BizComponent", "bizChatExtension bizChat change", null);
            cu0.h hVarG0 = x2.ya().G0(aVar.o0());
            aVar.f187066f = hVarG0;
            if (aVar.f187076s) {
                aVar.M = cu0.r.p(hVarG0);
                ((tb) ((r0) aVar.f186947d.f315255c.a(r0.class))).A0();
            } else {
                cu0.a0 a0VarX0 = x2.Ba().x0(aVar.f187066f.field_bizChatServId);
                if (a0VarX0 != null) {
                    aVar.f187067g = a0VarX0;
                }
            }
            ((tb) ((r0) aVar.f186947d.f315255c.a(r0.class))).B();
        }
    }
}
