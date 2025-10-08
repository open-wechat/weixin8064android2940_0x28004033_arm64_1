package com.tencent.mm.plugin.game.chatroom.channel;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.y;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.GetCurrentChannelEvent;
import com.tencent.mm.game.report.g;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import com.tencent.mm.plugin.game.autogen.chatroom.ChannelInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.SetChatroomMsgChosenRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.TopicInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgResponse;
import com.tencent.mm.plugin.game.chatroom.view.GameChatListView;
import com.tencent.mm.plugin.game.chatroom.view.GameChatRoomSelectView;
import com.tencent.mm.plugin.game.chatroom.view.f3;
import com.tencent.mm.plugin.game.chatroom.view.i3;
import com.tencent.mm.plugin.game.commlib.util.n;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.widget.dialog.o3;
import dl.d2;
import dl.ve;
import du2.k;
import du2.l;
import ea.i;
import ea.j;
import eu2.h;
import eu2.r;
import eu2.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import lu2.x;
import rd5.t0;
import rg0.j1;
import tw4.u7;

/* loaded from: classes9.dex */
public class ChatChannelPage extends LinearLayout implements l, u0 {

    /* renamed from: d */
    public Context f130317d;

    /* renamed from: e */
    public long f130318e;

    /* renamed from: f */
    public long f130319f;

    /* renamed from: g */
    public View f130320g;

    /* renamed from: h */
    public TabLayout f130321h;

    /* renamed from: i */
    public ViewGroup f130322i;

    /* renamed from: m */
    public a f130323m;
    private CustomViewPager mViewPager;

    /* renamed from: n */
    public k f130324n;

    /* renamed from: o */
    public int f130325o;

    /* renamed from: p */
    public boolean f130326p;

    /* renamed from: q */
    public String f130327q;

    /* renamed from: r */
    public ChannelInfo f130328r;

    /* renamed from: s */
    public o3 f130329s;

    /* renamed from: t */
    public boolean f130330t;

    /* renamed from: u */
    public int f130331u;

    /* renamed from: v */
    public final IListener f130332v;

    /* renamed from: w */
    public final IListener f130333w;

