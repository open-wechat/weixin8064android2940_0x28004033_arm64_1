package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public class vf implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f192867b;

    public vf(com.tencent.mm.storage.i8 i8Var, a0 a0Var) {
        this.f192866a = i8Var;
        this.f192867b = a0Var;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2000 && i17 == -1) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(intent.getStringArrayListExtra("SendMsgUsernames"), ";");
            pp2.fb fbVar = pp2.fb.f329450a;
            this.f192867b.getClass();
            fbVar.a(this.f192866a, false, true, strC1);
        }
    }
}
