package com.tencent.mm.plugin.game.chatroom.channel;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.NewUserNoticeEvent;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.LocalCacheChatMsg;
import com.tencent.mm.plugin.game.chatroom.view.GameChatListView;
import com.tencent.mm.plugin.game.chatroom.view.u2;
import com.tencent.mm.plugin.game.chatroom.view.v2;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ve;
import du2.g;
import du2.h;
import du2.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class ChatChannelFragment extends HellAndroidXFragment implements l {

    /* renamed from: d, reason: collision with root package name */
    public View f130300d;

    /* renamed from: e, reason: collision with root package name */
    public GameChatListView f130301e;

    /* renamed from: f, reason: collision with root package name */
    public final int f130302f;

    /* renamed from: g, reason: collision with root package name */
    public Channel f130303g;

    /* renamed from: h, reason: collision with root package name */
    public List f130304h;

    /* renamed from: i, reason: collision with root package name */
    public final String f130305i;

    /* renamed from: m, reason: collision with root package name */
    public int f130306m;

    /* renamed from: p, reason: collision with root package name */
    public h f130309p;

    /* renamed from: q, reason: collision with root package name */
    public ChatroomJumpInfo f130310q;

    /* renamed from: r, reason: collision with root package name */
    public JumpInfo f130311r;

    /* renamed from: s, reason: collision with root package name */
    public String f130312s;

    /* renamed from: t, reason: collision with root package name */
    public long f130313t;

    /* renamed from: u, reason: collision with root package name */
    public NewUserNoticeEvent f130314u;

    /* renamed from: n, reason: collision with root package name */
    public boolean f130307n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f130308o = -1;

    /* renamed from: v, reason: collision with root package name */
    public final IListener f130315v = new IListener<NewUserNoticeEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.game.chatroom.channel.ChatChannelFragment.1
        {
            this.__eventId = 86036039;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            GameChatListView gameChatListView;
            NewUserNoticeEvent newUserNoticeEvent = (NewUserNoticeEvent) iEvent;
            int i16 = newUserNoticeEvent.f51881g.f212937a;
            ChatChannelFragment chatChannelFragment = ChatChannelFragment.this;
            if (i16 == 1) {
                if (!chatChannelFragment.f130307n || (gameChatListView = chatChannelFragment.f130301e) == null) {
                    chatChannelFragment.f130314u = newUserNoticeEvent;
                } else {
                    gameChatListView.s1(newUserNoticeEvent);
                    chatChannelFragment.f130314u = null;
                }
            } else if (i16 == 2) {
                GameChatListView gameChatListView2 = chatChannelFragment.f130301e;
                if (gameChatListView2 != null && gameChatListView2.f130567o2.getTag() != null) {
                    gameChatListView2.f130567o2.setTag(null);
                    View view = gameChatListView2.f130567o2;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "hideNewUserSpeakBubble", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "hideNewUserSpeakBubble", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                chatChannelFragment.f130314u = null;
            }
            return false;
        }
    };

    public ChatChannelFragment(String str, int i16) {
        this.f130305i = str;
        this.f130302f = i16;
    }

    @Override // du2.l
    public void I(int i16) {
        GameChatListView gameChatListView = this.f130301e;
        if (gameChatListView != null) {
            gameChatListView.getClass();
        }
    }

    public final void N() {
        if (this.f130307n) {
            O(false);
        }
        GameChatListView gameChatListView = this.f130301e;
        if (gameChatListView != null) {
            if (this.f130307n) {
                NewUserNoticeEvent newUserNoticeEvent = this.f130314u;
                gameChatListView.D2 = gameChatListView.f130565m2;
                m2.j("GameChatRoom.GameChatListView", "onResume, channelId:%d", Integer.valueOf(gameChatListView.f130558f2));
                gameChatListView.E2 = true;
                gameChatListView.s1(newUserNoticeEvent);
                this.f130314u = null;
                return;
            }
            m2.j("GameChatRoom.GameChatListView", "onPause, channelId:%d", Integer.valueOf(gameChatListView.f130558f2));
            gameChatListView.E2 = false;
            if (gameChatListView.f130558f2 == 0) {
                gameChatListView.Y1.x(2, true, false);
            }
            if (gameChatListView.f130567o2.getTag() != null) {
                NewUserNoticeEvent newUserNoticeEvent2 = new NewUserNoticeEvent();
                newUserNoticeEvent2.f51881g.f212937a = 2;
                newUserNoticeEvent2.e();
            }
        }
    }

    public final void O(boolean z16) {
        GameChatListView gameChatListView;
        LocalCacheChatMsg localCacheChatMsg;
        if (this.f130300d == null || this.f130301e != null) {
            return;
        }
        m2.j("GameChatRoom.ChatChannelFragment", "ChatChannelFragment initChatList, channelId:%d", Integer.valueOf(this.f130306m));
        ((ViewStub) this.f130300d.findViewById(R.id.f43717p24)).inflate();
        GameChatListView gameChatListView2 = (GameChatListView) this.f130300d.findViewById(R.id.f41593gj5);
        this.f130301e = gameChatListView2;
        String str = this.f130305i;
        gameChatListView2.setChatRoomInfo(str);
        this.f130301e.r1(this.f130306m, this.f130304h);
        GameChatListView gameChatListView3 = this.f130301e;
        View view = this.f130300d;
        boolean z17 = true;
        if (gameChatListView3.f130567o2 == null) {
            gameChatListView3.f130567o2 = view.findViewById(R.id.osu);
            gameChatListView3.f130568p2 = (TextView) view.findViewById(R.id.osv);
            ImageView imageView = (ImageView) view.findViewById(R.id.ost);
            gameChatListView3.f130569q2 = imageView;
            if (!(gameChatListView3.f130558f2 == 0)) {
                imageView.setImageResource(R.raw.icons_filled_previous);
            }
            View view2 = gameChatListView3.f130567o2;
            if (view2 != null) {
                view2.setOnClickListener(new u2(gameChatListView3));
            }
            View viewFindViewById = view.findViewById(R.id.a5u);
            gameChatListView3.f130570r2 = viewFindViewById;
            viewFindViewById.setOnClickListener(new v2(gameChatListView3));
            gameChatListView3.f130571s2 = (TextView) view.findViewById(R.id.a5v);
        }
        this.f130301e.getFirstPageData();
        h hVar = this.f130309p;
        if (hVar != null) {
            this.f130309p = hVar;
            GameChatListView gameChatListView4 = this.f130301e;
            if (gameChatListView4 != null) {
                gameChatListView4.setHostContact(hVar);
            }
        }
        ChatroomJumpInfo chatroomJumpInfo = this.f130310q;
        if (chatroomJumpInfo != null) {
            this.f130310q = chatroomJumpInfo;
            GameChatListView gameChatListView5 = this.f130301e;
            if (gameChatListView5 != null) {
                gameChatListView5.setChatRoomJumpInfo(chatroomJumpInfo);
            }
        }
        JumpInfo jumpInfo = this.f130311r;
        if (jumpInfo != null) {
            this.f130311r = jumpInfo;
            GameChatListView gameChatListView6 = this.f130301e;
            if (gameChatListView6 != null) {
                gameChatListView6.setPreloadInfo(jumpInfo);
            }
        }
        String str2 = this.f130312s;
        if (str2 != null) {
            this.f130312s = str2;
            GameChatListView gameChatListView7 = this.f130301e;
            if (gameChatListView7 != null) {
                gameChatListView7.setPremadeCardInfo(str2);
            }
        }
        long j16 = this.f130313t;
        if (j16 != 0) {
            this.f130313t = j16;
            GameChatListView gameChatListView8 = this.f130301e;
            if (gameChatListView8 != null) {
                gameChatListView8.setJumpFirstSeq(j16);
            }
        }
        N();
        if (!z16 || this.f130308o != -1 || (gameChatListView = this.f130301e) == null || x8.K0(str)) {
            return;
        }
        GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
        ve veVar = gamePBCacheEvent.f51714g;
        veVar.f214351a = 1;
        veVar.f214352b = "cache_game_chat_msg#" + str + gameChatListView.B2;
        gamePBCacheEvent.e();
        byte[] bArr = veVar.f214353c;
        if (x8.M0(bArr)) {
            return;
        }
        try {
            localCacheChatMsg = new LocalCacheChatMsg();
            try {
                localCacheChatMsg.parseFrom(bArr);
            } catch (IOException unused) {
                z17 = false;
                if (localCacheChatMsg == null) {
                } else {
                    return;
                }
            }
        } catch (IOException unused2) {
            localCacheChatMsg = null;
        }
        if (localCacheChatMsg == null && z17) {
            m2.j("GameChatRoom.GameChatListView", "addLastCacheData, user cache, channelId:%d", Integer.valueOf(gameChatListView.f130558f2));
            h hVarFa = ((bu2.d) ((g) n0.c(g.class))).fa(localCacheChatMsg.host_user_name);
            gameChatListView.f130563k2 = hVarFa;
            if (hVarFa != null) {
                gameChatListView.m1(localCacheChatMsg.chatroom_msg_list, 8, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f130315v.alive();
        if (this.f130300d == null) {
            this.f130300d = layoutInflater.inflate(R.layout.f44483rs, viewGroup, false);
            this.f130308o = ((Activity) viewGroup.getContext()).getIntent().getIntExtra("target_channel_id", -1);
            int i16 = this.f130306m;
            boolean z16 = (i16 == 0) || i16 == this.f130302f;
            if (z16) {
                try {
                    O(z16);
                } catch (Exception e16) {
                    m2.j("GameChatRoom.ChatChannelFragment", "err:" + e16.getMessage(), null);
                }
            }
        }
        return this.f130300d;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f130315v.dead();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
        this.f130307n = z16;
        N();
    }

    @Override // du2.l
    public void z(Map map) {
        GameChatListView gameChatListView = this.f130301e;
        if (gameChatListView != null) {
            gameChatListView.z(map);
        }
    }
}
