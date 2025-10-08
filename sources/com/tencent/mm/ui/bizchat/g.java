package com.tencent.mm.ui.bizchat;

import android.content.SharedPreferences;
import android.database.Cursor;
import bu0.x2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import ht4.i0;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import xu4.a0;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186371d;

    public g(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186371d = bizChatConversationFmUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BizChatConversationFmUI", "updateChatInfoFromSvr", null);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        cu0.g gVarFa = x2.Fa();
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186371d;
        Cursor cursorS0 = gVarFa.S0(bizChatConversationFmUI.f186312m);
        if (cursorS0.moveToFirst()) {
            while (!cursorS0.isAfterLast()) {
                cu0.b bVar = new cu0.b();
                bVar.convertFrom(cursorS0);
                cursorS0.moveToNext();
                cu0.h hVarG0 = x2.ya().G0(bVar.field_bizChatId);
                if (hVarG0.I0()) {
                    if (hVarG0.G0()) {
                        linkedList2.add(hVarG0.field_bizChatServId);
                    } else {
                        linkedList.add(hVarG0.field_bizChatServId);
                    }
                }
            }
        }
        cursorS0.close();
        if (linkedList2.size() > 0) {
            x2.ma().a(linkedList2, bizChatConversationFmUI.f186312m);
        }
        bizChatConversationFmUI.getClass();
        if (linkedList.size() == 0) {
            m2.j("MicroMsg.BizChatConversationFmUI", "userIdList is empty", null);
        } else {
            SharedPreferences sharedPreferences = bizChatConversationFmUI.getSharedPreferences(a3.e(), 0);
            if (sharedPreferences.getBoolean("FIRST_TIME_IN_BIZCHAT_CONV_" + bizChatConversationFmUI.f186312m, true)) {
                m2.j("MicroMsg.BizChatConversationFmUI", "updateData", null);
                System.currentTimeMillis();
                i0 i0Var = x2.Ba().f206022e;
                boolean z16 = i0Var instanceof a0;
                long jB = z16 ? ((a0) i0Var).b(Thread.currentThread().getId()) : 0L;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    cu0.h hVarO0 = x2.ya().O0(str);
                    if (hVarO0 != null && !hVarO0.G0()) {
                        cu0.a0 a0VarX0 = x2.Ba().x0(str);
                        String str2 = a0VarX0 != null ? a0VarX0.field_userName : null;
                        if (str2 != null && !str2.equals(hVarO0.field_chatName)) {
                            hVarO0.field_chatName = str2;
                            x2.ya().d1(hVarO0);
                        }
                    }
                }
                if (z16) {
                    n8.b().t().h(jB);
                }
                sharedPreferences.edit().putBoolean("FIRST_TIME_IN_BIZCHAT_CONV_" + bizChatConversationFmUI.f186312m, false).commit();
                System.currentTimeMillis();
            }
        }
        if (linkedList.size() > 0) {
            x2.ma().b(linkedList, bizChatConversationFmUI.f186312m);
        }
    }
}
