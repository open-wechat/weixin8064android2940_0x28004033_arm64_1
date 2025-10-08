package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ap extends vo {
    /* JADX WARN: Removed duplicated region for block: B:76:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.ui.chatting.viewitems.vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.ui.chatting.viewitems.g0 r24, com.tencent.mm.ui.chatting.adapter.q r25, nx4.c r26, com.tencent.mm.storage.i8 r27, java.lang.String r28) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 951
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ap.a(com.tencent.mm.ui.chatting.viewitems.g0, com.tencent.mm.ui.chatting.adapter.q, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.vo
    public void b(g0 g0Var, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        String string;
        boolean z16;
        String string2;
        wo woVar = (wo) g0Var;
        string = "";
        if (woVar.f192989d != null) {
            z16 = true;
            if ((i8Var.F & 262144) != 0) {
                String strG2 = i8Var.g2();
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                string = cVar.g().getResources().getString(R.string.igs, strG2 != null ? strG2 : "");
            } else if (fp3.f.f(i8Var)) {
                String strG22 = i8Var.g2();
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                string2 = cVar.g().getResources().getString(R.string.igs, strG22 != null ? strG22 : "");
            }
            z16 = false;
            string2 = string;
        } else {
            z16 = false;
            string2 = string;
        }
        if (woVar.f192989d != null) {
            if (TextUtils.isEmpty(string2)) {
                View view = woVar.f192989d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemSysMsgTemplate", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemSysMsgTemplate", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = woVar.f192989d;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemSysMsgTemplate", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemSysMsgTemplate", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = woVar.f192990e;
                if (textView != null) {
                    textView.setText(string2);
                }
            }
        }
        ProgressBar progressBar = woVar.uploadingPB;
        if (progressBar != null) {
            if (z16) {
                progressBar.setVisibility(0);
            } else {
                progressBar.setVisibility(8);
            }
        }
    }
}
