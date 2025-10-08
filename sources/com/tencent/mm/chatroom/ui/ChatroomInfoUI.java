package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveTipsBarEvent;
import com.tencent.mm.autogen.events.GetChatRoomInfoDetailEvent;
import com.tencent.mm.autogen.events.NotifyChatRoomStatusChangeEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatSpecialAttentionLogStruct;
import com.tencent.mm.chatroom.ui.preference.RoomCardPreference;
import com.tencent.mm.plugin.newtips.NewTipPreference;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.repairer.config.profile.RepairerConfigChatroomInfoSearch;
import com.tencent.mm.repairer.config.profile.RepairerConfigOplogOpt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.m80;
import wq4.oh5;
import wq4.qc4;

@rg0.a2
/* loaded from: classes7.dex */
public class ChatroomInfoUI extends MMPreference implements com.tencent.mm.modelbase.u0, ht4.x0, ht4.o0, wv0.a, pm.b {
    public static boolean Y;
    public boolean A;
    public String B;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public com.tencent.mm.storage.e2 G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f60762J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean P;
    public String Q;
    public String R;
    public final IListener S;
    public final IListener T;
    public com.tencent.mm.roomsdk.model.factory.a U;
    public com.tencent.mm.sdk.platformtools.e4 V;
    public int W;
    public View X;

    /* renamed from: e */
    public ProgressDialog f60763e = null;

    /* renamed from: f */
    public ProgressDialog f60764f = null;

    /* renamed from: g */
    public boolean f60765g = false;

    /* renamed from: h */
    public boolean f60766h = true;

    /* renamed from: i */
    public com.tencent.mm.ui.base.preference.r f60767i;

    /* renamed from: m */
    public boolean f60768m;

    /* renamed from: n */
    public com.tencent.mm.storage.d3 f60769n;

    /* renamed from: o */
    public boolean f60770o;

    /* renamed from: p */
    public final com.tencent.mm.sdk.platformtools.q3 f60771p;

    /* renamed from: q */
    public RoomCardPreference f60772q;

    /* renamed from: r */
    public Preference f60773r;

    /* renamed from: s */
    public Preference f60774s;

    /* renamed from: t */
    public ContactListExpandPreference f60775t;

    /* renamed from: u */
    public CheckBoxPreference f60776u;

    /* renamed from: v */
    public CheckBoxPreference f60777v;

    /* renamed from: w */
    public KeyValuePreference f60778w;

    /* renamed from: x */
    public KeyValuePreference f60779x;

    /* renamed from: y */
    public NewTipPreference f60780y;

    /* renamed from: z */
    public SharedPreferences f60781z;

