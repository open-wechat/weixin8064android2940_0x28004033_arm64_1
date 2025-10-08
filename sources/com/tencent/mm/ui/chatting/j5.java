package com.tencent.mm.ui.chatting;

import android.content.Intent;
import com.tencent.mm.ui.chatting.component.ch;

/* loaded from: classes7.dex */
public class j5 implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f189643a;

    public j5(nx4.c cVar) {
        this.f189643a = cVar;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 3001) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "gotoEditUI() REQUEST_CODE_VIEW_GROUP_SOLITATIRE resultCode:%s", Integer.valueOf(i17));
            if (-1 != i17 || intent == null) {
                return;
            }
            ((ch) ((hx4.t1) this.f189643a.f315255c.a(hx4.t1.class))).i0(intent.getStringExtra("key_group_solitatire_content"));
        }
    }
}
