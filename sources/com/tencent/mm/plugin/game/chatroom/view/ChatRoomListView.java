package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.autogen.events.ChatRoomJoinOrQuitEvent;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.GetChatRoomMsgEvent;
import com.tencent.mm.autogen.events.ShowMultiTaskEvent;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.GetFirstEnterInfoRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetFirstEnterInfoResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom;
import com.tencent.mm.plugin.game.autogen.chatroom.WeappJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ve;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import vv2.c6;

/* loaded from: classes9.dex */
public class ChatRoomListView extends MRecyclerView implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m2 */
    public static final /* synthetic */ int f130494m2 = 0;
    public Context Y1;
    public j0 Z1;

    /* renamed from: a2 */
    public ChatRoomFooterView f130495a2;

    /* renamed from: b2 */
    public int f130496b2;

    /* renamed from: c2 */
    public long f130497c2;

    /* renamed from: d2 */
    public long f130498d2;

    /* renamed from: e2 */
    public final List f130499e2;

    /* renamed from: f2 */
    public JumpInfo f130500f2;

    /* renamed from: g2 */
    public GetCanJoinChatroomResponse f130501g2;

    /* renamed from: h2 */
    public LocalMyChatRoom f130502h2;

    /* renamed from: i2 */
    public boolean f130503i2;

    /* renamed from: j2 */
    public final IListener f130504j2;

    /* renamed from: k2 */
    public final IListener f130505k2;

    /* renamed from: l2 */
    public final IListener f130506l2;

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView$1 */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends IListener<GetChatRoomMsgEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -2093822894;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            GetChatRoomMsgEvent getChatRoomMsgEvent = (GetChatRoomMsgEvent) iEvent;
            synchronized (this) {
                byte[] bArr = getChatRoomMsgEvent.f51729g.f213416a;
                LocalMyChatRoom localMyChatRoom = new LocalMyChatRoom();
                try {
                    localMyChatRoom.parseFrom(bArr);
                } catch (IOException unused) {
                }
                ChatRoomListView chatRoomListView = ChatRoomListView.this;
                chatRoomListView.f130502h2 = localMyChatRoom;
                chatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView$2 */
    public class AnonymousClass2 extends IListener<ChatRoomJoinOrQuitEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 841969243;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChatRoomJoinOrQuitEvent chatRoomJoinOrQuitEvent = (ChatRoomJoinOrQuitEvent) iEvent;
            int i16 = chatRoomJoinOrQuitEvent.f51384g.f212458a;
            ((rd5.t0) rd5.t0.f344539d).B(new c0(this, chatRoomJoinOrQuitEvent));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView$3 */
    public class AnonymousClass3 extends IListener<ShowMultiTaskEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -722797207;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            d0 d0Var = new d0(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(d0Var, 1000L, false);
            return false;
        }
    }

    public ChatRoomListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130499e2 = new LinkedList();
        this.f130503i2 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f130504j2 = new IListener<GetChatRoomMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -2093822894;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetChatRoomMsgEvent getChatRoomMsgEvent = (GetChatRoomMsgEvent) iEvent;
                synchronized (this) {
                    byte[] bArr = getChatRoomMsgEvent.f51729g.f213416a;
                    LocalMyChatRoom localMyChatRoom = new LocalMyChatRoom();
                    try {
                        localMyChatRoom.parseFrom(bArr);
                    } catch (IOException unused) {
                    }
                    ChatRoomListView chatRoomListView = ChatRoomListView.this;
                    chatRoomListView.f130502h2 = localMyChatRoom;
                    chatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
                }
                return false;
            }
        };
        this.f130505k2 = new AnonymousClass2(b0Var2);
        this.f130506l2 = new AnonymousClass3(b0Var2);
        l1(context);
    }

    public final synchronized void j1(GetCanJoinChatroomResponse getCanJoinChatroomResponse, boolean z16) {
        if (getCanJoinChatroomResponse == null) {
            return;
        }
        Object[] objArr = new Object[2];
        int size = 0;
        objArr[0] = Boolean.valueOf(z16);
        LinkedList<ChatroomRecInfo> linkedList = getCanJoinChatroomResponse.chatroom_info_list;
        if (linkedList != null) {
            size = linkedList.size();
        }
        objArr[1] = Integer.valueOf(size);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "attachRecommendData, useCache:%b  rec chatroom_info_list.size = %d", objArr);
        if (!getCanJoinChatroomResponse.show_entrance) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "show_entrance: false", null);
            mu2.b.f307118d.b();
            j0 j0Var = this.Z1;
            ((CopyOnWriteArrayList) j0Var.f130773d).clear();
            j0Var.notifyDataSetChanged();
            h1(this.f130495a2);
            return;
        }
        this.f130500f2 = getCanJoinChatroomResponse.create_jump_info;
        com.tencent.mm.game.report.g.f64197a.k(1003L, 2L, 1L, 0L, this.f130498d2, this.f130497c2, "", "", "");
        this.Z1.y(getCanJoinChatroomResponse.chatroom_info_list);
        if (getCanJoinChatroomResponse.ban_action_list != null) {
            ((LinkedList) this.f130499e2).clear();
            ((LinkedList) this.f130499e2).addAll(getCanJoinChatroomResponse.ban_action_list);
            this.f130495a2.c(getCanJoinChatroomResponse.find_more_chatroom_jump_info, getCanJoinChatroomResponse.chatroom_rank_jump_info);
        }
    }

    public void k1() {
        if (this.f130503i2) {
            return;
        }
        this.f130503i2 = true;
        if (x8.q1((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_GAME_CHAT_ROOM_FIRST_ENTER_INT, 0)) > 0) {
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getfirstenterinfo";
        lVar.f66577d = 5139;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66574a = new GetFirstEnterInfoRequest();
        lVar.f66575b = new GetFirstEnterInfoResponse();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new f0(this), false);
    }

    public final void l1(Context context) {
        this.Y1 = context;
        Activity activity = (Activity) context;
        this.f130497c2 = activity.getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130498d2 = activity.getIntent().getLongExtra("game_report_ssid", 0L);
        if (activity.getIntent().getBooleanExtra("game_from_chatroom_detail", false)) {
            n1();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(1);
        setLayoutManager(linearLayoutManager);
        setItemAnimator(null);
        j0 j0Var = new j0(this);
        this.Z1 = j0Var;
        setAdapter(j0Var);
        this.f130495a2 = new ChatRoomFooterView(this.Y1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "one min footer height:%d", Integer.valueOf(this.f130496b2));
        this.f130495a2.post(new e0(this));
    }

    public final void m1(int i16) {
        com.tencent.mm.game.report.g.f64197a.k(1004L, 0L, 1L, i16, this.f130498d2, this.f130497c2, "", "", "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_CHAT_ROOM_FIRST_ENTER_INT, 1);
    }

    public final void n1() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_GAME_CHAT_ROOM_MULTI_TASK_EDU_INT;
        int iQ1 = x8.q1((Integer) r2VarD.m(y2Var, 0));
        Activity activity = (Activity) this.Y1;
        if (iQ1 > 0 || activity.isFinishing() || activity.isDestroyed() || com.tencent.mm.plugin.game.commlib.i.b() == null || com.tencent.mm.plugin.game.commlib.i.b().f386777e == null || com.tencent.mm.plugin.game.commlib.i.b().f386777e.f386393e == null) {
            return;
        }
        vv2.p3 p3Var = com.tencent.mm.plugin.game.commlib.i.b().f386777e.f386393e;
        c6 c6Var = p3Var.f386677f;
        vv2.f3 f3Var = p3Var.f386678g;
        JumpInfo jumpInfo = new JumpInfo();
        jumpInfo.jump_url = p3Var.f386676e;
        jumpInfo.jump_type = p3Var.f386675d;
        if (c6Var != null) {
            WeappJumpInfo weappJumpInfo = new WeappJumpInfo();
            weappJumpInfo.appid = c6Var.f386320d;
            weappJumpInfo.path = c6Var.f386321e;
            jumpInfo.weapp_jump_info = weappJumpInfo;
        }
        if (f3Var != null) {
            HalfScreen halfScreen = new HalfScreen();
            halfScreen.screen_height_dp = f3Var.f386390e;
            halfScreen.screen_height_percent = f3Var.f386391f;
            halfScreen.type = f3Var.f386389d;
            jumpInfo.half_screen = halfScreen;
        }
        bu2.y.h(this.Y1, jumpInfo);
        rg0.j1.u().d().x(y2Var, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        rg0.j1.d().a(4631, this);
        this.f130505k2.alive();
        this.f130504j2.alive();
        this.f130506l2.alive();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rg0.j1.d().s(4631, this);
        this.f130505k2.dead();
        this.f130504j2.dead();
        this.f130506l2.dead();
        j1.a();
        if (this.f130501g2 != null) {
            GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
            ve veVar = gamePBCacheEvent.f51714g;
            veVar.f214351a = 2;
            veVar.f214352b = "cache_chatroom_recommend";
            try {
                veVar.f214353c = this.f130501g2.toByteArray();
            } catch (IOException unused) {
            }
            gamePBCacheEvent.e();
        }
        if (this.f130502h2 != null) {
            GamePBCacheEvent gamePBCacheEvent2 = new GamePBCacheEvent();
            ve veVar2 = gamePBCacheEvent2.f51714g;
            veVar2.f214351a = 2;
            veVar2.f214352b = "cache_my_chatroom";
            try {
                veVar2.f214353c = this.f130502h2.toByteArray();
            } catch (IOException unused2) {
            }
            gamePBCacheEvent2.e();
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 4631 && i16 == 0 && i17 == 0) {
            GetCanJoinChatroomResponse getCanJoinChatroomResponse = (GetCanJoinChatroomResponse) ((eu2.i) n1Var).f224014e.f66621b.f66604a;
            this.f130501g2 = getCanJoinChatroomResponse;
            j1(getCanJoinChatroomResponse, false);
        }
    }

    public ChatRoomListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130499e2 = new LinkedList();
        this.f130503i2 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f130504j2 = new IListener<GetChatRoomMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -2093822894;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetChatRoomMsgEvent getChatRoomMsgEvent = (GetChatRoomMsgEvent) iEvent;
                synchronized (this) {
                    byte[] bArr = getChatRoomMsgEvent.f51729g.f213416a;
                    LocalMyChatRoom localMyChatRoom = new LocalMyChatRoom();
                    try {
                        localMyChatRoom.parseFrom(bArr);
                    } catch (IOException unused) {
                    }
                    ChatRoomListView chatRoomListView = ChatRoomListView.this;
                    chatRoomListView.f130502h2 = localMyChatRoom;
                    chatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
                }
                return false;
            }
        };
        this.f130505k2 = new AnonymousClass2(b0Var2);
        this.f130506l2 = new AnonymousClass3(b0Var2);
        l1(context);
    }
}
