package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public class ag implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f190598b;

    public ag(com.tencent.mm.storage.i8 i8Var, a0 a0Var) {
        this.f190597a = i8Var;
        this.f190598b = a0Var;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2000 && i17 == -1) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(intent.getStringArrayListExtra("SendMsgUsernames"), ";");
            pp2.fb fbVar = pp2.fb.f329450a;
            this.f190598b.getClass();
            fbVar.a(this.f190597a, false, true, strC1);
        }
    }
}
