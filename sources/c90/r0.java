package c90;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.mm.ui.mvvm.uic.conversation.recent.d1;
import d35.f3;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.o4;
import d35.w2;
import d90.e1;
import d90.k1;
import java.util.List;

@cv4.b
/* loaded from: classes.dex */
public final class r0 extends bv4.w implements e1 {
    public Intent aa(AppCompatActivity activity, String title, String chatroomName, List selectedMemberList, List allUserNameList) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        kotlin.jvm.internal.o.g(selectedMemberList, "selectedMemberList");
        kotlin.jvm.internal.o.g(allUserNameList, "allUserNameList");
        m2.j("MicroMsg.MvvmSelectContactFeatureService", "createChooseChatRoomMemberIntent title:" + title + " chatroomName:" + chatroomName + " selectedMemberList:" + selectedMemberList + " allUserNameList:" + allUserNameList, null);
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", title);
        intent.putExtra("list_attr", 64);
        intent.putExtra("chatroomName", chatroomName);
        intent.putExtra("chatroommemberlist", ph5.n0.e0(allUserNameList, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("already_select_contact", ph5.n0.e0(selectedMemberList, ",", null, null, 0, null, null, 62, null));
        d05.j0.a(intent, o4.class);
        d05.j0.a(intent, e35.p.class);
        d05.j0.a(intent, e35.k.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        return intent;
    }

    public Intent da(AppCompatActivity activity, String title, String chatroomName, List selectedMemberList, List allUserNameList, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        kotlin.jvm.internal.o.g(selectedMemberList, "selectedMemberList");
        kotlin.jvm.internal.o.g(allUserNameList, "allUserNameList");
        m2.j("MicroMsg.MvvmSelectContactFeatureService", "createChooseLocalChatRoomMemberIntent title:" + title + " chatroomName:" + chatroomName + " selectedMemberList:" + selectedMemberList + " allUserNameList:" + allUserNameList, null);
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", title);
        intent.putExtra("list_attr", 64);
        intent.putExtra("chatroomName", chatroomName);
        intent.putExtra("chatroommemberlist", ph5.n0.e0(allUserNameList, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("always_select_contact", ph5.n0.e0(selectedMemberList, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("addGroupManager", z16);
        d05.j0.a(intent, o4.class);
        d05.j0.a(intent, e35.z.class);
        d05.j0.a(intent, e35.k.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        return intent;
    }

    public Intent fa(AppCompatActivity activity, String title, boolean z16, List list) {
        int i16;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", title);
        d05.j0.a(intent, g35.b.class);
        d05.j0.a(intent, g35.d.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        if (list != null) {
            intent.putExtra("already_select_contact", x8.c1(list, ","));
        }
        if (z16) {
            i16 = 64;
        } else {
            h5.e();
            i16 = h5.f193825a;
        }
        intent.putExtra("list_attr", i16);
        intent.putExtra("KEY_NEED_SEAR_HEADER", false);
        return intent;
    }

    public Intent ga(AppCompatActivity activity, String title, boolean z16, List list) {
        int i16;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", title);
        d05.j0.a(intent, h35.b.class);
        d05.j0.a(intent, h35.c.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        if (list != null) {
            intent.putExtra("already_select_contact", x8.c1(list, ","));
        }
        if (z16) {
            i16 = 64;
        } else {
            h5.e();
            i16 = h5.f193825a;
        }
        intent.putExtra("list_attr", i16);
        intent.putExtra("KEY_NEED_SEAR_HEADER", false);
        return intent;
    }

    public Intent ma(AppCompatActivity activity, String title) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(title, "title");
        m2.j("MicroMsg.MvvmSelectContactFeatureService", "createQuickSendRedPacketRecentConversationIntent title:".concat(title), null);
        Intent intent = new Intent(activity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", title);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.r0.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.class);
        d05.j0.a(intent, d1.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        return intent;
    }

    public Intent sa(Context context, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) MvvmContactListUI.class);
        String string = context.getString(R.string.ig7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        intent.putExtra("titile", string);
        if (z17) {
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.d.class);
        } else {
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.h.class);
        }
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.r0.class);
        d05.j0.a(intent, d1.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.class);
        if (z18) {
            ((bc) ((k1) bv4.n0.c(k1.class))).getClass();
            intent.putExtra("KEY_IS_SUPPORT_FORWARD_TYPE_WXWORK", dc.k());
            ((bc) ((k1) bv4.n0.c(k1.class))).getClass();
            intent.putExtra("KEY_IS_SUPPORT_FORWARD_TYPE_WXWORK_LOCAL", dc.j());
        }
        intent.putExtra("KOrientation", 1);
        if (z16) {
            d05.j0.a(intent, c35.g0.class);
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.n0.class);
            intent.putExtra("max_limit_num", 9);
            intent.putExtra("too_many_member_tip_string", context.getString(R.string.ifr, 9));
        }
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.q.class);
        d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.f.class);
        intent.putExtra("INTENT_KEY_PUSH_DOWN_OUT_ANIMATION", true);
        return intent;
    }
}
