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
import vv2.c6;

/* loaded from: classes9.dex */
public class MyChatRoomListView extends MRecyclerView {

    /* renamed from: j2 */
    public static final /* synthetic */ int f130597j2 = 0;
    public Context Y1;
    public x3 Z1;

    /* renamed from: a2 */
    public long f130598a2;

    /* renamed from: b2 */
    public long f130599b2;

    /* renamed from: c2 */
    public final List f130600c2;

    /* renamed from: d2 */
    public LocalMyChatRoom f130601d2;

    /* renamed from: e2 */
    public boolean f130602e2;

    /* renamed from: f2 */
    public boolean f130603f2;

    /* renamed from: g2 */
    public final IListener f130604g2;

    /* renamed from: h2 */
    public final IListener f130605h2;

    /* renamed from: i2 */
    public final IListener f130606i2;

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView$1 */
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
                MyChatRoomListView myChatRoomListView = MyChatRoomListView.this;
                myChatRoomListView.f130601d2 = localMyChatRoom;
                myChatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView$2 */
    public class AnonymousClass2 extends IListener<ChatRoomJoinOrQuitEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 841969243;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChatRoomJoinOrQuitEvent chatRoomJoinOrQuitEvent = (ChatRoomJoinOrQuitEvent) iEvent;
            int i16 = chatRoomJoinOrQuitEvent.f51384g.f212458a;
            if (i16 == 1) {
                MyChatRoomListView.this.getClass();
                return false;
            }
            if (i16 != 2) {
                return false;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new t3(this, chatRoomJoinOrQuitEvent));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView$3 */
    public class AnonymousClass3 extends IListener<ShowMultiTaskEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -722797207;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            u3 u3Var = new u3(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(u3Var, 1000L, false);
            return false;
        }
    }

    public MyChatRoomListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130600c2 = new LinkedList();
        this.f130602e2 = false;
        this.f130603f2 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f130604g2 = new IListener<GetChatRoomMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView.1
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
                    MyChatRoomListView myChatRoomListView = MyChatRoomListView.this;
                    myChatRoomListView.f130601d2 = localMyChatRoom;
                    myChatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
                }
                return false;
            }
        };
        this.f130605h2 = new AnonymousClass2(b0Var2);
        this.f130606i2 = new AnonymousClass3(b0Var2);
        j1(context);
    }

    public final void j1(Context context) {
        this.Y1 = context;
        Activity activity = (Activity) context;
        this.f130598a2 = activity.getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130599b2 = activity.getIntent().getLongExtra("game_report_ssid", 0L);
        this.f130602e2 = activity.getIntent().getBooleanExtra("game_from_chatroom_detail", false);
        this.f130603f2 = !kotlin.jvm.internal.o.b(((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).da(iw1.d0.clicfg_game_center_exp_group_list_fold_android, "0"), "0");
        if (this.f130602e2) {
            k1();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(1);
        setLayoutManager(linearLayoutManager);
        setItemAnimator(new o1());
        x3 x3Var = new x3(this, this.f130603f2);
        this.Z1 = x3Var;
        setAdapter(x3Var);
        f(new v3(this));
    }

    public final void k1() {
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
        this.f130605h2.alive();
        this.f130604g2.alive();
        this.f130606i2.alive();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f130605h2.dead();
        this.f130604g2.dead();
        this.f130606i2.dead();
        j1.a();
        if (this.f130601d2 != null) {
            GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
            ve veVar = gamePBCacheEvent.f51714g;
            veVar.f214351a = 2;
            veVar.f214352b = "cache_my_chatroom";
            try {
                veVar.f214353c = this.f130601d2.toByteArray();
            } catch (IOException unused) {
            }
            gamePBCacheEvent.e();
        }
    }

    public void setMyChatroomListener(y3 y3Var) {
    }

    public MyChatRoomListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130600c2 = new LinkedList();
        this.f130602e2 = false;
        this.f130603f2 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f130604g2 = new IListener<GetChatRoomMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView.1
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
                    MyChatRoomListView myChatRoomListView = MyChatRoomListView.this;
                    myChatRoomListView.f130601d2 = localMyChatRoom;
                    myChatRoomListView.Z1.x(localMyChatRoom.my_chatroom_info_list);
                }
                return false;
            }
        };
        this.f130605h2 = new AnonymousClass2(b0Var2);
        this.f130606i2 = new AnonymousClass3(b0Var2);
        j1(context);
    }
}
