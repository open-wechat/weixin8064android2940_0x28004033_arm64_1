package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.co6;
import wq4.do6;

/* loaded from: classes7.dex */
public class l2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180086d;

    public l2(ChatFooter chatFooter) {
        this.f180086d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180086d;
        if (chatFooter.f179746q5 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "newVoice2TxtOptimiseLayout onClick: voiceAddr is null", null);
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (chatFooter.V1) {
            chatFooter.F1.hideSoftInputFromWindow(chatFooter.D3.getWindowToken(), 0);
        }
        if (chatFooter.f179732o4 && com.tencent.mm.sdk.platformtools.x8.K0(chatFooter.f179733o5)) {
            View view2 = chatFooter.H3;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            chatFooter.f179728n5 = chatFooter.D3.getText().toString();
            com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
            String str = chatFooter.f179728n5;
            eVar.getClass();
            try {
                co6 co6Var = new co6();
                co6Var.f396617d = com.tencent.mm.protobuf.g.a(str, rv.f32703b);
                co6Var.f396618e = 1;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 8542;
                lVar.f66576c = "/cgi-bin/micromsg-bin/voicetextsimplify";
                lVar.f66574a = co6Var;
                lVar.f66575b = new do6();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                iVar.j().s(new com.tencent.mm.plugin.transvoice.model.b(eVar, str));
                chatFooter.f179764t5.c(500L, 500L);
                chatFooter.D3.setText("");
                View view3 = chatFooter.f179717l4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                chatFooter.U3.setEnabled(false);
                chatFooter.S3.setEnabled(false);
                com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
                gVar.f165424v++;
                gVar.E = 2;
                String str2 = chatFooter.f179728n5;
                if (str2 != null) {
                    gVar.F = str2.length();
                }
            } catch (UnsupportedEncodingException e16) {
                throw new RuntimeException(e16);
            }
        } else {
            if (!chatFooter.f179787x3) {
                View view4 = chatFooter.H3;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            String str3 = chatFooter.f179732o4 ? chatFooter.f179733o5 : chatFooter.f179728n5;
            ((HashMap) chatFooter.f179713k5).put(Integer.valueOf(chatFooter.f179782w5), str3);
            chatFooter.D3.setText(str3);
            if (chatFooter.f179732o4) {
                com.tencent.mm.plugin.transvoice.model.g gVar2 = chatFooter.f179744q3;
                gVar2.f165424v++;
                gVar2.E = 2;
            } else {
                View view5 = chatFooter.f179717l4;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.plugin.transvoice.model.g gVar3 = chatFooter.f179744q3;
                gVar3.f165425w++;
                gVar3.E = 3;
            }
        }
        boolean z16 = !chatFooter.f179732o4;
        chatFooter.f179732o4 = z16;
        chatFooter.K3.setText((CharSequence) ((HashMap) (z16 ? chatFooter.f179718l5 : chatFooter.f179723m5)).get(Integer.valueOf(chatFooter.f179782w5)));
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
