package com.tencent.mm.ui.bizchat;

import android.view.MenuItem;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import com.tencent.mm.ui.p3;
import j50.v;
import nt0.f0;
import rg0.j1;
import tw4.e1;
import tw4.t4;

/* loaded from: classes7.dex */
public class n implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186378d;

    public n(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186378d = bizChatConversationFmUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, IllegalArgumentException {
        int itemId = menuItem.getItemId();
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186378d;
        if (itemId == 0) {
            long j16 = bizChatConversationFmUI.f186320u;
            m2.j("MicroMsg.BizChatConversationFmUI", "deleteChatroom", null);
            x2.ya().G0(j16);
            bizChatConversationFmUI.f186316q = false;
            bizChatConversationFmUI.f186309g = e1.P(bizChatConversationFmUI.thisActivity(), bizChatConversationFmUI.getString(R.string.f46545yv), bizChatConversationFmUI.getString(R.string.f46576zq), true, true, new d(bizChatConversationFmUI));
            j1.e().j(new f0(bizChatConversationFmUI.f186312m, j16, new e(bizChatConversationFmUI, j16)));
            return;
        }
        if (itemId == 1) {
            cu0.b bVarR0 = x2.Fa().R0(bizChatConversationFmUI.f186320u);
            bVarR0.field_unReadCount = 1;
            bVarR0.field_atCount = 0;
            bVarR0.field_atAll = 0;
            x2.Fa().J1(bVarR0);
            ((i50.a) ((v) n0.c(v.class))).ma(true, bVarR0.field_brandUserName, true);
            return;
        }
        if (itemId == 2) {
            x2.Fa().K1(bizChatConversationFmUI.f186320u);
            cu0.b bVarR02 = x2.Fa().R0(bizChatConversationFmUI.f186320u);
            ((i50.a) ((v) n0.c(v.class))).ma(true, bVarR02.field_brandUserName, false);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            p3.b(bizChatConversationFmUI.thisActivity(), new m(this));
            return;
        }
        cu0.b bVarR03 = x2.Fa().R0(bizChatConversationFmUI.f186320u);
        cu0.g gVarFa = x2.Fa();
        if (gVarFa.r1(gVarFa.R0(bizChatConversationFmUI.f186320u))) {
            x2.Fa().G1(bizChatConversationFmUI.f186320u);
            ((i50.a) ((v) n0.c(v.class))).ga(true, bVarR03.field_brandUserName, false);
            return;
        }
        x2.Fa().v1(bizChatConversationFmUI.f186320u);
        ((i50.a) ((v) n0.c(v.class))).ga(true, bVarR03.field_brandUserName, true);
    }
}
