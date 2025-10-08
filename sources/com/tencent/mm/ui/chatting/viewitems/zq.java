package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes7.dex */
public class zq implements com.tencent.neattextview.textview.view.f {

    /* renamed from: d */
    public final /* synthetic */ String f193220d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f193221e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193222f;

    public zq(fr frVar, String str, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f193220d = str;
        this.f193221e = cVar;
        this.f193222f = i8Var;
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        Context context = view.getContext();
        String str = this.f193220d;
        nx4.c cVar = this.f193221e;
        com.tencent.mm.storage.i8 i8Var = this.f193222f;
        nr.a(context, str, cVar, i8Var);
        or.a(i8Var);
        return true;
    }
}
