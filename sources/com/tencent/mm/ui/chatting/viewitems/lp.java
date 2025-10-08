package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class lp implements y45.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cq f191745a;

    public lp(ip ipVar, cq cqVar) {
        this.f191745a = cqVar;
    }

    @Override // y45.n1
    public void a(CharSequence charSequence, TextView.BufferType bufferType) {
        cq cqVar = this.f191745a;
        if (((Boolean) cqVar.f190748b.getTag(R.id.bom)).booleanValue()) {
            ez4.d.a().getClass();
            ez4.a.TEXT_CALLBACK.a(charSequence, bufferType, ((Long) cqVar.f190748b.getTag(R.id.bon)).longValue(), (String) cqVar.f190748b.getTag(R.id.rfh));
        }
    }
}
