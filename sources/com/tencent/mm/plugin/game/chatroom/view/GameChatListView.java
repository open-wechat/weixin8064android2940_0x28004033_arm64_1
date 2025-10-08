package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelTickleMsgEvent;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.JumpTargetEvent;
import com.tencent.mm.autogen.events.NotifyNewMsgEvent;
import com.tencent.mm.autogen.events.TickleSomeoneMsgEvent;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMsgResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.LocalCacheChatMsg;
import com.tencent.mm.plugin.game.autogen.chatroom.NoticeMsg;
import com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.TopicInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import dl.ve;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class GameChatListView extends MRecyclerView implements com.tencent.mm.modelbase.u0, du2.l {
    public final List A2;
    public String B2;
    public long C2;
    public long D2;
    public boolean E2;
    public long F2;
    public final IListener G2;
    public final IListener H2;
    public final IListener I2;
    public i3 Y1;
    public Context Z1;

    /* renamed from: a2 */
    public long f130553a2;

    /* renamed from: b2 */
    public long f130554b2;

    /* renamed from: c2 */
    public int f130555c2;

    /* renamed from: d2 */
    public final Map f130556d2;

    /* renamed from: e2 */
    public String f130557e2;

    /* renamed from: f2 */
    public int f130558f2;

    /* renamed from: g2 */
    public List f130559g2;

    /* renamed from: h2 */
    public JumpInfo f130560h2;

    /* renamed from: i2 */
    public ChatroomJumpInfo f130561i2;

    /* renamed from: j2 */
    public String f130562j2;

    /* renamed from: k2 */
    public du2.h f130563k2;

    /* renamed from: l2 */
    public boolean f130564l2;

    /* renamed from: m2 */
    public long f130565m2;

    /* renamed from: n2 */
    public long f130566n2;

    /* renamed from: o2 */
    public View f130567o2;

    /* renamed from: p2 */
    public TextView f130568p2;

    /* renamed from: q2 */
    public ImageView f130569q2;

    /* renamed from: r2 */
    public View f130570r2;

    /* renamed from: s2 */
    public TextView f130571s2;

    /* renamed from: t2 */
    public LinearLayoutManager f130572t2;

    /* renamed from: u2 */
    public j3 f130573u2;

    /* renamed from: v2 */
    public boolean f130574v2;

    /* renamed from: w2 */
    public boolean f130575w2;

    /* renamed from: x2 */
    public final Map f130576x2;

    /* renamed from: y2 */
    public List f130577y2;

    /* renamed from: z2 */
    public boolean f130578z2;

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.GameChatListView$1 */
    public class AnonymousClass1 extends IListener<NotifyNewMsgEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -175316448;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyNewMsgEvent notifyNewMsgEvent = (NotifyNewMsgEvent) iEvent;
            GameChatListView gameChatListView = GameChatListView.this;
            if (!(gameChatListView.f130558f2 == 0)) {
                GameChatListView.l1(gameChatListView, notifyNewMsgEvent.f51896g.f214381a);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.GameChatListView$2 */
    public class AnonymousClass2 extends IListener<CancelTickleMsgEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2055016665;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            CancelTickleMsgEvent cancelTickleMsgEvent = (CancelTickleMsgEvent) iEvent;
            i3 i3Var = GameChatListView.this.Y1;
            if (i3Var == null) {
                return false;
            }
            long j16 = cancelTickleMsgEvent.f51375g.f214139a;
            Iterator it = i3Var.f130760e.iterator();
            int iIndexOf = -1;
            while (it.hasNext()) {
                ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) it.next();
                if (chatroomMsgPack.seq == j16) {
                    iIndexOf = i3Var.f130760e.indexOf(chatroomMsgPack);
                    it.remove();
                }
            }
            if (iIndexOf == -1) {
                return false;
            }
            i3Var.notifyItemRemoved(iIndexOf);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.view.GameChatListView$3 */
    public class AnonymousClass3 extends IListener<TickleSomeoneMsgEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -688779323;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            Object obj;
            TickleSomeoneMsgEvent tickleSomeoneMsgEvent = (TickleSomeoneMsgEvent) iEvent;
            GameChatListView gameChatListView = GameChatListView.this;
            if (gameChatListView.Y1 == null || x8.K0(tickleSomeoneMsgEvent.f52229g.f214131a)) {
                return false;
            }
            i3 i3Var = gameChatListView.Y1;
            String userName = tickleSomeoneMsgEvent.f52229g.f214131a;
            Set boundViewHolders = i3Var.f130764i;
            HashMap map = lu2.e1.f300638a;
            kotlin.jvm.internal.o.g(boundViewHolders, "boundViewHolders");
            kotlin.jvm.internal.o.g(userName, "userName");
            Iterator it = ((HashSet) boundViewHolders).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    lu2.x xVar = (lu2.x) next;
                    long j16 = kotlin.jvm.internal.o.b(xVar.f300713m.from_username, userName) ? xVar.f300713m.seq : 0L;
                    do {
                        Object next2 = it.next();
                        lu2.x xVar2 = (lu2.x) next2;
                        long j17 = kotlin.jvm.internal.o.b(xVar2.f300713m.from_username, userName) ? xVar2.f300713m.seq : 0L;
                        if (j16 < j17) {
                            next = next2;
                            j16 = j17;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            lu2.x xVar3 = (lu2.x) obj;
            if (xVar3 == null) {
                return false;
            }
            xVar3.n(lu2.e1.b(xVar3.S, xVar3.f300713m.from_username));
            return false;
        }
    }

    public GameChatListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130555c2 = 1;
        this.f130556d2 = new HashMap();
        this.f130564l2 = true;
        this.f130565m2 = 0L;
        this.f130566n2 = 0L;
        this.f130574v2 = true;
        this.f130575w2 = true;
        this.f130576x2 = new ConcurrentHashMap();
        this.f130577y2 = new CopyOnWriteArrayList();
        this.f130578z2 = true;
        this.A2 = new LinkedList();
        this.C2 = -1L;
        this.D2 = 0L;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.G2 = new IListener<NotifyNewMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -175316448;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyNewMsgEvent notifyNewMsgEvent = (NotifyNewMsgEvent) iEvent;
                GameChatListView gameChatListView = GameChatListView.this;
                if (!(gameChatListView.f130558f2 == 0)) {
                    GameChatListView.l1(gameChatListView, notifyNewMsgEvent.f51896g.f214381a);
                }
                return false;
            }
        };
        this.H2 = new IListener<CancelTickleMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2055016665;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CancelTickleMsgEvent cancelTickleMsgEvent = (CancelTickleMsgEvent) iEvent;
                i3 i3Var = GameChatListView.this.Y1;
                if (i3Var == null) {
                    return false;
                }
                long j16 = cancelTickleMsgEvent.f51375g.f214139a;
                Iterator it = i3Var.f130760e.iterator();
                int iIndexOf = -1;
                while (it.hasNext()) {
                    ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) it.next();
                    if (chatroomMsgPack.seq == j16) {
                        iIndexOf = i3Var.f130760e.indexOf(chatroomMsgPack);
                        it.remove();
                    }
                }
                if (iIndexOf == -1) {
                    return false;
                }
                i3Var.notifyItemRemoved(iIndexOf);
                return false;
            }
        };
        this.I2 = new IListener<TickleSomeoneMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -688779323;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object obj;
                TickleSomeoneMsgEvent tickleSomeoneMsgEvent = (TickleSomeoneMsgEvent) iEvent;
                GameChatListView gameChatListView = GameChatListView.this;
                if (gameChatListView.Y1 == null || x8.K0(tickleSomeoneMsgEvent.f52229g.f214131a)) {
                    return false;
                }
                i3 i3Var = gameChatListView.Y1;
                String userName = tickleSomeoneMsgEvent.f52229g.f214131a;
                Set boundViewHolders = i3Var.f130764i;
                HashMap map = lu2.e1.f300638a;
                kotlin.jvm.internal.o.g(boundViewHolders, "boundViewHolders");
                kotlin.jvm.internal.o.g(userName, "userName");
                Iterator it = ((HashSet) boundViewHolders).iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        lu2.x xVar = (lu2.x) next;
                        long j16 = kotlin.jvm.internal.o.b(xVar.f300713m.from_username, userName) ? xVar.f300713m.seq : 0L;
                        do {
                            Object next2 = it.next();
                            lu2.x xVar2 = (lu2.x) next2;
                            long j17 = kotlin.jvm.internal.o.b(xVar2.f300713m.from_username, userName) ? xVar2.f300713m.seq : 0L;
                            if (j16 < j17) {
                                next = next2;
                                j16 = j17;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                lu2.x xVar3 = (lu2.x) obj;
                if (xVar3 == null) {
                    return false;
                }
                xVar3.n(lu2.e1.b(xVar3.S, xVar3.f300713m.from_username));
                return false;
            }
        };
        o1(context);
    }

    public static void k1(GameChatListView gameChatListView) {
        gameChatListView.getClass();
        rd5.u0 u0Var = rd5.t0.f344539d;
        x2 x2Var = new x2(gameChatListView);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(x2Var, 1000L, false);
    }

    public static void l1(GameChatListView gameChatListView, int i16) {
        synchronized (gameChatListView) {
            View view = gameChatListView.f130567o2;
            if (view != null && view.getTag() == null) {
                if (i16 > 0) {
                    if (gameChatListView.f130567o2.getVisibility() == 8) {
                        com.tencent.mm.game.report.g.f64197a.g(14L, 1L, gameChatListView.f130554b2, gameChatListView.f130553a2, 0L, "", 0L, gameChatListView.f130558f2);
                    }
                    View view2 = gameChatListView.f130567o2;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "refreshNewMsgTips", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "refreshNewMsgTips", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (gameChatListView.f130558f2 == 0) {
                        gameChatListView.f130569q2.setImageResource(R.raw.game_chat_tips_icon_down);
                    } else {
                        gameChatListView.f130569q2.setImageResource(R.raw.icons_filled_previous);
                    }
                    if (i16 >= 1000) {
                        gameChatListView.f130568p2.setText(gameChatListView.Z1.getString(R.string.fnw));
                    } else {
                        gameChatListView.f130568p2.setText(gameChatListView.Z1.getString(R.string.foh, Integer.valueOf(i16)));
                    }
                } else {
                    View view3 = gameChatListView.f130567o2;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "refreshNewMsgTips", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "refreshNewMsgTips", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
    }

    public void setNoticeTag(k3 k3Var) {
        if (k3Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "setNoticeTag, Seq:%d, text:%s", Long.valueOf(k3Var.f130796a.seq), k3Var.f130796a.notice_text);
        View view = this.f130570r2;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            boolean z16 = false;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "setNoticeTag", "(Lcom/tencent/mm/plugin/game/chatroom/view/GameChatListView$NoticeMsgWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "setNoticeTag", "(Lcom/tencent/mm/plugin/game/chatroom/view/GameChatListView$NoticeMsgWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f130571s2.setText(k3Var.f130796a.notice_text);
            com.tencent.mm.game.report.g.f64197a.g(2L, 1L, this.f130554b2, this.f130553a2, k3Var.f130796a.seq, "", 0L, this.f130558f2);
            this.f130570r2.setTag(Long.valueOf(k3Var.f130796a.seq));
            ((ConcurrentHashMap) this.f130576x2).clear();
            i3 i3Var = this.Y1;
            long j16 = k3Var.f130796a.seq;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) i3Var.f130770r.getLayoutManager();
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "notifyAtEvent, atSeq:%d, firstVisibleItem:%d, lastVisibleItem:%d", Long.valueOf(j16), Integer.valueOf(iW), Integer.valueOf(iY));
            while (true) {
                if (iW <= iY) {
                    if (iW >= 0 && iW < i3Var.f130760e.size() && ((ChatroomMsgPack) i3Var.f130760e.get(iW)).seq == j16) {
                        i3Var.notifyItemChanged(iW);
                        z16 = true;
                        break;
                    }
                    iW++;
                } else {
                    break;
                }
            }
            if (z16) {
                return;
            }
            long j17 = k3Var.f130796a.seq - 2;
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "pre fetch at page, seq:%d", Long.valueOf(j17));
            rg0.j1.d().g(new eu2.e(this.f130557e2, j17, 0L, 6, k3Var.f130796a.seq, this.f130558f2));
        }
    }

    @Override // du2.l
    public void I(int i16) {
    }

    public void getFirstPageData() {
        int i16 = this.f130558f2;
        if (i16 == 0) {
            return;
        }
        rg0.j1.d().g(new eu2.e(this.f130557e2, 0L, Database.DictDefaultMatchValue, 3, 0L, i16));
    }

    public final void m1(List list, int i16, List list2) {
        if (list == null) {
            return;
        }
        i3.w(this.Y1, list, i16, 0L, list2);
    }

    public synchronized void n1(List list, List list2, long j16, List list3) {
        if (this.f130578z2) {
            this.f130574v2 = true;
            this.f130575w2 = true;
            this.f130564l2 = true;
            this.f130565m2 = 0L;
            this.D2 = 0L;
            this.f130566n2 = j16;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("noticeMsgList:[");
            if (!x8.L0(list2)) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    NoticeMsg noticeMsg = (NoticeMsg) it.next();
                    k3 k3Var = new k3(null);
                    k3Var.f130796a = noticeMsg;
                    ((LinkedList) this.A2).add(k3Var);
                    stringBuffer.append("(seq:" + noticeMsg.seq + ", text:" + noticeMsg.notice_text + ", highlight:" + noticeMsg.highlight + ") ");
                }
            }
            stringBuffer.append("]");
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "lastReceiveSeq:%d, %s", Long.valueOf(this.f130566n2), stringBuffer.toString());
            JumpTargetEvent jumpTargetEvent = new JumpTargetEvent();
            jumpTargetEvent.f51797g.f212319a = true;
            jumpTargetEvent.e();
        }
        this.Y1.H(list3, this.f130577y2);
        for (Map.Entry entry : ((ConcurrentHashMap) this.f130576x2).entrySet()) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            List list4 = (List) entry.getValue();
            this.Y1.H(list3, list4);
            ((ConcurrentHashMap) this.f130576x2).put(Long.valueOf(jLongValue), list4);
        }
        m1(list, 3, list3);
    }

    public final void o1(Context context) {
        this.Z1 = context;
        Activity activity = (Activity) context;
        this.f130553a2 = activity.getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130554b2 = activity.getIntent().getLongExtra("game_report_ssid", 0L);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        this.f130572t2 = linearLayoutManager;
        setLayoutManager(linearLayoutManager);
        setItemAnimator(null);
        i3 i3Var = new i3(this);
        this.Y1 = i3Var;
        i3Var.setHasStableIds(true);
        setAdapter(this.Y1);
        f(new y2(this));
        this.f130573u2 = new r2(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        rg0.j1.d().a(4562, this);
        rg0.j1.d().a(4565, this);
        this.G2.alive();
        this.H2.alive();
        this.I2.alive();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Collection<? extends ChatroomMsgPack> linkedList;
        super.onDetachedFromWindow();
        rg0.j1.d().s(4562, this);
        rg0.j1.d().s(4565, this);
        this.G2.dead();
        this.H2.dead();
        this.I2.dead();
        List list = this.Y1.f130760e;
        if (this.f130563k2 == null || x8.K0(this.f130557e2)) {
            return;
        }
        if (x8.L0(list)) {
            linkedList = new LinkedList<>();
        } else {
            linkedList = list.subList(list.size() > 20 ? list.size() - 20 : 0, list.size());
        }
        LocalCacheChatMsg localCacheChatMsg = new LocalCacheChatMsg();
        localCacheChatMsg.chatroom_msg_list.addAll(linkedList);
        localCacheChatMsg.host_user_name = ((hu2.e) this.f130563k2).field_userName;
        GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
        ve veVar = gamePBCacheEvent.f51714g;
        veVar.f214351a = 2;
        veVar.f214352b = "cache_game_chat_msg#" + this.f130557e2 + this.B2;
        try {
            veVar.f214353c = localCacheChatMsg.toByteArray();
        } catch (IOException unused) {
        }
        gamePBCacheEvent.e();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int type = n1Var.getType();
        if (type != 4562) {
            if (type == 4565 && i16 == 0 && i17 == 0) {
                eu2.r rVar = (eu2.r) n1Var;
                Object value = rVar.f224040g.getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) value).f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.PublishChatroomMsgResponse");
                i3 i3Var = this.Y1;
                long j16 = rVar.f224038e;
                TopicInfo topicInfo = ((PublishChatroomMsgResponse) fVar).topic_info;
                i3Var.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new g3(i3Var, j16, topicInfo));
                Iterator it = ((HashSet) i3Var.f130764i).iterator();
                while (it.hasNext()) {
                    lu2.x xVar = (lu2.x) it.next();
                    ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                    if (chatroomMsgPack != null && chatroomMsgPack.seq == j16) {
                        xVar.k(topicInfo, j16, true);
                    }
                }
                return;
            }
            return;
        }
        eu2.e eVar = (eu2.e) n1Var;
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "GetGameChatRoomMsg callback, localChannelId:%d, requestChannelId:%d", Integer.valueOf(this.f130558f2), Integer.valueOf(((GetChatroomMsgRequest) eVar.f224002e.f66620a.f66594a).channel_id));
        int i18 = this.f130558f2;
        com.tencent.mm.modelbase.o oVar = eVar.f224002e;
        if (i18 != ((GetChatroomMsgRequest) oVar.f66620a.f66594a).channel_id) {
            return;
        }
        int i19 = eVar.f224003f;
        if (i19 == 1) {
            this.f130574v2 = true;
        } else if (i19 == 2) {
            this.f130575w2 = true;
        }
        if (i16 == 0 && i17 == 0) {
            GetChatroomMsgResponse getChatroomMsgResponse = (GetChatroomMsgResponse) oVar.f66621b.f66604a;
            if (i19 == 6) {
                if (x8.L0(getChatroomMsgResponse.msg_pack_list)) {
                    return;
                }
                ((ConcurrentHashMap) this.f130576x2).put(Long.valueOf(eVar.f224004g), getChatroomMsgResponse.msg_pack_list);
                return;
            }
            if (i19 != 4) {
                m1(getChatroomMsgResponse.msg_pack_list, i19, null);
                return;
            }
            LinkedList<ChatroomMsgPack> linkedList = getChatroomMsgResponse.msg_pack_list;
            long j17 = eVar.f224004g;
            if (linkedList == null) {
                return;
            }
            i3.w(this.Y1, linkedList, i19, j17, null);
        }
    }

    public void p1(long j16, boolean z16) {
        if (j16 < 0) {
            this.f130567o2.setTag(null);
            this.f130567o2.performClick();
            return;
        }
        if (z16) {
            this.C2 = j16;
        }
        List list = (List) ((ConcurrentHashMap) this.f130576x2).get(Long.valueOf(j16));
        if (x8.L0(list)) {
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "locatePosition, request msg, seq:%d", Long.valueOf(j16));
            rg0.j1.d().g(new eu2.e(this.f130557e2, j16 - 2, 0L, 4, j16, this.f130558f2));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "locatePosition, use prefetch msg, seq:%d", Long.valueOf(j16));
            if (list == null) {
                return;
            }
            i3.w(this.Y1, list, 4, j16, null);
        }
    }

    public void q1() {
        int iW = this.f130572t2.w();
        int iY = this.f130572t2.y();
        int itemCount = this.Y1.getItemCount() - 1;
        if (itemCount < iW || itemCount > iY) {
            LinearLayoutManager linearLayoutManager = this.f130572t2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "scrollToBottom", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "scrollToBottom", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        post(new w2(this, itemCount));
    }

    public void r1(int i16, List list) {
        String str;
        this.f130558f2 = i16;
        if (i16 == 0) {
            str = "";
        } else {
            str = "#" + this.f130558f2;
        }
        this.B2 = str;
        this.f130559g2 = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x006f A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:34:0x0004, B:36:0x000c, B:39:0x005e, B:49:0x006f, B:51:0x0079), top: B:57:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void s1(com.tencent.mm.autogen.events.NewUserNoticeEvent r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.s1(com.tencent.mm.autogen.events.NewUserNoticeEvent):void");
    }

    public void setChatRoomInfo(String str) {
        this.f130557e2 = str;
        com.tencent.mm.game.report.g.f64197a.d(1304L, this.f130554b2, this.f130553a2);
    }

    public void setChatRoomJumpInfo(ChatroomJumpInfo chatroomJumpInfo) {
        this.f130561i2 = chatroomJumpInfo;
    }

    public void setHostContact(du2.h hVar) {
        this.f130563k2 = hVar;
    }

    public void setJumpFirstSeq(long j16) {
        this.F2 = j16;
        i3 i3Var = this.Y1;
        if (i3Var != null) {
            Iterator it = ((HashSet) i3Var.f130764i).iterator();
            while (it.hasNext()) {
                ((lu2.x) it.next()).Y = i3Var.f130770r.F2;
            }
        }
    }

    public void setPreloadInfo(JumpInfo jumpInfo) {
        this.f130560h2 = jumpInfo;
    }

    public void setPremadeCardInfo(String str) {
        this.f130562j2 = str;
        this.Y1.J();
    }

    @Override // du2.l
    public void z(Map map) {
        if (map != null) {
            Map map2 = this.f130556d2;
            ((HashMap) map2).clear();
            ((HashMap) map2).putAll(map);
            this.Y1.J();
        }
    }

    public GameChatListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130555c2 = 1;
        this.f130556d2 = new HashMap();
        this.f130564l2 = true;
        this.f130565m2 = 0L;
        this.f130566n2 = 0L;
        this.f130574v2 = true;
        this.f130575w2 = true;
        this.f130576x2 = new ConcurrentHashMap();
        this.f130577y2 = new CopyOnWriteArrayList();
        this.f130578z2 = true;
        this.A2 = new LinkedList();
        this.C2 = -1L;
        this.D2 = 0L;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.G2 = new IListener<NotifyNewMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -175316448;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyNewMsgEvent notifyNewMsgEvent = (NotifyNewMsgEvent) iEvent;
                GameChatListView gameChatListView = GameChatListView.this;
                if (!(gameChatListView.f130558f2 == 0)) {
                    GameChatListView.l1(gameChatListView, notifyNewMsgEvent.f51896g.f214381a);
                }
                return false;
            }
        };
        this.H2 = new IListener<CancelTickleMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2055016665;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CancelTickleMsgEvent cancelTickleMsgEvent = (CancelTickleMsgEvent) iEvent;
                i3 i3Var = GameChatListView.this.Y1;
                if (i3Var == null) {
                    return false;
                }
                long j16 = cancelTickleMsgEvent.f51375g.f214139a;
                Iterator it = i3Var.f130760e.iterator();
                int iIndexOf = -1;
                while (it.hasNext()) {
                    ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) it.next();
                    if (chatroomMsgPack.seq == j16) {
                        iIndexOf = i3Var.f130760e.indexOf(chatroomMsgPack);
                        it.remove();
                    }
                }
                if (iIndexOf == -1) {
                    return false;
                }
                i3Var.notifyItemRemoved(iIndexOf);
                return false;
            }
        };
        this.I2 = new IListener<TickleSomeoneMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatListView.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -688779323;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object obj;
                TickleSomeoneMsgEvent tickleSomeoneMsgEvent = (TickleSomeoneMsgEvent) iEvent;
                GameChatListView gameChatListView = GameChatListView.this;
                if (gameChatListView.Y1 == null || x8.K0(tickleSomeoneMsgEvent.f52229g.f214131a)) {
                    return false;
                }
                i3 i3Var = gameChatListView.Y1;
                String userName = tickleSomeoneMsgEvent.f52229g.f214131a;
                Set boundViewHolders = i3Var.f130764i;
                HashMap map = lu2.e1.f300638a;
                kotlin.jvm.internal.o.g(boundViewHolders, "boundViewHolders");
                kotlin.jvm.internal.o.g(userName, "userName");
                Iterator it = ((HashSet) boundViewHolders).iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        lu2.x xVar = (lu2.x) next;
                        long j16 = kotlin.jvm.internal.o.b(xVar.f300713m.from_username, userName) ? xVar.f300713m.seq : 0L;
                        do {
                            Object next2 = it.next();
                            lu2.x xVar2 = (lu2.x) next2;
                            long j17 = kotlin.jvm.internal.o.b(xVar2.f300713m.from_username, userName) ? xVar2.f300713m.seq : 0L;
                            if (j16 < j17) {
                                next = next2;
                                j16 = j17;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                lu2.x xVar3 = (lu2.x) obj;
                if (xVar3 == null) {
                    return false;
                }
                xVar3.n(lu2.e1.b(xVar3.S, xVar3.f300713m.from_username));
                return false;
            }
        };
        o1(context);
    }
}
