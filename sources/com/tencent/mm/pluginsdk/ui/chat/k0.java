package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class k0 implements gw0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180070a;

    public k0(ChatFooter chatFooter) {
        this.f180070a = chatFooter;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        ChatFooter chatFooter = this.f180070a;
        com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
        ((ArrayList) chatFooter.f179758s5).clear();
        if (!com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            ((ArrayList) chatFooter.f179758s5).addAll(list);
        }
        if (!chatFooter.f179776v5) {
            chatFooter.f179776v5 = true;
            chatFooter.D3.setFocusable(true);
            chatFooter.D3.setFocusableInTouchMode(true);
            chatFooter.D3.requestFocus();
            chatFooter.D3.setCursorVisible(true);
        }
        com.tencent.mm.plugin.transvoice.model.e eVar2 = chatFooter.f179746q5;
        if (eVar2 != null && !eVar2.f165399r) {
            chatFooter.f179770u5.removeMessages(5000);
            chatFooter.f179770u5.sendEmptyMessageDelayed(5000, 5000L);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strArr[0])) {
            return;
        }
        ((HashMap) chatFooter.f179713k5).put(Integer.valueOf(chatFooter.f179782w5), strArr[0]);
        if (chatFooter.f179713k5 != null) {
            chatFooter.f179744q3.f165418p = strArr[0].length();
        }
        String str = strArr[0];
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void c(String str, boolean z16, boolean z17) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        ChatFooter chatFooter = this.f180070a;
        if (!zK0) {
            View view = chatFooter.f179717l4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$107", "onUpdateSimplify", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$107", "onUpdateSimplify", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            chatFooter.U3.setEnabled(true);
            chatFooter.S3.setEnabled(true);
        }
        if (!z16) {
            chatFooter.f179732o4 = true;
            if (chatFooter.f179746q5 != null) {
                chatFooter.f179744q3.E = 3;
            }
        }
        ((HashMap) chatFooter.f179713k5).put(Integer.valueOf(chatFooter.f179782w5), str);
        if (z17) {
            if (z16) {
                chatFooter.f179733o5 = str;
            }
            String str2 = chatFooter.f179733o5;
            if (str2 != null) {
                chatFooter.f179744q3.f165426x = str2.length();
                chatFooter.f179744q3.f165427y = !str.equals(chatFooter.f179728n5) ? 1 : 0;
                chatFooter.f179744q3.f165428z = System.currentTimeMillis();
                chatFooter.f179744q3.G = str.length();
            }
        }
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) throws Resources.NotFoundException {
        ChatFooter chatFooter = this.f180070a;
        chatFooter.D3.setImportantForAccessibility(0);
        com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
        if (eVar == null || eVar.f165399r) {
            return;
        }
        com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
        gVar.f165421s = 1;
        gVar.f165417o = System.currentTimeMillis();
        chatFooter.D3.requestFocus();
        chatFooter.f179776v5 = false;
        chatFooter.f179740p5 = false;
        chatFooter.f179770u5.removeMessages(5000);
        chatFooter.f179764t5.d();
        ChatFooter.d(chatFooter);
        ChatFooter.e(chatFooter);
        chatFooter.D3.setCursorVisible(false);
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        ChatFooter chatFooter = this.f180070a;
        com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
        gVar.f165421s = 0;
        gVar.f165417o = System.currentTimeMillis();
        chatFooter.f179740p5 = false;
        chatFooter.D3.setImportantForAccessibility(0);
    }

    @Override // gw0.b
    public void g() {
    }
}
