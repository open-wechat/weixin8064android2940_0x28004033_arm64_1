package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public class re implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192289a;

    public re(nx4.c cVar) {
        this.f192289a = cVar;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 221 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("result_msg");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return;
        }
        tw4.e1.E(this.f192289a.g(), stringExtra, "", false);
    }
}
