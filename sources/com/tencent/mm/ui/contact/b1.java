package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMChatRoomLogStruct;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import wq4.i70;
import wq4.sj5;

/* loaded from: classes7.dex */
public class b1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f193680d;

    public b1(ChatroomContactUI chatroomContactUI) {
        this.f193680d = chatroomContactUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ChatroomContactUI chatroomContactUI = this.f193680d;
        w45.u uVar = chatroomContactUI.f193416o;
        Object objValueOf = uVar;
        if (uVar != null) {
            objValueOf = Boolean.valueOf(uVar.f388960x);
        }
        Objects.toString(objValueOf);
        String str3 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
        if (i16 < chatroomContactUI.f193409e.getHeaderViewsCount()) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int headerViewsCount = i16 - chatroomContactUI.f193409e.getHeaderViewsCount();
        w45.u uVar2 = chatroomContactUI.f193416o;
        if (uVar2 == null || !uVar2.f388960x) {
            com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) chatroomContactUI.f193415n.getItem(headerViewsCount);
            if (d3Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactUI", "position=%s cont is null", Integer.valueOf(headerViewsCount));
                ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            if (com.tencent.mm.storage.d3.h4(d3Var.h1())) {
                OpenIMChatRoomLogStruct openIMChatRoomLogStruct = new OpenIMChatRoomLogStruct();
                openIMChatRoomLogStruct.p(d3Var.h1());
                openIMChatRoomLogStruct.f56867e = 2L;
                openIMChatRoomLogStruct.k();
            }
            String strH1 = d3Var.h1();
            if (strH1 != null && strH1.length() > 0) {
                if (com.tencent.mm.storage.d3.b4(strH1)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactUI", "error, 4.5 do not contain this contact %s", strH1);
                } else {
                    Intent intent = new Intent(chatroomContactUI.getContext(), (Class<?>) ChattingUI.class);
                    intent.putExtra("Chat_User", strH1);
                    intent.putExtra("Chat_Mode", 1);
                    intent.putExtra("finish_direct", true);
                    intent.putExtra("specific_chat_from_scene", 10);
                    intent.putExtra("chat_from_scene_for_group_chats", 4);
                    AppCompatActivity context = chatroomContactUI.getContext();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI", "dealSelectContact", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context, "com/tencent/mm/ui/contact/ChatroomContactUI", "dealSelectContact", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean zP = uVar2.p(headerViewsCount);
        if (chatroomContactUI.f193416o.v(headerViewsCount)) {
            w45.u uVar3 = chatroomContactUI.f193416o;
            iw0.r rVar = chatroomContactUI.f193413i;
            String strG = rVar != null ? rVar.g() : "";
            uVar3.getClass();
            uVar3.x(new w45.o(uVar3, strG));
            str = "onItemClick";
        } else if (zP) {
            sj5 sj5VarU = chatroomContactUI.f193416o.u(headerViewsCount);
            String str4 = sj5VarU.f409907d.f406577d;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str4, true);
            if (d3VarN.u2()) {
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", str4);
                intent2.putExtra("Contact_Scene", 3);
                if (str4 != null && str4.length() > 0) {
                    if (d3VarN.o2()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str4.concat(",3"));
                    }
                    f1.c(intent2, str4);
                    oq4.l.j(chatroomContactUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                }
                str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
                str = "onItemClick";
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("Contact_User", sj5VarU.f409907d.f406577d);
                intent3.putExtra("Contact_Alias", sj5VarU.f409920t);
                intent3.putExtra("Contact_Nick", sj5VarU.f409908e.f406577d);
                intent3.putExtra("Contact_Signature", sj5VarU.f409915o);
                str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
                intent3.putExtra("Contact_RegionCode", com.tencent.mm.storage.e9.q(sj5VarU.A, sj5VarU.f409913m, sj5VarU.f409914n));
                intent3.putExtra("Contact_Sex", sj5VarU.f409911h);
                intent3.putExtra("Contact_VUser_Info", sj5VarU.f409918r);
                intent3.putExtra("Contact_VUser_Info_Flag", sj5VarU.f409917q);
                intent3.putExtra("Contact_KWeibo_flag", sj5VarU.f409922v);
                intent3.putExtra("Contact_KWeibo", sj5VarU.f409919s);
                intent3.putExtra("Contact_KWeiboNick", sj5VarU.f409921u);
                intent3.putExtra("Contact_KSnsIFlag", sj5VarU.f409926z.f399500d);
                str = "onItemClick";
                intent3.putExtra("Contact_KSnsBgId", sj5VarU.f409926z.f399502f);
                intent3.putExtra("Contact_KSnsBgUrl", sj5VarU.f409926z.f399501e);
                i70 i70Var = sj5VarU.C;
                if (i70Var != null) {
                    try {
                        intent3.putExtra("Contact_customInfo", i70Var.toByteArray());
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatroomContactUI", e16, "", new Object[0]);
                    }
                }
                if ((sj5VarU.f409917q & 8) > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str4 + ",3");
                }
                oq4.l.j(chatroomContactUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
            }
            str3 = str2;
        } else {
            str = "onItemClick";
            com.tencent.mm.storage.d3 item = chatroomContactUI.f193416o.getItem(headerViewsCount);
            if (item == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactUI", "on Contact ListView ItemClick, the item contact shoud not be null. count:%d, pos:%d ", Integer.valueOf(chatroomContactUI.f193416o.getCount()), Integer.valueOf(headerViewsCount));
                ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", str, "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            str3 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            b9.a(chatroomContactUI.f193413i.g(), 9, 3, headerViewsCount + 1);
            String strH12 = item.h1();
            if (com.tencent.mm.storage.d3.h4(strH12)) {
                OpenIMChatRoomLogStruct openIMChatRoomLogStruct2 = new OpenIMChatRoomLogStruct();
                openIMChatRoomLogStruct2.p(strH12);
                openIMChatRoomLogStruct2.f56867e = 2L;
                openIMChatRoomLogStruct2.k();
            }
            Intent intent4 = new Intent(chatroomContactUI.getContext(), (Class<?>) ChattingUI.class);
            intent4.putExtra("Chat_User", strH12);
            intent4.putExtra("finish_direct", true);
            intent4.putExtra("Chat_Mode", 1);
            AppCompatActivity context2 = chatroomContactUI.getContext();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$8", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/ChatroomContactUI$8", "android/widget/AdapterView$OnItemClickListener", str, str3);
    }
}