    /* renamed from: com.tencent.mm.chatroom.ui.ChatroomInfoUI$2 */
    public class AnonymousClass2 extends IListener<GetChatRoomInfoDetailEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 944120930;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            GetChatRoomInfoDetailEvent getChatRoomInfoDetailEvent = (GetChatRoomInfoDetailEvent) iEvent;
            if (!(getChatRoomInfoDetailEvent instanceof GetChatRoomInfoDetailEvent)) {
                return false;
            }
            String str = getChatRoomInfoDetailEvent.f51728g.f213277a;
            ChatroomInfoUI chatroomInfoUI = ChatroomInfoUI.this;
            if (!com.tencent.mm.sdk.platformtools.x8.D0(str, chatroomInfoUI.B)) {
                return false;
            }
            chatroomInfoUI.a7();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.chatroom.ui.ChatroomInfoUI$3 */
    public class AnonymousClass3 extends IListener<NotifyChatRoomStatusChangeEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -692279828;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyChatRoomStatusChangeEvent notifyChatRoomStatusChangeEvent = (NotifyChatRoomStatusChangeEvent) iEvent;
            if (!(notifyChatRoomStatusChangeEvent instanceof NotifyChatRoomStatusChangeEvent)) {
                return false;
            }
            String str = notifyChatRoomStatusChangeEvent.f51884g.f213288a;
            ChatroomInfoUI chatroomInfoUI = ChatroomInfoUI.this;
            if (!com.tencent.mm.sdk.platformtools.x8.D0(str, chatroomInfoUI.B)) {
                return false;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(chatroomInfoUI.B, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "Get contact from db return null.(username : %s)", chatroomInfoUI.B);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "try to refresh footer.", null);
            chatroomInfoUI.runOnUiThread(new e0(this));
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static class LocalHistoryInfo implements Parcelable {
        public static final Parcelable.Creator<LocalHistoryInfo> CREATOR = new g1();

        /* renamed from: d */
        public String f60790d;

        /* renamed from: e */
        public String f60791e;

        /* renamed from: f */
        public String f60792f;

        /* renamed from: g */
        public int f60793g;

        /* renamed from: h */
        public int f60794h;

        /* renamed from: i */
        public String f60795i;

        /* renamed from: m */
        public String f60796m;

        /* renamed from: n */
        public String f60797n;

        /* renamed from: o */
        public int f60798o;

        /* renamed from: p */
        public int f60799p;

        public LocalHistoryInfo(Parcel parcel) {
            this.f60790d = parcel.readString();
            this.f60791e = parcel.readString();
            this.f60792f = parcel.readString();
            this.f60793g = parcel.readInt();
            this.f60794h = parcel.readInt();
            this.f60795i = parcel.readString();
            this.f60796m = parcel.readString();
            this.f60797n = parcel.readString();
            this.f60798o = parcel.readInt();
            this.f60799p = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "LocalHistoryInfo{fileid='" + this.f60790d + "', aeskey='" + this.f60791e + "', filemd5='" + this.f60792f + "', filelength=" + this.f60793g + ", msgsount=" + this.f60794h + ", newFormatFileid='" + this.f60795i + "', newFormatAeskey='" + this.f60796m + "', newFormatFilemd5='" + this.f60797n + "', newFormatFilelength=" + this.f60798o + ", newFormatMsgsount=" + this.f60799p + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f60790d);
            parcel.writeString(this.f60791e);
            parcel.writeString(this.f60792f);
            parcel.writeInt(this.f60793g);
            parcel.writeInt(this.f60794h);
            parcel.writeString(this.f60795i);
            parcel.writeString(this.f60796m);
            parcel.writeString(this.f60797n);
            parcel.writeInt(this.f60798o);
            parcel.writeInt(this.f60799p);
        }
    }

    public ChatroomInfoUI() {
        this.f60770o = xp4.u1.L > xp4.u1.K;
        this.f60771p = new s(this, Looper.getMainLooper());
        this.f60781z = null;
        this.C = false;
        this.F = false;
        this.G = null;
        this.H = true;
        this.I = false;
        this.f60762J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.P = false;
        this.Q = "";
        this.R = null;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.S = new IListener<GetChatRoomInfoDetailEvent>(b0Var) { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 944120930;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetChatRoomInfoDetailEvent getChatRoomInfoDetailEvent = (GetChatRoomInfoDetailEvent) iEvent;
                if (!(getChatRoomInfoDetailEvent instanceof GetChatRoomInfoDetailEvent)) {
                    return false;
                }
                String str = getChatRoomInfoDetailEvent.f51728g.f213277a;
                ChatroomInfoUI chatroomInfoUI = ChatroomInfoUI.this;
                if (!com.tencent.mm.sdk.platformtools.x8.D0(str, chatroomInfoUI.B)) {
                    return false;
                }
                chatroomInfoUI.a7();
                return false;
            }
        };
        this.T = new AnonymousClass3(b0Var2);
        this.U = null;
        this.V = null;
        this.W = 0;
    }

    public static void N6(ChatroomInfoUI chatroomInfoUI, boolean z16) throws Throwable {
        String strAa;
        chatroomInfoUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 3, 2, chatroomInfoUI.B);
        Y = false;
        if (z16) {
            chatroomInfoUI.f60763e = tw4.e1.P(chatroomInfoUI, chatroomInfoUI.getString(R.string.yv), chatroomInfoUI.getString(R.string.zq), true, true, new p(chatroomInfoUI));
        }
        if (Y) {
            strAa = null;
        } else {
            strAa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(chatroomInfoUI.f60769n.h1());
        }
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String str = chatroomInfoUI.B;
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 16);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            km.l0.e(chatroomInfoUI.B);
            nt0.g9.h(chatroomInfoUI.f60769n.h1(), new c1(chatroomInfoUI, chatroomInfoUI, chatroomInfoUI.f60769n.h1()));
        } else {
            ProgressDialog progressDialog = chatroomInfoUI.f60763e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            tw4.e1.K(chatroomInfoUI, false, chatroomInfoUI.getString(R.string.kk_, strAa), null, chatroomInfoUI.getString(R.string.fs8), chatroomInfoUI.getString(R.string.b96), new q(chatroomInfoUI), new r(chatroomInfoUI), -1, R.color.ch);
        }
    }

    public static void O6(ChatroomInfoUI chatroomInfoUI) {
        chatroomInfoUI.getClass();
        ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).aa(chatroomInfoUI.B);
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String str = chatroomInfoUI.B;
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
        nt0.q1.d(chatroomInfoUI.B, null, chatroomInfoUI.getResources().getString(R.string.hql), false, "", 0);
        ((rd5.t0) rd5.t0.f344539d).B(new h0(chatroomInfoUI));
    }

    public static void P6(ChatroomInfoUI chatroomInfoUI, ns4.f fVar) {
        String str;
        String string = chatroomInfoUI.getString(R.string.t1);
        str = "";
        if (fVar != null) {
            String str2 = fVar.f314070b;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            str = str2 != null ? str2 : "";
            string = fVar.f314071c;
            String string2 = chatroomInfoUI.getString(R.string.t1);
            if (string == null) {
                string = string2;
            }
        }
        tw4.e1.r(chatroomInfoUI, string, str);
    }

    public static void Q6(ChatroomInfoUI chatroomInfoUI, String str) {
        chatroomInfoUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "doDeleteChatroom", null);
        nt0.g9.h(chatroomInfoUI.B, new d1(chatroomInfoUI, chatroomInfoUI, str));
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String str2 = chatroomInfoUI.B;
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(str2, 15);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().k(chatroomInfoUI.B);
        String str3 = chatroomInfoUI.B;
        if (nt0.s1.B(str3)) {
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            if (o3VarFa.j0(str3)) {
                o3VarFa.k(str3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "deleteWholeChatroom RoomName not exist:[" + str3 + "]", null);
            }
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().x0(str3);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "deleteWholeChatroom: room:[" + str3 + "]", null);
        }
        yi0.c cVarAa = ((n40.k) ((o40.i) bv4.n0.c(o40.i.class))).aa();
        String str4 = chatroomInfoUI.B;
        int iDelete = ((xu4.a0) ((yi0.e) cVarAa).f437028d).delete("LiveTipsBar", "hostRoomId= ? ", new String[]{str4});
        if (iDelete < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiveTipsBarStorage", "deleteByHostRoomId failed, hostRoomId:%s, result%d", str4, Integer.valueOf(iDelete));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveTipsBarStorage", "deleteByHostRoomId, hostRoomId:%s, result%d", str4, Integer.valueOf(iDelete));
        }
        FinderLiveTipsBarEvent finderLiveTipsBarEvent = new FinderLiveTipsBarEvent();
        dl.dc dcVar = finderLiveTipsBarEvent.f51645g;
        dcVar.f212593a = 2;
        dcVar.f212594b = chatroomInfoUI.B;
        finderLiveTipsBarEvent.e();
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.setComponent(new ComponentName(chatroomInfoUI.getPackageName(), "com.tencent.mm.ui.LauncherUI"));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(chatroomInfoUI, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "doDeleteChatroom", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        chatroomInfoUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(chatroomInfoUI, "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "doDeleteChatroom", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        chatroomInfoUI.finish();
    }

    public static com.tencent.mm.ui.widget.dialog.o3 j7(Context context, String str, String str2, CharSequence charSequence, CharSequence charSequence2, b1 b1Var) {
        View viewInflate = ad.b(context).inflate(R.layout.sc, (ViewGroup) null);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.c__);
        Drawable drawable = context.getDrawable(R.drawable.aoe);
        if (drawable != null) {
            int iH = is4.a.h(context, R.dimen.cs);
            drawable.setBounds(0, 0, iH, iH);
            checkBox.setCompoundDrawables(drawable, null, null, null);
        }
        ((TextView) viewInflate.findViewById(R.id.czv)).setText(str);
        ((TextView) viewInflate.findViewById(R.id.sre)).setText(str2);
        CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(R.id.c__);
        b1Var.a(checkBox2);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 1, 0);
        o3Var.m(charSequence, charSequence2);
        o3Var.u(context.getResources().getColor(R.color.a0c));
        o3Var.o(2);
        o3Var.j(viewInflate);
        int iH2 = is4.a.h(context, R.dimen.cz);
        LinearLayout linearLayout = o3Var.f198546r;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), iH2, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        c0 c0Var = new c0(o3Var);
        d0 d0Var = new d0(o3Var, b1Var, checkBox2);
        o3Var.D = c0Var;
        o3Var.E = d0Var;
        o3Var.A();
        return o3Var;
    }

    public final void M6(String str) {
        int iO = ((com.tencent.mm.ui.base.preference.h0) this.f60767i).o(str);
        ListView listView = getListView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iO));
        Collections.reverse(arrayList);
        ie0.a.d(listView, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "MatteHighLightItem", "(Ljava/lang/String;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        listView.smoothScrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(listView, "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "MatteHighLightItem", "(Ljava/lang/String;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new q0(this, iO), 10L);
    }

    public final int R6(int i16) {
        com.tencent.mm.storage.d3 d3Var;
        if (!com.tencent.mm.ui.contact.h5.f() || (d3Var = this.f60769n) == null) {
            return i16;
        }
        String strH1 = d3Var.h1();
        return (com.tencent.mm.storage.d3.d4(strH1) || com.tencent.mm.storage.d3.e4(strH1) || nt0.b2.C(strH1)) ? i16 | TPMediaCodecProfileLevel.HEVCMainTierLevel62 : i16 & (-16777217);
    }

    public final void S6() {
        if (this.f60765g || this.f60775t == null) {
            return;
        }
        this.f60770o = false;
        if (this.f60768m) {
            ((rd5.t0) rd5.t0.f344539d).g(new k(this));
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.B);
        ContactListExpandPreference contactListExpandPreference = this.f60775t;
        String str = this.B;
        boolean z16 = this.f60770o;
        xp4.d2 d2Var = new xp4.d2() { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI$$a
            @Override // xp4.d2
            public final void a() {
                final ChatroomInfoUI chatroomInfoUI = this.f60782a;
                boolean z17 = ChatroomInfoUI.Y;
                chatroomInfoUI.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI$$d
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z18 = ChatroomInfoUI.Y;
                        ChatroomInfoUI chatroomInfoUI2 = chatroomInfoUI;
                        chatroomInfoUI2.getClass();
                        xp4.u1.L = xp4.u1.K;
                        chatroomInfoUI2.p7();
                        chatroomInfoUI2.k7();
                        chatroomInfoUI2.c7();
                    }
                });
            }
        };
        zw.f fVar = contactListExpandPreference.L;
        if (fVar != null) {
            xp4.t1 t1Var = (xp4.t1) fVar;
            t1Var.f426123j = str;
            xp4.u1 u1Var = t1Var.f426119f;
            u1Var.f426152z = true;
            u1Var.f426135f = linkedList;
            u1Var.F = z16;
            u1Var.f426134e = d2Var;
            t1Var.a(str);
        }
        getListView().postOnAnimation(new Runnable() { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI$$b
            @Override // java.lang.Runnable
            public final void run() {
                ChatroomInfoUI chatroomInfoUI = this.f60783d;
                chatroomInfoUI.getListView().smoothScrollToPositionFromTop(((com.tencent.mm.ui.base.preference.h0) chatroomInfoUI.f60767i).o("roominfo_contact_anchor"), 0, 0);
            }
        });
    }

    public final void T6() {
        if (!this.f60768m) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10170, "1");
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.B);
            linkedList.add(nt0.w1.s());
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ",");
            Intent intent = new Intent();
            intent.putExtra("titile", getString(R.string.fw));
            intent.putExtra("list_type", 0);
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", R6(com.tencent.mm.ui.contact.h5.f193828d));
            intent.putExtra("always_select_contact", strC1);
            intent.putExtra("create_group_recommend", true);
            intent.putExtra("block_contact", com.tencent.mm.sdk.platformtools.x8.J1(com.tencent.mm.ui.contact.h5.c(), ","));
            d05.j0.a(intent, um.f0.class);
            d05.j0.a(intent, d35.d1.class);
            d05.j0.a(intent, b35.g1.class);
            d05.j0.a(intent, b35.i.class);
            d05.j0.a(intent, d35.s3.class);
            d05.j0.a(intent, d35.j4.class);
            d05.j0.a(intent, d35.s.class);
            d05.j0.a(intent, d35.f3.class);
            d05.j0.a(intent, d35.w2.class);
            d05.j0.a(intent, d35.l2.class);
            oq4.l.u(this, ".ui.mvvm.MvvmContactListUI", intent, null);
            return;
        }
        boolean z16 = com.tencent.mm.storage.d3.A4(this.B) && !nt0.b2.C(this.f60769n.h1());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 7L, 1L, true);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = this.B;
        ((hw.a) iVar).getClass();
        List listM = nt0.s1.m(str);
        String strC12 = com.tencent.mm.sdk.platformtools.x8.c1(listM, ",");
        if (listM != null) {
            this.D = ((LinkedList) listM).size();
        }
        Intent intent2 = new Intent();
        intent2.putExtra("titile", getString(R.string.fx));
        intent2.putExtra("list_type", 1);
        com.tencent.mm.ui.contact.h5.e();
        intent2.putExtra("list_attr", R6(com.tencent.mm.ui.contact.h5.f193827c));
        intent2.putExtra("always_select_contact", strC12);
        intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        intent2.putExtra("KBlockOpenImFav", z16);
        intent2.putExtra("chatroomName", this.B);
        intent2.putExtra("block_contact", com.tencent.mm.sdk.platformtools.x8.J1(com.tencent.mm.ui.contact.h5.c(), ","));
        if (z16) {
            d05.j0.a(intent2, um.w0.class);
            d05.j0.a(intent2, um.i0.class);
        } else {
            d05.j0.a(intent2, um.f0.class);
            d05.j0.a(intent2, d35.d1.class);
        }
        d05.j0.a(intent2, b35.a0.class);
        d05.j0.a(intent2, b35.g1.class);
        d05.j0.a(intent2, b35.i.class);
        d05.j0.a(intent2, d35.s3.class);
        d05.j0.a(intent2, d35.j4.class);
        d05.j0.a(intent2, d35.s.class);
        d05.j0.a(intent2, d35.f3.class);
        d05.j0.a(intent2, d35.l3.class);
        d05.j0.a(intent2, d35.w2.class);
        d05.j0.a(intent2, d35.l2.class);
        d05.j0.a(intent2, d35.j.class);
        oq4.l.v(this, ".ui.mvvm.MvvmContactListUI", intent2, 1);
    }

    public final void U6() throws ClassNotFoundException {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 8L, 1L, true);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = this.B;
        ((hw.a) iVar).getClass();
        List listM = nt0.s1.m(str);
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(listM, ",");
        this.D = ((LinkedList) listM).size();
        Intent intent = new Intent();
        intent.putExtra("RoomInfo_Id", this.B);
        intent.putExtra("Is_Chatroom", true);
        intent.putExtra("Chatroom_member_list", strC1);
        intent.putExtra("room_member_count", this.D);
        intent.putExtra("Is_RoomOwner", this.C);
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193827c);
        intent.putExtra("room_name", this.f60769n.h1());
        intent.putExtra("room_owner_name", this.G.field_roomowner);
        intent.setClass(this, SelectDelMemberUI.class);
        startActivityForResult(intent, 7);
    }

    @Override // wv0.a
    public void V1(String str, String str2, String str3) {
        ContactListExpandPreference contactListExpandPreference;
        if (this.f60765g || !str.equals(this.B) || (contactListExpandPreference = this.f60775t) == null) {
            return;
        }
        contactListExpandPreference.E();
    }

    public final void V6(String str) throws Throwable {
        String strAa;
        km.l0.e(this.B);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 4, 2, this.B);
        long jP0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().r7(this.B).P0();
        m80 m80Var = new m80();
        oh5 oh5Var = new oh5();
        String str2 = this.B;
        if (str2 == null) {
            str2 = "";
        }
        oh5Var.f406577d = str2;
        oh5Var.f406578e = true;
        m80Var.f404751d = oh5Var;
        m80Var.f404753f = jP0;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(8, m80Var));
        this.P = false;
        i7();
        if (this.P) {
            strAa = null;
        } else {
            strAa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(this.f60769n.h1());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            W6(this.B, str);
        } else {
            Z6();
            tw4.e1.K(this, false, getString(R.string.kka, strAa), null, getString(R.string.fs8), getString(R.string.i4a), new i0(this), new j0(this, str), -1, R.color.ch);
        }
    }

    public void W6(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "delete chatroom %s", str);
        if (qy1.d.g().c(new RepairerConfigOplogOpt()) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "QuitChatRoom without delete", null);
            this.U = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).a(str, false);
        } else {
            this.U = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).a(str, true);
        }
        com.tencent.mm.roomsdk.model.factory.a aVar = this.U;
        aVar.f181771d = new m0(this, str, str2);
        aVar.b();
    }

    public final void X6(boolean z16, String str) throws Throwable {
        String str2 = this.B;
        if (str2 == null || str2.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomInfoUI", "quitChatRoom : invalid args", null);
            return;
        }
        if (z16) {
            TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
            talkRoomServerEvent.f52222g.f213550b = true;
            talkRoomServerEvent.e();
        }
        if (!((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().j0(this.B)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomInfoUI", "quitChatRoom : room[" + this.B + "] is not exist", null);
            return;
        }
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        V6(str);
        t50.q qVar = (t50.q) bv4.n0.c(t50.q.class);
        String str3 = this.B;
        ((t50.t) qVar).getClass();
        ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).Fa(str3);
    }

    public final void Y6(int i16, String str) throws Throwable {
        if (i16 != 0) {
            return;
        }
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        V6(str);
        t50.q qVar = (t50.q) bv4.n0.c(t50.q.class);
        String str2 = this.B;
        ((t50.t) qVar).getClass();
        ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).Fa(str2);
    }

    public final void Z6() {
        ProgressDialog progressDialog = this.f60764f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    public final void a7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "[doChatroomDetailCgi] :%s", this.B);
        com.tencent.mm.roomsdk.model.factory.a aVarM = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(this.B).m(this.B);
        aVarM.f181769b = new m(this);
        aVarM.b();
    }

    public void b7(long j16) {
        ((rd5.t0) rd5.t0.f344539d).g(new u0(this, j16));
    }

    @Override // pm.b
    public void c1() {
        r7();
        com.tencent.mm.storage.e2 e2Var = this.G;
        if (e2Var != null) {
            this.D = e2Var.J0().size();
        }
        k7();
    }

    public final void c7() {
        if (this.X != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "hideBottomCollapseMemberView", null);
            View view = this.X;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "hideBottomCollapseMemberView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "hideBottomCollapseMemberView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    public final void d7() {
        if (this.f60765g) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_name", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_qr_code", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("manage_room", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("see_room_member", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_card", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_upgrade_entry", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("chatroom_info_chexboxes", true);
            ((um.m) component(um.m.class)).T3(this.E, this.f60765g);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_nickname", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_openim_about", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("roominfo_contact_anchor_small_category", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_clear_chatting_history", true);
            setMMTitle(getString(R.string.i50));
        }
    }

    public final boolean e7() {
        return !(com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("WeComWatchMemberEntry"), 0) == 1) && nt0.b2.C(this.B);
    }

    public final boolean f7() {
        com.tencent.mm.storage.d3 d3Var = this.f60769n;
        if (d3Var != null) {
            if (this.f60768m) {
                this.E = d3Var.T == 0;
            } else {
                this.E = nt0.b2.N(d3Var);
            }
        }
        return this.E;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        onNotifyChange((String) obj, null);
    }

    public final boolean g7() {
        com.tencent.mm.storage.e2 e2Var = this.G;
        return e2Var != null && e2Var.S0();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.bj;
    }

    public final void h7() {
        if (xp4.u1.L <= xp4.u1.K) {
            return;
        }
        if (this.X == null) {
            this.X = LayoutInflater.from(this).inflate(R.layout.dyw, (ViewGroup) null);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.jlw);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            relativeLayout.addView(this.X, layoutParams);
            this.X.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI$$e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z16 = ChatroomInfoUI.Y;
                    ChatroomInfoUI chatroomInfoUI = this.f60786d;
                    chatroomInfoUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/chatroom/ui/ChatroomInfoUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chatroomInfoUI, array);
                    chatroomInfoUI.S6();
                    ie0.a.h(chatroomInfoUI, "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        if (this.X != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "showBottomCollapseMemberView", null);
            View view = this.X;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "showBottomCollapseMemberView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/ChatroomInfoUI", "showBottomCollapseMemberView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.X.post(new Runnable() { // from class: com.tencent.mm.chatroom.ui.ChatroomInfoUI$$f
                @Override // java.lang.Runnable
                public final void run() {
                    ChatroomInfoUI chatroomInfoUI = this.f60787d;
                    chatroomInfoUI.X.requestLayout();
                    chatroomInfoUI.X.invalidate();
                }
            });
        }
    }

    @Override // pm.b
    public void i1() {
        if (!this.f60765g && this.f60775t != null) {
            if (this.f60768m) {
                p7();
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(this.B);
                this.f60775t.W(this.B, linkedList, this.f60770o);
            }
            this.f60775t.E();
        }
        boolean zB = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).b(this.B);
        if (g7()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_manager_view", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("manage_room", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("manage_room", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_manager_view", !zB);
        }
        if (this.f60765g) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("manage_room", true);
        }
        k7();
        if (com.tencent.mm.storage.d3.h4(this.B)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_manager_view", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f60767i).notifyDataSetChanged();
    }

    public final void i7() {
        ProgressDialog progressDialog = this.f60764f;
        if (progressDialog == null) {
            this.f60764f = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, false, new k0(this));
        } else {
            progressDialog.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0360  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.ChatroomInfoUI.initView():void");
    }

    public final void k7() {
        boolean z16 = (!g7() && this.D > xp4.u1.K) || (g7() && this.D > xp4.u1.K - 1);
        if (qy1.d.g().c(new RepairerConfigChatroomInfoSearch()) != 1) {
            if (!z16) {
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("see_room_member", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", true);
                return;
            } else {
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("see_room_member", this.f60765g);
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", true);
                this.f60774s.S(getString(R.string.iee));
                return;
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("see_room_member", true);
        if (!z16 || this.f60765g) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", true);
        } else if (xp4.u1.L > xp4.u1.K) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("expand_room_member", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("collapse_room_member", true);
        }
    }

    public final void l7() {
        this.f60769n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.B, true);
        ((um.m) component(um.m.class)).f374181d = this.f60769n;
    }

    public final void m7() {
        if (this.f60781z == null) {
            this.f60781z = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        com.tencent.mm.storage.d3 d3Var = this.f60769n;
        if (d3Var != null) {
            if (this.f60768m) {
                this.E = d3Var.T == 0;
            } else {
                this.E = nt0.b2.N(d3Var);
            }
        }
        String string = this.E ? getResources().getString(R.string.blb) : "";
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((sm.a) d05.z.f207384a.a(activity).a(sm.a.class)).setValue("is_mute", string);
        if (this.E) {
            setTitleMuteIconVisibility(0);
            if (this.f60776u != null) {
                this.f60781z.edit().putBoolean("room_notify_new_msg", true).commit();
            }
        } else {
            setTitleMuteIconVisibility(8);
            if (this.f60776u != null) {
                this.f60781z.edit().putBoolean("room_notify_new_msg", false).commit();
            }
        }
        if (nt0.s1.v()) {
            ((um.m) component(um.m.class)).T3(this.E, this.f60765g);
        } else {
            q7(this.E);
        }
        ((um.m) component(um.m.class)).P3(this.E);
        ((com.tencent.mm.ui.base.preference.h0) this.f60767i).notifyDataSetChanged();
    }

    public final void n7() {
        if (this.f60769n == null || this.f60772q == null) {
            return;
        }
        String strD = nt0.s1.d(this.B);
        if (strD == null || strD.length() <= 0) {
            this.f60772q.Q = false;
        } else {
            RoomCardPreference roomCardPreference = this.f60772q;
            roomCardPreference.Q = true;
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            roomCardPreference.M = com.tencent.mm.pluginsdk.ui.span.a0.i(this, strD);
        }
        l7();
        String strS0 = this.f60769n.S0();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strS0) && strS0.length() <= 50) {
            String strL2 = this.f60769n.l2();
            RoomCardPreference roomCardPreference2 = this.f60772q;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            if (strL2.length() <= 0) {
                strL2 = getString(R.string.iy8);
            }
            ((w90.e) xVar).getClass();
            roomCardPreference2.L = com.tencent.mm.pluginsdk.ui.span.a0.i(this, strL2);
        } else {
            this.f60772q.L = getString(R.string.i4x);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f60767i).notifyDataSetChanged();
    }

    public final void o7() {
        if (this.f60769n == null || this.f60773r == null) {
            return;
        }
        l7();
        String strS0 = this.f60769n.S0();
        if (!(!com.tencent.mm.sdk.platformtools.x8.K0(strS0) && strS0.length() <= 50)) {
            this.f60773r.P(getString(R.string.i4x));
            return;
        }
        String strK2 = this.f60769n.k2();
        Preference preference = this.f60773r;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        if (strK2.length() <= 0) {
            strK2 = getString(R.string.iy8);
        }
        ((w90.e) xVar).getClass();
        preference.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, strK2));
        com.tencent.mm.ui.base.preference.r rVar = this.f60767i;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (i17 != -1) {
                ((ap3.e) ((r53.t3) bv4.n0.c(r53.t3.class))).aa(3);
                return;
            } else {
                if (intent == null) {
                    return;
                }
                new pm.n(this, this.B, intent.getStringExtra("Select_Contact"), (LocalHistoryInfo) intent.getParcelableExtra("select_record_msg_info"), intent.getLongExtra("select_record_fake_msg_id", 0L), this);
                return;
            }
        }
        if (i16 == 2) {
            if (i17 == -1) {
                finish();
                return;
            }
            return;
        }
        if (i16 == 4) {
            if (i17 == -1) {
                String stringExtra2 = intent.getStringExtra("room_name");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    return;
                }
                new UpdateSearchIndexAtOnceEvent().e();
                this.f60769n.U1(stringExtra2);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().l0(this.f60769n);
                o7();
                return;
            }
            return;
        }
        if (i16 != 5) {
            if (i16 == 6) {
                if (i17 == -1) {
                    n7();
                    return;
                }
                return;
            }
            if (i16 != 7) {
                if (i16 == 10 && intent != null && intent.getBooleanExtra("dismiss_chatroom", false)) {
                    finish();
                    return;
                }
                return;
            }
            if (intent == null || (stringExtra = intent.getStringExtra("Select_Contact")) == null || stringExtra.equals("")) {
                return;
            }
            com.tencent.mm.roomsdk.model.factory.a aVarB = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(this.B).b(this.B, com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")), 0);
            aVarB.f181769b = new n0(this);
            aVarB.f181770c = new o0(this);
            aVarB.c(this, getString(R.string.yv), getString(R.string.i4_), true, true, new p0(this, aVarB));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ContactListExpandPreference contactListExpandPreference;
        super.onConfigurationChanged(configuration);
        if (this.f60765g || (contactListExpandPreference = this.f60775t) == null) {
            return;
        }
        contactListExpandPreference.E();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0028  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.ChatroomInfoUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ContactListExpandPreference contactListExpandPreference;
        if (!this.f60765g && (contactListExpandPreference = this.f60775t) != null) {
            contactListExpandPreference.getClass();
        }
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).a(this);
        }
        rg0.j1.u().d().e(this);
        h15.a.b();
        rg0.j1.n().f345592b.s(480, this);
        this.S.dead();
        this.T.dead();
        if (rg0.j1.a()) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().remove(this);
        }
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).f(this);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.V;
        if (e4Var != null) {
            e4Var.d();
        }
        xp4.u1.L = xp4.u1.K;
        this.f60770o = false;
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.storage.d3.E4(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "onNotifyChange event:" + str, null);
            if (this.f60768m && str.equals(this.B)) {
                rg0.j1.e().j(new w0(this));
            }
            i1();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.storage.e2 e2Var;
        super.onPause();
        if (this.F && this.f60768m && (e2Var = this.G) != null) {
            String str = this.B;
            boolean z16 = this.A;
            Map map = nt0.s1.f314448a;
            e2Var.field_isShowname = z16 ? 1 : 0;
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2Var, new String[0]);
            String strS = nt0.w1.s();
            ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).d(str, strS, z16).b();
            qc4 qc4Var = new qc4();
            qc4Var.f408198d = str;
            qc4Var.f408199e = strS;
            qc4Var.f408200f = 1;
            qc4Var.f408201g = z16 ? 1 : 2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(49, qc4Var));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0113  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r25, com.tencent.mm.ui.base.preference.Preference r26) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 3289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.ChatroomInfoUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0048  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.ChatroomInfoUI.onResume():void");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType(), null);
        this.D = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(this.B);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
    }

    public final void p7() {
        if (this.f60765g || this.f60775t == null) {
            return;
        }
        if (this.f60768m) {
            ((rd5.t0) rd5.t0.f344539d).g(new i(this));
        } else {
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.B);
            this.f60775t.W(this.B, linkedList, this.f60770o);
        }
    }

    public final void q7(boolean z16) {
        if (!com.tencent.mm.storage.d3.A4(this.B)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_special_follow_member", true);
            ((um.m) component(um.m.class)).M3(true);
            return;
        }
        if (e7()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_special_follow_member", true);
            ((um.m) component(um.m.class)).M3(true);
            return;
        }
        if (this.f60765g) {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_special_follow_member", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f60767i).m("room_special_follow_member", !z16);
        }
        ((um.m) component(um.m.class)).M3(!z16);
        if (!z16 || this.M) {
            return;
        }
        this.M = true;
        ChatSpecialAttentionLogStruct chatSpecialAttentionLogStruct = new ChatSpecialAttentionLogStruct();
        chatSpecialAttentionLogStruct.f52944d = 1;
        chatSpecialAttentionLogStruct.f52945e = chatSpecialAttentionLogStruct.b("roomUsername", this.B, true);
        chatSpecialAttentionLogStruct.k();
    }

    public final void r7() {
        if (this.f60768m) {
            int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(this.B);
            this.D = iAa;
            if (iAa == 0) {
                setMMTitle(getString(R.string.i78));
            } else {
                setMMTitle(getString(R.string.fc0, getString(R.string.i78), Integer.valueOf(this.D)));
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(sm.a.class);
        hashSet.add(um.m.class);
    }
}
