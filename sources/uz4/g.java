package uz4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.en;
import gl.l4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes9.dex */
public final class g extends f0 {

    /* renamed from: i */
    public static final /* synthetic */ int f377214i = 0;

    /* renamed from: h */
    public final String f377215h = "FinderLiveGameTeamUpNotifyTmpl";

    @Override // uz4.f0, uz4.h0
    public void a(en enVar, Map values, i8 i8Var, nx4.c ui6) throws Resources.NotFoundException {
        int i16;
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(ui6, "ui");
        i iVar = enVar != null ? (i) enVar.a("TipsTempl_GamePurchaseRefund_Success") : null;
        String str = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        long jY = ah0.v.Y(str);
        String str2 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
        if (str2 == null) {
            str2 = "";
        }
        long jY2 = ah0.v.Y(str2);
        String str3 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_nonce_id");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.tips_id");
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_id");
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
        String str10 = str9 == null ? "" : str9;
        String str11 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.msg_type");
        String str12 = str11 != null ? str11 : "";
        m2.j(this.f377215h, "msgType: " + str12 + ", " + x8.D1(str12, 0), null);
        i iVar2 = iVar;
        f(values, ".msg.appmsg.extinfo.notifymsg", iVar, false, "", str8, ui6, jY, jY2, str4, i8Var, str10, str6, x8.D1(str12, 0));
        View view = iVar2.f377227e;
        if (view == null) {
            i16 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i16 = 0;
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = iVar2.f377223a;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        View view3 = iVar2.f377232j;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(i16)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = iVar2.f377230h;
        if (view4 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(i16)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpRefundTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveNotifyTmpl$FinderLiveNotifyHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // uz4.f0
    public String d() {
        return this.f377215h;
    }

    @Override // uz4.f0
    public void e(String str, long j16, long j17, l4 info, long j18, String tipsId, String noticeId, i iVar, String str2, int i16, String str3) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
    }
}
