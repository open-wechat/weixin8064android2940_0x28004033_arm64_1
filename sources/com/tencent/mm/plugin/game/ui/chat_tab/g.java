package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f132829d;

    public g(h hVar) {
        this.f132829d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        View view2;
        ChatRoomTabUI chatRoomTabUI = this.f132829d.f132831d;
        int i16 = chatRoomTabUI.f132666t;
        int i17 = chatRoomTabUI.f132668v;
        int i18 = chatRoomTabUI.f132667u;
        boolean z16 = chatRoomTabUI.f132669w;
        chatRoomTabUI.getClass();
        af0.c.b("MicroMsg.ChatRoomTabUI", "get chat unread count: %d,  notifyUnreadCount:%d, hasChatRoomUnreadMsg:%b", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        ea.i iVarK = chatRoomTabUI.f132661o.getmTabs().k(0);
        if (iVarK != null && (view2 = iVarK.f219940f) != null) {
            TextView textView = (TextView) view2.findViewById(R.id.nvo);
            View viewFindViewById = iVarK.f219940f.findViewById(R.id.nvn);
            if (i16 > 0) {
                if (iVarK.a()) {
                    ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().J2(1);
                    if (i18 > 0) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setVisibility(8);
                        chatRoomTabUI.f132663q.P();
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setVisibility(8);
                    }
                } else {
                    textView.setText(String.valueOf(i16));
                    textView.setVisibility(0);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (i18 > 0) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(8);
                chatRoomTabUI.f132663q.P();
            } else {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(8);
            }
        }
        ea.i iVarK2 = chatRoomTabUI.f132661o.getmTabs().k(1);
        if (iVarK2 == null || (view = iVarK2.f219940f) == null) {
            return;
        }
        TextView textView2 = (TextView) view.findViewById(R.id.nvo);
        View viewFindViewById2 = iVarK2.f219940f.findViewById(R.id.nvn);
        if (i17 > 0) {
            if (i17 > 99) {
                textView2.setText("99+");
            } else {
                textView2.setText(String.valueOf(i17));
            }
            textView2.setVisibility(0);
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (z16) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(8);
            return;
        }
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal8 = je0.c.f279565a;
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/ui/chat_tab/ChatRoomTabUI", "resetUnreadMsg", "(IIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView2.setVisibility(8);
    }
}
