package com.tencent.mm.pluginsdk.ui.chat;

import android.os.Message;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c9 f180205a;

    public r8(c9 c9Var) {
        this.f180205a = c9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16;
        int i17;
        int i18 = message.what;
        c9 c9Var = this.f180205a;
        switch (i18) {
            case 20001:
                c9Var.d();
                break;
            case 20002:
                removeMessages(20001);
                break;
            case 20003:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SuggestEmoticonBubble", "show: %s", Boolean.valueOf(c9Var.f179938j));
                com.tencent.mm.sdk.platformtools.q3 q3Var = c9Var.f179954z;
                q3Var.removeMessages(20001);
                if (c9Var.f179938j) {
                    z8 z8Var = c9Var.f179941m;
                    ArrayList arrayList = c9Var.f179940l;
                    LinkedList linkedList = z8Var.f180365d;
                    linkedList.clear();
                    linkedList.addAll(arrayList);
                    z8Var.notifyDataSetChanged();
                    RecyclerView recyclerView = c9Var.f179939k;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble", "show", "()V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble", "show", "()V", "Undefined", "scrollToPosition", "(I)V");
                    int size = arrayList.size() + c9Var.f179948t;
                    if (size > 2) {
                        i16 = (int) (c9Var.f179931c * 2.5f);
                        i17 = c9Var.f179932d;
                    } else if (size == 2) {
                        i16 = c9Var.f179931c * 2;
                        i17 = c9Var.f179932d;
                    } else {
                        i16 = c9Var.f179931c;
                        i17 = c9Var.f179932d;
                    }
                    int i19 = i16 + (i17 * 2);
                    if (c9Var.f179933e.isShowing()) {
                        c9Var.f179933e.update(i19, -2);
                    } else {
                        c9Var.f179933e.setWidth(i19);
                        View view = c9Var.f179934f;
                        if (view != null) {
                            int[] iArr = new int[2];
                            view.getLocationInWindow(iArr);
                            c9Var.f179933e.showAtLocation(c9Var.f179934f, 0, iArr[0] - ((c9Var.f179933e.getWidth() - c9Var.f179934f.getWidth()) / 2), iArr[1] - c9Var.f179933e.getHeight());
                        }
                    }
                    if (size >= 3) {
                        q3Var.sendEmptyMessageDelayed(20001, 5000L);
                    } else {
                        q3Var.sendEmptyMessageDelayed(20001, 3000L);
                    }
                    StringBuilder sb6 = new StringBuilder();
                    long j16 = 0;
                    for (int i26 = 0; i26 < arrayList.size(); i26++) {
                        eq.p pVar = (eq.p) arrayList.get(i26);
                        eq.o oVar = pVar.f223065b;
                        if (oVar.f223060a == 1) {
                            j16 = oVar.f223062c;
                        }
                        HashMap map = new HashMap();
                        c9Var.b(map, pVar, i26);
                        sb6.append(map);
                        if (i26 != arrayList.size() - 1) {
                            sb6.append("#");
                        }
                    }
                    c9Var.f179951w = sb6.toString().replace(",", ";");
                    c9Var.f179949u.put("requestid", Long.valueOf(j16));
                    HashMap mapC = c9Var.c();
                    mapC.put("issue_emo_num", Integer.valueOf(arrayList.size()));
                    mapC.put("issue_emo_info", c9Var.f179951w);
                    c9Var.e("chat_emo_bubble", "view_exp", mapC);
                    c9Var.g(arrayList, c9Var.f179944p);
                    SuggestEmoiconStruct suggestEmoiconStruct = c9Var.f179943o;
                    suggestEmoiconStruct.f58077d = 0L;
                    suggestEmoiconStruct.k();
                    c9Var.f179944p = arrayList.size();
                    break;
                }
                break;
        }
    }
}
