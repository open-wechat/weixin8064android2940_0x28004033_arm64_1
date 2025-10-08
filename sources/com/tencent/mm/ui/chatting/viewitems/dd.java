package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class dd implements y45.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rc f190806a;

    public dd(tc tcVar, rc rcVar) {
        this.f190806a = rcVar;
    }

    @Override // y45.n1
    public void a(CharSequence charSequence, TextView.BufferType bufferType) {
        rc rcVar = this.f190806a;
        if (((Boolean) rcVar.f192268b.getTag(R.id.bom)).booleanValue()) {
            ez4.d.a().getClass();
            ez4.a.TEXT_CALLBACK.a(charSequence, bufferType, ((Long) rcVar.f192268b.getTag(R.id.bon)).longValue(), (String) rcVar.f192268b.getTag(R.id.rfh));
        }
    }
}
