package com.tencent.mm.ui.chatting.component.biz;

import android.content.DialogInterface;
import bu0.x2;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f187095d;

    public d(a aVar) {
        this.f187095d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f187095d;
        vj.o oVar = aVar.f187068h;
        oVar.field_hadAlert = 1;
        if (oVar != null) {
            oVar.field_brandFlag &= -5;
            bu0.z.n(oVar);
        }
        x2.Ca().f(aVar.f186947d.v());
    }
}
