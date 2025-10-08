package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class sb implements y45.n1 {

    /* renamed from: a */
    public final /* synthetic */ db f192383a;

    public sb(tb tbVar, db dbVar) {
        this.f192383a = dbVar;
    }

    @Override // y45.n1
    public void a(CharSequence charSequence, TextView.BufferType bufferType) {
        db dbVar = this.f192383a;
        if (((Boolean) dbVar.f190794b.getTag(R.id.bom)).booleanValue()) {
            ez4.d.a().getClass();
            ez4.a.TEXT_CALLBACK.a(charSequence, bufferType, ((Long) dbVar.f190794b.getTag(R.id.bon)).longValue(), (String) dbVar.f190794b.getTag(R.id.rfh));
        }
    }
}
