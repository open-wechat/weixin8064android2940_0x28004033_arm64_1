package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class s2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180208d;

    public s2(ChatFooter chatFooter) {
        this.f180208d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InputMethodManager inputMethodManager;
        EditText editText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$61", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180208d;
        if (chatFooter.U3.getVisibility() == 0 && 8 == chatFooter.T3.getVisibility()) {
            String string = chatFooter.D3.getText().toString();
            if (chatFooter.Q != null && !com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                chatFooter.f179727n4 = false;
                int i16 = chatFooter.f179782w5;
                com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
                gVar.f165415m = i16;
                gVar.f165419q = string.length();
                if (1 == gVar.f165422t) {
                    gVar.b(8);
                } else {
                    gVar.b(5);
                }
                nq4.i iVar = nq4.i.f313373a;
                boolean zA = iVar.a(iVar.g());
                s53.z zVar = chatFooter.f179793y2;
                if (zA) {
                    chatFooter.f179786x2 = chatFooter.D2.c();
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(zVar, null);
                } else {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(zVar);
                }
                if (ChatFooter.g(chatFooter, string)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "newVoice2txtSendTxtBtn click ifInterceptQuoteMsg", null);
                } else {
                    chatFooter.Q.d(string);
                }
                chatFooter.Q.n();
                List list = chatFooter.f179758s5;
                if (!com.tencent.mm.sdk.platformtools.x8.L0(list)) {
                    ArrayList arrayList2 = (ArrayList) list;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "cgiReport size = %s", Integer.valueOf(arrayList2.size()));
                    com.tencent.mm.storage.c cVarG0 = com.tencent.mm.model.newabtest.a0.da().G0("100235");
                    int iO = cVarG0.isValid() ? com.tencent.mm.sdk.platformtools.x8.O((String) cVarG0.y0().get("MMVoipVadOn"), 0) : 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "cgiReport: abTestFlag = [%s]", Integer.valueOf(iO));
                    String strValueOf = String.valueOf(iO);
                    jw0.d dVar = chatFooter.f179752r5;
                    dVar.getClass();
                    rg0.j1.e().j(new jw0.c(dVar, new ArrayList(list), string, strValueOf, 10));
                    arrayList2.clear();
                }
                if (com.tencent.mm.ui.o9.c(chatFooter.getContext()) && (inputMethodManager = chatFooter.F1) != null && (editText = chatFooter.D3) != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$61", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
