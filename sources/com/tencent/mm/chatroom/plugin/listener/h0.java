package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.NetSceneCollectChatRoomEvent;
import com.tencent.mm.autogen.events.NetSceneCreateChatRoomEvent;
import com.tencent.mm.autogen.events.NetSceneDelChatRoomMemberEvent;
import com.tencent.mm.autogen.events.NetSceneGetChatroomMemberDetailEvent;
import com.tencent.mm.autogen.events.NetSceneRevokeChatRoomQRCodeEvent;
import com.tencent.mm.autogen.events.SwitcherEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.event.OnSceneEndProxy;
import com.tencent.mm.sdk.event.IEvent;
import dl.cy;
import dl.rk;
import dl.uk;

/* loaded from: classes14.dex */
public class h0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final OnSceneEndProxy f60726d;

    /* renamed from: e, reason: collision with root package name */
    public final OnSceneEndProxy f60727e;

    /* renamed from: f, reason: collision with root package name */
    public final OnSceneEndProxy f60728f;

    /* renamed from: g, reason: collision with root package name */
    public final OnSceneEndProxy f60729g;

    /* renamed from: h, reason: collision with root package name */
    public final OnSceneEndProxy f60730h;

    public h0() {
        super(0);
        this.f60726d = new OnSceneEndProxy<NetSceneCollectChatRoomEvent>(this) { // from class: com.tencent.mm.chatroom.plugin.listener.OnSwitcherListener$1
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NetSceneCollectChatRoomEvent netSceneCollectChatRoomEvent = (NetSceneCollectChatRoomEvent) iEvent;
                netSceneCollectChatRoomEvent.f51864g.getClass();
                h(netSceneCollectChatRoomEvent);
                return false;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public n1 e(IEvent iEvent) {
                ((NetSceneCollectChatRoomEvent) iEvent).f51864g.getClass();
                return new km.n(null);
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent) {
                return (NetSceneCollectChatRoomEvent) iEvent;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public int i() {
                return 181;
            }
        };
        this.f60727e = new OnSceneEndProxy<NetSceneGetChatroomMemberDetailEvent>(this) { // from class: com.tencent.mm.chatroom.plugin.listener.OnSwitcherListener$2
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NetSceneGetChatroomMemberDetailEvent netSceneGetChatroomMemberDetailEvent = (NetSceneGetChatroomMemberDetailEvent) iEvent;
                netSceneGetChatroomMemberDetailEvent.f51869g.getClass();
                h(netSceneGetChatroomMemberDetailEvent);
                return false;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public n1 e(IEvent iEvent) {
                uk ukVar = ((NetSceneGetChatroomMemberDetailEvent) iEvent).f51869g;
                return new km.w(ukVar.f214257a, ukVar.f214258b);
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent) {
                return (NetSceneGetChatroomMemberDetailEvent) iEvent;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public int i() {
                return 551;
            }
        };
        this.f60728f = new OnSceneEndProxy<NetSceneDelChatRoomMemberEvent>(this) { // from class: com.tencent.mm.chatroom.plugin.listener.OnSwitcherListener$3
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NetSceneDelChatRoomMemberEvent netSceneDelChatRoomMemberEvent = (NetSceneDelChatRoomMemberEvent) iEvent;
                netSceneDelChatRoomMemberEvent.f51867g.getClass();
                h(netSceneDelChatRoomMemberEvent);
                return false;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public n1 e(IEvent iEvent) {
                NetSceneDelChatRoomMemberEvent netSceneDelChatRoomMemberEvent = (NetSceneDelChatRoomMemberEvent) iEvent;
                netSceneDelChatRoomMemberEvent.f51867g.getClass();
                netSceneDelChatRoomMemberEvent.f51867g.getClass();
                return new km.p(null, null, 0);
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent) {
                NetSceneDelChatRoomMemberEvent netSceneDelChatRoomMemberEvent = (NetSceneDelChatRoomMemberEvent) iEvent;
                netSceneDelChatRoomMemberEvent.f51868h.getClass();
                return netSceneDelChatRoomMemberEvent;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public int i() {
                return 179;
            }
        };
        this.f60729g = new OnSceneEndProxy<NetSceneRevokeChatRoomQRCodeEvent>(this) { // from class: com.tencent.mm.chatroom.plugin.listener.OnSwitcherListener$4
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NetSceneRevokeChatRoomQRCodeEvent netSceneRevokeChatRoomQRCodeEvent = (NetSceneRevokeChatRoomQRCodeEvent) iEvent;
                netSceneRevokeChatRoomQRCodeEvent.f51871g.getClass();
                h(netSceneRevokeChatRoomQRCodeEvent);
                return false;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public n1 e(IEvent iEvent) {
                NetSceneRevokeChatRoomQRCodeEvent netSceneRevokeChatRoomQRCodeEvent = (NetSceneRevokeChatRoomQRCodeEvent) iEvent;
                netSceneRevokeChatRoomQRCodeEvent.f51871g.getClass();
                netSceneRevokeChatRoomQRCodeEvent.f51871g.getClass();
                return new km.y(null, null);
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent) {
                NetSceneRevokeChatRoomQRCodeEvent netSceneRevokeChatRoomQRCodeEvent = (NetSceneRevokeChatRoomQRCodeEvent) iEvent;
                netSceneRevokeChatRoomQRCodeEvent.f51872h.getClass();
                return netSceneRevokeChatRoomQRCodeEvent;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public int i() {
                return 700;
            }
        };
        this.f60730h = new OnSceneEndProxy<NetSceneCreateChatRoomEvent>(this) { // from class: com.tencent.mm.chatroom.plugin.listener.OnSwitcherListener$5
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NetSceneCreateChatRoomEvent netSceneCreateChatRoomEvent = (NetSceneCreateChatRoomEvent) iEvent;
                netSceneCreateChatRoomEvent.f51865g.getClass();
                h(netSceneCreateChatRoomEvent);
                return false;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public n1 e(IEvent iEvent) {
                NetSceneCreateChatRoomEvent netSceneCreateChatRoomEvent = (NetSceneCreateChatRoomEvent) iEvent;
                netSceneCreateChatRoomEvent.f51865g.getClass();
                netSceneCreateChatRoomEvent.f51865g.getClass();
                return new km.o(null, null, null, null);
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent) {
                NetSceneCreateChatRoomEvent netSceneCreateChatRoomEvent = (NetSceneCreateChatRoomEvent) iEvent;
                rk rkVar = netSceneCreateChatRoomEvent.f51866h;
                ((km.o) n1Var).getClass();
                rkVar.getClass();
                netSceneCreateChatRoomEvent.f51866h.getClass();
                return netSceneCreateChatRoomEvent;
            }

            @Override // com.tencent.mm.pluginsdk.event.OnSceneEndProxy
            public int i() {
                return 119;
            }
        };
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SwitcherEvent switcherEvent = (SwitcherEvent) iEvent;
        boolean zEquals = switcherEvent.f52213g.f212524b.equals(NetSceneCollectChatRoomEvent.class.getName());
        cy cyVar = switcherEvent.f52213g;
        if (zEquals) {
            int i16 = cyVar.f212523a;
            OnSceneEndProxy onSceneEndProxy = this.f60726d;
            if (i16 == 1) {
                onSceneEndProxy.d();
                return false;
            }
            onSceneEndProxy.j();
            return false;
        }
        if (cyVar.f212524b.equals(NetSceneGetChatroomMemberDetailEvent.class.getName())) {
            int i17 = cyVar.f212523a;
            OnSceneEndProxy onSceneEndProxy2 = this.f60727e;
            if (i17 == 1) {
                onSceneEndProxy2.d();
                return false;
            }
            onSceneEndProxy2.j();
            return false;
        }
        if (cyVar.f212524b.equals(NetSceneCreateChatRoomEvent.class.getName())) {
            int i18 = cyVar.f212523a;
            OnSceneEndProxy onSceneEndProxy3 = this.f60730h;
            if (i18 == 1) {
                onSceneEndProxy3.d();
                return false;
            }
            onSceneEndProxy3.j();
            return false;
        }
        if (cyVar.f212524b.equals(NetSceneDelChatRoomMemberEvent.class.getName())) {
            int i19 = cyVar.f212523a;
            OnSceneEndProxy onSceneEndProxy4 = this.f60728f;
            if (i19 == 1) {
                onSceneEndProxy4.d();
                return false;
            }
            onSceneEndProxy4.j();
            return false;
        }
        if (!cyVar.f212524b.equals(NetSceneRevokeChatRoomQRCodeEvent.class.getName())) {
            return false;
        }
        int i26 = cyVar.f212523a;
        OnSceneEndProxy onSceneEndProxy5 = this.f60729g;
        if (i26 == 1) {
            onSceneEndProxy5.d();
            return false;
        }
        onSceneEndProxy5.j();
        return false;
    }
}
