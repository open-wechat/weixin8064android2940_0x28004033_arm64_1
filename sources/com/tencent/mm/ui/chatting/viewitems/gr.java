package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes7.dex */
public class gr implements com.tencent.neattextview.textview.view.f {

    /* renamed from: d */
    public final /* synthetic */ String f191140d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191141e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191142f;

    public gr(jr jrVar, String str, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191140d = str;
        this.f191141e = cVar;
        this.f191142f = i8Var;
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        Context context = view.getContext();
        String str = this.f191140d;
        nx4.c cVar = this.f191141e;
        com.tencent.mm.storage.i8 i8Var = this.f191142f;
        nr.a(context, str, cVar, i8Var);
        or.a(i8Var);
        return true;
    }
}