    /* renamed from: com.tencent.mm.plugin.game.chatroom.channel.ChatChannelPage$5 */
    public class AnonymousClass5 extends IListener<ChatRoomLocateInfoEvent> {
        public AnonymousClass5(y yVar) {
            super(yVar);
            this.__eventId = -409260457;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
            ChatChannelPage chatChannelPage = ChatChannelPage.this;
            d2 d2Var = ((ChatRoomLocateInfoEvent) iEvent).f51385g;
            chatChannelPage.e(d2Var.f212546a, d2Var.f212547b, d2Var.f212548c, d2Var.f212549d);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.channel.ChatChannelPage$6 */
    public class AnonymousClass6 extends IListener<GetCurrentChannelEvent> {
        public AnonymousClass6(y yVar) {
            super(yVar);
            this.__eventId = 891116138;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ((GetCurrentChannelEvent) iEvent).f51736g.f213992a = ChatChannelPage.this.f130325o;
            return false;
        }
    }

    public ChatChannelPage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130330t = false;
        this.f130331u = -1;
        b0 b0Var = b0.f50648d;
        this.f130332v = new IListener<ChatRoomLocateInfoEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.channel.ChatChannelPage.5
            public AnonymousClass5(y b0Var2) {
                super(b0Var2);
                this.__eventId = -409260457;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                ChatChannelPage chatChannelPage = ChatChannelPage.this;
                d2 d2Var = ((ChatRoomLocateInfoEvent) iEvent).f51385g;
                chatChannelPage.e(d2Var.f212546a, d2Var.f212547b, d2Var.f212548c, d2Var.f212549d);
                return false;
            }
        };
        this.f130333w = new IListener<GetCurrentChannelEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.channel.ChatChannelPage.6
            public AnonymousClass6(y b0Var2) {
                super(b0Var2);
                this.__eventId = 891116138;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((GetCurrentChannelEvent) iEvent).f51736g.f213992a = ChatChannelPage.this.f130325o;
                return false;
            }
        };
        Context context2 = getContext();
        this.f130317d = context2;
        this.f130318e = ((Activity) context2).getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130319f = ((Activity) this.f130317d).getIntent().getLongExtra("game_report_ssid", 0L);
        this.f130331u = ((Activity) this.f130317d).getIntent().getIntExtra("target_channel_id", -1);
        ((Activity) this.f130317d).getIntent().getLongExtra("target_seq", -1L);
        ((Activity) this.f130317d).getIntent().getBooleanExtra("is_real_time_room", false);
        LayoutInflater.from(this.f130317d).inflate(R.layout.ru, this);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.nts);
        this.f130322i = viewGroup;
        viewGroup.setOnClickListener(new b(this));
        this.mViewPager = (CustomViewPager) findViewById(R.id.p1t);
        this.f130323m = new a(((MMFragmentActivity) this.f130317d).getSupportFragmentManager());
    }

    public static void b(ChatChannelPage chatChannelPage, i iVar, boolean z16) {
        chatChannelPage.getClass();
        View view = iVar.f219940f;
        TextView textView = (TextView) view.findViewById(R.id.nv2);
        TextView textView2 = (TextView) view.findViewById(R.id.nvc);
        if (z16) {
            textView2.setVisibility(8);
        }
        textView.setTextColor(chatChannelPage.f130317d.getResources().getColor(z16 ? R.color.BW_100_Alpha_0_8 : R.color.BW_100_Alpha_0_5));
    }

    @Override // du2.l
    public void I(int i16) {
        a aVar = this.f130323m;
        if (aVar != null) {
            aVar.I(i16);
        }
    }

    public final void c() throws Resources.NotFoundException {
        this.f130325o = 0;
        this.f130321h.setVisibility(8);
        int count = this.f130323m.getCount();
        ((ArrayList) this.f130323m.f130337m).clear();
        ChatChannelFragment chatChannelFragment = new ChatChannelFragment(this.f130327q, this.f130331u);
        Channel channel = new Channel();
        channel.channel_id = 0;
        chatChannelFragment.f130303g = channel;
        chatChannelFragment.f130306m = 0;
        chatChannelFragment.f130304h = null;
        GameChatListView gameChatListView = chatChannelFragment.f130301e;
        if (gameChatListView != null) {
            gameChatListView.r1(0, null);
        }
        ((ArrayList) this.f130323m.f130337m).add(chatChannelFragment);
        if (this.mViewPager.getAdapter() == null) {
            this.mViewPager.setAdapter(this.f130323m);
        }
        if (count != 0) {
            this.f130323m.notifyDataSetChanged();
        }
        this.mViewPager.setCurrentItem(0);
    }

    public final View d(Channel channel) {
        View viewInflate = LayoutInflater.from(this.f130317d).inflate(R.layout.rt, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nv2);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.nvc);
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = channel.channel_id;
        if (!(i16 == 0)) {
            if (!(i16 == 1)) {
                stringBuffer.append("# ");
            }
        }
        stringBuffer.append(channel.name);
        textView.setText(stringBuffer);
        if (channel.unread_msg_count != 0) {
            textView2.setVisibility(0);
            textView2.setText("+" + channel.unread_msg_count);
        } else {
            textView2.setVisibility(8);
        }
        return viewInflate;
    }

    public void e(int i16, long j16, boolean z16, boolean z17) throws Resources.NotFoundException {
        ChatChannelFragment chatChannelFragmentB;
        GameChatListView gameChatListView;
        a aVar = this.f130323m;
        if (aVar == null || this.mViewPager == null) {
            return;
        }
        ChatChannelFragment chatChannelFragmentB2 = aVar.b(i16);
        int iIndexOf = chatChannelFragmentB2 != null ? ((ArrayList) aVar.f130337m).indexOf(chatChannelFragmentB2) : -1;
        if (iIndexOf < 0) {
            return;
        }
        this.mViewPager.setCurrentItem(iIndexOf);
        if (z17 || (chatChannelFragmentB = this.f130323m.b(i16)) == null || (gameChatListView = chatChannelFragmentB.f130301e) == null) {
            return;
        }
        gameChatListView.p1(j16, z16);
    }

    public void f() {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                GameChatListView gameChatListView = ((ChatChannelFragment) it.next()).f130301e;
                if (gameChatListView != null) {
                    gameChatListView.q1();
                }
            }
        }
    }

    public synchronized void g(String str, ChannelInfo channelInfo, boolean z16) {
        k kVar;
        if (channelInfo != null) {
            try {
                if (!x8.L0(channelInfo.channel_list)) {
                    ChannelInfo channelInfo2 = this.f130328r;
                    if (channelInfo2 != null && nu2.f.a(channelInfo2, channelInfo)) {
                        m2.j("GameChatRoom.ChatChannelPage", "setData channelInfo is same", null);
                        return;
                    }
                    m2.j("GameChatRoom.ChatChannelPage", "channel tab init", null);
                    this.f130328r = channelInfo;
                    this.f130326p = true;
                    boolean z17 = false;
                    this.f130321h.setVisibility(0);
                    this.f130321h.n();
                    this.f130321h.K.clear();
                    this.f130321h.a(new d(this));
                    this.mViewPager.addOnPageChangeListener(new j(this.f130321h));
                    if (this.f130323m.getCount() != 0 && (kVar = this.f130324n) != null) {
                        kVar.a(true, "");
                        this.f130324n.b(false, null, false);
                    }
                    int count = this.f130323m.getCount();
                    ((ArrayList) this.f130323m.f130337m).clear();
                    for (int i16 = 0; i16 < channelInfo.channel_list.size(); i16++) {
                        Channel channel = channelInfo.channel_list.get(i16);
                        int i17 = this.f130331u;
                        if (i17 == channel.channel_id) {
                            channelInfo.default_channel_id = i17;
                        }
                    }
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < channelInfo.channel_list.size()) {
                        Channel channel2 = channelInfo.channel_list.get(i18);
                        i iVarL = this.f130321h.l();
                        iVarL.f219940f = d(channel2);
                        iVarL.g();
                        this.f130321h.d(iVarL, z17);
                        ChatChannelFragment chatChannelFragment = new ChatChannelFragment(str, channelInfo.default_channel_id);
                        LinkedList<Channel> linkedList = channelInfo.channel_list;
                        chatChannelFragment.f130303g = channel2;
                        int i26 = channel2.channel_id;
                        chatChannelFragment.f130306m = i26;
                        chatChannelFragment.f130304h = linkedList;
                        GameChatListView gameChatListView = chatChannelFragment.f130301e;
                        if (gameChatListView != null) {
                            gameChatListView.r1(i26, linkedList);
                        }
                        ((ArrayList) this.f130323m.f130337m).add(chatChannelFragment);
                        int i27 = channelInfo.default_channel_id;
                        int i28 = channel2.channel_id;
                        if (i27 == i28) {
                            i19 = i18;
                        }
                        i18++;
                        g.f64197a.o(i18, 1L, this.f130319f, this.f130318e, i28);
                        iVarL.f219935a = Integer.valueOf(i18);
                        z17 = false;
                    }
                    if (count != 0) {
                        this.f130323m.notifyDataSetChanged();
                    }
                    this.mViewPager.setOffscreenPageLimit(20);
                    if (this.mViewPager.getAdapter() == null) {
                        this.mViewPager.setAdapter(this.f130323m);
                    }
                    this.f130321h.k(i19).b();
                    return;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        if (!z16) {
            c();
        }
    }

    public Channel getRookieChannel() {
        LinkedList<Channel> linkedList;
        ChannelInfo channelInfo = this.f130328r;
        if (channelInfo == null || (linkedList = channelInfo.channel_list) == null) {
            return null;
        }
        Iterator<Channel> it = linkedList.iterator();
        while (it.hasNext()) {
            Channel next = it.next();
            if (next.channel_id == 2) {
                return next;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j1.d().a(4383, this);
        j1.d().a(4569, this);
        j1.d().a(4989, this);
        j1.d().a(4565, this);
        this.f130332v.alive();
        this.f130333w.alive();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j1.d().s(4383, this);
        j1.d().s(4569, this);
        j1.d().s(4989, this);
        j1.d().s(4565, this);
        this.f130332v.dead();
        this.f130333w.dead();
        if (this.f130328r != null && this.f130327q != null) {
            GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
            ve veVar = gamePBCacheEvent.f51714g;
            veVar.f214351a = 2;
            veVar.f214352b = "cache_game_chat_msg#" + this.f130327q + "#channel";
            try {
                veVar.f214353c = this.f130328r.toByteArray();
            } catch (IOException unused) {
            }
            gamePBCacheEvent.e();
        }
        o3 o3Var = this.f130329s;
        if (o3Var != null) {
            o3Var.z();
            this.f130329s = null;
        }
        this.f130330t = false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        GetMyChatroomResponse getMyChatroomResponse;
        VoteInfo voteInfo;
        VoteMsgRequest voteMsgRequest;
        i3 i3Var;
        int type = n1Var.getType();
        if (type == 4383) {
            boolean z16 = ((SetChatroomMsgChosenRequest) ((u) n1Var).f224047e.f66620a.f66594a).is_chosen;
            if (i16 == 0 && i17 == 0) {
                u7.h(this.f130317d, a3.f181964e.getString(z16 ? R.string.axu : R.string.axw));
                return;
            } else {
                u7.g(this.f130317d, a3.f181964e.getString(z16 ? R.string.axt : R.string.axv));
                return;
            }
        }
        com.tencent.mm.game.report.f fVar = g.f64197a;
        if (type == 4569) {
            j1.u().d().x(y2.USERINFO_GAME_CHAT_ROOM_VOTE_EDUCATION_INT, 1);
            eu2.y yVar = (eu2.y) n1Var;
            com.tencent.mm.protobuf.f fVar2 = yVar.f224056e.f66620a.f66594a;
            o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgRequest");
            VoteMsgRequest voteMsgRequest2 = (VoteMsgRequest) fVar2;
            com.tencent.mm.protobuf.f fVar3 = yVar.f224056e.f66621b.f66604a;
            o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgResponse");
            VoteMsgResponse voteMsgResponse = (VoteMsgResponse) fVar3;
            JumpInfo jumpInfo = voteMsgResponse.education_jump_info;
            if (jumpInfo != null) {
                bu2.y.h(this.f130317d, jumpInfo);
            }
            VoteInfo voteInfo2 = voteMsgResponse.vote_info;
            if (voteInfo2 != null) {
                if (voteInfo2.voted_by_me) {
                    Context context = this.f130317d;
                    u7.f(context, context.getString(R.string.fw8), new f(this));
                    voteInfo = voteInfo2;
                    voteMsgRequest = voteMsgRequest2;
                    fVar.h(yVar.f224059h.intValue(), 37L, this.f130319f, this.f130318e, yVar.f224057f.longValue(), yVar.f224058g, 0L, this.f130325o, voteMsgResponse.report_ext_info);
                } else {
                    voteInfo = voteInfo2;
                    voteMsgRequest = voteMsgRequest2;
                    fVar.h(yVar.f224059h.intValue(), 2L, this.f130319f, this.f130318e, yVar.f224057f.longValue(), yVar.f224058g, 0L, this.f130325o, voteMsgResponse.report_ext_info);
                }
                long j16 = voteMsgRequest.seq;
                a aVar = this.f130323m;
                if (aVar != null) {
                    Iterator it = ((ArrayList) aVar.f130337m).iterator();
                    while (it.hasNext()) {
                        GameChatListView gameChatListView = ((ChatChannelFragment) it.next()).f130301e;
                        if (gameChatListView != null && (i3Var = gameChatListView.Y1) != null) {
                            ((t0) t0.f344539d).g(new f3(i3Var, j16, voteInfo));
                            Iterator it5 = ((HashSet) i3Var.f130764i).iterator();
                            while (it5.hasNext()) {
                                x xVar = (x) it5.next();
                                ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                                if (chatroomMsgPack != null && chatroomMsgPack.seq == j16) {
                                    xVar.i(voteInfo);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (type == 4989) {
            h hVar = (h) n1Var;
            if (hVar.f224012f != 19527) {
                return;
            }
            this.f130330t = false;
            if (i16 != 0 || i17 != 0 || (getMyChatroomResponse = (GetMyChatroomResponse) hVar.f224011e.f66621b.f66604a) == null || this.f130323m == null) {
                return;
            }
            LinkedList<MyChatroomInfo> linkedList = getMyChatroomResponse.my_chatroom_info_list;
            if (this.f130329s == null || x8.L0(linkedList)) {
                return;
            }
            this.f130329s.z();
            GameChatRoomSelectView gameChatRoomSelectView = new GameChatRoomSelectView(this.f130317d);
            gameChatRoomSelectView.setOnCloseListener(new c(this));
            gameChatRoomSelectView.setData(linkedList);
            this.f130329s.k(gameChatRoomSelectView, 0, 0);
            this.f130329s.A();
            return;
        }
        if (type == 4565 && i16 == 0 && i17 == 0) {
            Context context2 = this.f130317d;
            u7.h(context2, context2.getString(R.string.fl9));
            r rVar = (r) n1Var;
            Object value = rVar.f224040g.getValue();
            o.f(value, "getValue(...)");
            com.tencent.mm.protobuf.f fVar4 = ((com.tencent.mm.modelbase.o) value).f66621b.f66604a;
            o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgResponse");
            PublishChatroomMsgResponse publishChatroomMsgResponse = (PublishChatroomMsgResponse) fVar4;
            TopicInfo topicInfo = publishChatroomMsgResponse.topic_info;
            if (topicInfo == null || x8.K0(topicInfo.content_url)) {
                return;
            }
            n.b(this.f130317d, publishChatroomMsgResponse.topic_info.content_url, -1, false, "");
            long j17 = this.f130319f;
            long j18 = this.f130318e;
            Object value2 = rVar.f224040g.getValue();
            o.f(value2, "getValue(...)");
            com.tencent.mm.protobuf.f fVar5 = ((com.tencent.mm.modelbase.o) value2).f66620a.f66594a;
            o.e(fVar5, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgRequest");
            fVar.g(22L, 7L, j17, j18, ((PublishChatroomMsgRequest) fVar5).seq, "", 0L, 1);
            long j19 = this.f130319f;
            long j26 = this.f130318e;
            Object value3 = rVar.f224040g.getValue();
            o.f(value3, "getValue(...)");
            com.tencent.mm.protobuf.f fVar6 = ((com.tencent.mm.modelbase.o) value3).f66620a.f66594a;
            o.e(fVar6, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgRequest");
            fVar.g(22L, 14L, j19, j26, ((PublishChatroomMsgRequest) fVar6).seq, "", 0L, 1);
        }
    }

    public void setChatRoomJumpInfo(ChatroomJumpInfo chatroomJumpInfo) {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                chatChannelFragment.f130310q = chatroomJumpInfo;
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null) {
                    gameChatListView.setChatRoomJumpInfo(chatroomJumpInfo);
                }
            }
        }
    }

    public void setHostContact(du2.h hVar) {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                chatChannelFragment.f130309p = hVar;
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null) {
                    gameChatListView.setHostContact(hVar);
                }
            }
        }
    }

    public void setJumpFirstSeq(long j16) {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                chatChannelFragment.f130313t = j16;
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null) {
                    gameChatListView.setJumpFirstSeq(j16);
                }
            }
        }
    }

    public void setPreloadInfo(JumpInfo jumpInfo) {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                chatChannelFragment.f130311r = jumpInfo;
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null) {
                    gameChatListView.setPreloadInfo(jumpInfo);
                }
            }
        }
    }

    public void setPremadeCardInfo(String str) {
        a aVar = this.f130323m;
        if (aVar != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                chatChannelFragment.f130312s = str;
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null) {
                    gameChatListView.setPremadeCardInfo(str);
                }
            }
        }
    }

    public void setUICallback(k kVar) {
        this.f130324n = kVar;
    }

    @Override // du2.l
    public void z(Map map) {
        a aVar = this.f130323m;
        if (aVar != null) {
            aVar.z(map);
        }
    }
}
