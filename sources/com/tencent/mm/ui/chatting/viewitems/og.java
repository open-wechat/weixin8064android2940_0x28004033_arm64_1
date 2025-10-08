package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public final class og implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191987a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f191988b;

    public og(com.tencent.mm.storage.i8 i8Var, a0 a0Var) {
        this.f191987a = i8Var;
        this.f191988b = a0Var;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2000 && i17 == -1) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null, "");
            pp2.fb fbVar = pp2.fb.f329450a;
            this.f191988b.getClass();
            com.tencent.mm.storage.i8 i8Var = this.f191987a;
            boolean z16 = i8Var.getType() == 1040187441;
            kotlin.jvm.internal.o.d(strC1);
            fbVar.a(i8Var, false, z16, strC1);
        }
    }
}
