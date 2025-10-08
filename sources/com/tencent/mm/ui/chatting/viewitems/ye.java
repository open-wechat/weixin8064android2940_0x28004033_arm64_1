package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupLiveShareCardStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class ye implements nh0.a {

    /* renamed from: a */
    public final /* synthetic */ long f193118a;

    /* renamed from: b */
    public final /* synthetic */ g0 f193119b;

    /* renamed from: c */
    public final /* synthetic */ nx4.c f193120c;

    /* renamed from: d */
    public final /* synthetic */ String f193121d;

    public ye(af afVar, long j16, g0 g0Var, nx4.c cVar, String str) {
        this.f193118a = j16;
        this.f193119b = g0Var;
        this.f193120c = cVar;
        this.f193121d = str;
    }

    @Override // nh0.a
    public void a(long j16, int i16) {
        if (this.f193118a == j16) {
            nx4.c cVar = this.f193120c;
            g0 g0Var = this.f193119b;
            if (i16 == 1) {
                df dfVar = (df) g0Var;
                dfVar.f190809c.setText(cVar.g().getResources().getString(R.string.i43));
                View view = dfVar.f190810d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = dfVar.f190811e;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            com.tencent.mm.ui.report.g0 g0Var2 = com.tencent.mm.ui.report.g0.f196499a;
            String chatName = this.f193121d;
            kotlin.jvm.internal.o.g(chatName, "chatName");
            HashSet hashSet = com.tencent.mm.ui.report.g0.f196500b;
            if (!hashSet.contains(Long.valueOf(j16))) {
                hashSet.add(Long.valueOf(j16));
                GroupLiveShareCardStruct groupLiveShareCardStruct = new GroupLiveShareCardStruct();
                groupLiveShareCardStruct.f55542d = groupLiveShareCardStruct.b("ChatName", chatName, true);
                groupLiveShareCardStruct.f55544f = 1L;
                groupLiveShareCardStruct.f55545g = System.currentTimeMillis();
                groupLiveShareCardStruct.f55546h = groupLiveShareCardStruct.b("LiveIDList", String.valueOf(j16), true);
                boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_card_flashing, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomCardFlashingSwitch: " + zNa, null);
                groupLiveShareCardStruct.f55543e = zNa ? 1L : 2L;
                groupLiveShareCardStruct.k();
            }
            df dfVar2 = (df) g0Var;
            dfVar2.f190809c.setText(cVar.g().getResources().getString(R.string.i44));
            boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_card_flashing, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomCardFlashingSwitch: " + zNa2, null);
            if (zNa2) {
                View view3 = dfVar2.f190810d;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = dfVar2.f190811e;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view5 = dfVar2.f190810d;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = dfVar2.f190811e;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgShareLive$ChattingItemAppMsgShareLiveFrom$1", "onLiveStatusCallback", "(JI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
